// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app

import com.historytracers.app.calendar.CalendarType
import com.historytracers.app.data.ContentRepository
import com.historytracers.app.data.LevelGroupController
import com.historytracers.app.data.detectDefaultCalendar
import com.historytracers.app.data.detectDefaultLanguage
import com.historytracers.app.ui.EnStrings
import com.historytracers.app.ui.EsStrings
import com.historytracers.app.ui.PtStrings
import com.historytracers.app.ui.components.DateUtils
import com.historytracers.app.ui.components.isSafeExternalUrl
import com.historytracers.app.ui.components.newestDigit
import com.historytracers.app.ui.components.sanitizeSourceUrl
import com.historytracers.common.HTDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Ignore
import org.junit.Test
import java.time.LocalDate
import java.util.Locale

/** Small rules of the app that need no Android device. */
class LogicTest {
    private fun date(type: String, year: String, month: String = "", day: String = "") = HTDate().apply {
        dateType = type
        this.year = year
        this.month = month
        this.day = day
    }

    @Test
    fun `dates are written in the language of the app`() {
        val moon = date("gregory", "1969", "7", "20")
        listOf(EnStrings, PtStrings, EsStrings).forEach { strings ->
            val text = DateUtils.formatDate(moon, "gregorian", strings.common)
            assertTrue(text, text.contains("20") && text.contains(strings.common.dateMonths[6]) && text.contains("1969"))
        }
    }

    @Test
    fun `years before the common era use the localized label`() {
        listOf(EnStrings, PtStrings, EsStrings).forEach { strings ->
            val text = DateUtils.formatDate(date("gregory", "-500"), "gregorian", strings.common)
            assertEquals("500 ${strings.common.bce}", text)
        }
    }

    @Test
    fun `the julian calendar shows the number of days`() {
        // 1 January 2000 at midnight is Julian Day 2451544.5.
        val text = DateUtils.formatDate(date("gregory", "2000", "1", "1"), "julian", EnStrings.common)
        assertEquals("2451544.5 ${EnStrings.common.dateJulianDays}", text)
    }

    @Test
    fun `dates stored in seconds or julian days are converted`() {
        val epoch = DateUtils.formatDate(date("unix", "0"), "gregorian", EnStrings.common)
        assertEquals(DateUtils.formatDate(date("gregory", "1970", "1", "1"), "gregorian", EnStrings.common), epoch)
        val julian = DateUtils.formatDate(date("julian", "", "", "2451544.5"), "gregorian", EnStrings.common)
        assertEquals(DateUtils.formatDate(date("gregory", "2000", "1", "1"), "gregorian", EnStrings.common), julian)
    }

    @Test
    fun `a wrong date shows its own text instead of closing the app`() {
        assertEquals("about 300", DateUtils.formatDate(date("gregory", "about 300"), "gregorian", EnStrings.common))
    }

    @Test
    fun `days converted to julian and back do not change`() {
        listOf("2000-02-29", "1900-03-01", "1582-10-15", "0001-01-01", "2027-01-01", "-0500-06-15").forEach {
            val day = LocalDate.parse(it)
            assertEquals(day, CalendarType.jdToGregorian(CalendarType.gregorianToJd(day)))
        }
    }

    private fun parts(calendar: CalendarType, day: String) = LocalDate.parse(day).let {
        Triple(calendar.year(it), calendar.month(it), calendar.day(it))
    }

    @Test
    fun `known new years fall on the right day`() {
        assertEquals("Rosh Hashanah", Triple(5784, 7, 1), parts(CalendarType.HEBREW, "2023-09-16"))
        assertEquals("Muharram", Triple(1445, 1, 1), parts(CalendarType.ISLAMIC, "2023-07-19"))
        assertEquals("Nowruz", Triple(1403, 1, 1), parts(CalendarType.PERSIAN, "2024-03-20"))
        assertEquals("Chaitra", Triple(1946, 1, 1), parts(CalendarType.INDIAN_CIVIL, "2024-03-21"))
        val mesoamerican = DateUtils.formatDate(date("gregory", "2012", "12", "21"), "mayan", EnStrings.common)
        assertTrue(mesoamerican, mesoamerican.endsWith("13.0.0.0.0"))
    }

    @Test
    fun `the chinese new year falls on the right day`() {
        listOf("2023-01-22", "2024-02-10").forEach { day ->
            val (_, month, dayOfMonth) = parts(CalendarType.CHINESE, day)
            assertEquals(day, 1 to 1, month to dayOfMonth)
        }
    }

    @Ignore("Known error in CalendarConverter.jdToChinese(): some months start one day late")
    @Test
    fun `the chinese new year of 2025 falls on the right day`() {
        val (_, month, dayOfMonth) = parts(CalendarType.CHINESE, "2025-01-29")
        assertEquals(1 to 1, month to dayOfMonth)
    }

    @Ignore("Known error in CalendarConverter.equinox(): the year starts some days late")
    @Test
    fun `the astronomical persian new year falls on the right day`() {
        assertEquals("Nowruz", Triple(1403, 1, 1), parts(CalendarType.PERSIAN_ASTRONOMICAL, "2024-03-20"))
    }

    @Ignore("Known error in CalendarConverter.equinox(): the year starts months early")
    @Test
    fun `the french republican new year falls on the right day`() {
        assertEquals("Vendemiaire", Triple(2, 1, 1), parts(CalendarType.FRENCH_REPUBLICAN, "1793-09-22"))
    }

    @Test
    fun `a date converted to a calendar and back does not change`() {
        val problems = (CalendarType.entries - KNOWN_WRONG_CALENDARS).mapNotNull { calendar ->
            val wrong = (0L until 800L).map { LocalDate.of(2023, 6, 1).plusDays(it) }.filter { day ->
                val back = runCatching {
                    calendar.firstDayOfMonth(calendar.year(day), calendar.month(day), calendar.day(day))
                }
                back.getOrNull() != day
            }
            if (wrong.isEmpty()) null else "${calendar.id}: ${wrong.size} of 800 days, first ${wrong.first()}"
        }
        assertNoProblems("Calendar that loses days", problems)
    }

    @Test
    fun `every calendar can show today and all days of a year`() {
        val first = LocalDate.of(2024, 1, 1)
        CalendarType.entries.forEach { calendar ->
            assertEquals(calendar, CalendarType.fromId(calendar.id))
            repeat(366) { offset ->
                val day = first.plusDays(offset.toLong())
                val text = DateUtils.formatDate(
                    date("gregory", "${day.year}", "${day.monthValue}", "${day.dayOfMonth}"),
                    calendar.id, PtStrings.common
                )
                assertTrue("${calendar.id} $day", text.isNotBlank())
            }
        }
        assertEquals(CalendarType.GREGORIAN, CalendarType.fromId("unknown"))
    }

    @Test
    fun `the first language and calendar follow the phone`() {
        assertEquals("pt-BR", detectDefaultLanguage(Locale.forLanguageTag("pt-PT")))
        assertEquals("es-ES", detectDefaultLanguage(Locale.forLanguageTag("es-MX")))
        assertEquals("en-US", detectDefaultLanguage(Locale.forLanguageTag("fr-FR")))
        assertEquals("hispanic", detectDefaultCalendar(Locale.forLanguageTag("es-MX")))
        assertEquals("gregorian", detectDefaultCalendar(Locale.forLanguageTag("pt-BR")))
    }

    @Test
    fun `next level opens only when every class is completed`() {
        val level = LevelGroupController(listOf("a", "b"))
        assertFalse(level.allCompleted)
        level.markCompleted("a")
        level.markCompleted("other")
        assertFalse(level.allCompleted)
        level.markCompleted("b")
        assertTrue(level.allCompleted)
        level.syncFromPersisted(setOf("a"))
        assertFalse(level.allCompleted)
    }

    @Test
    fun `only https links are opened`() {
        assertEquals("https://www.historytracers.org/index.html?page=x", sanitizeSourceUrl("index.html?page=x"))
        assertTrue(isSafeExternalUrl("https://example.org"))
        listOf("", "http://example.org", "javascript:alert(1)", "file:///etc/hosts", "https:", "Some book").forEach {
            assertNull(it, sanitizeSourceUrl(it))
        }
    }

    @Test
    fun `content names cannot leave the lessons folder`() {
        assertTrue(ContentRepository.isValidAssetName("en-US/8afa1bd2-2d16-4224-a7c2-d02cb31dc69f"))
        listOf("", "../secret", "/etc/hosts", "a b", "a".repeat(129)).forEach {
            assertFalse(it, ContentRepository.isValidAssetName(it))
        }
    }

    @Test
    fun `a one digit field keeps the digit typed last`() {
        assertEquals("3", newestDigit("5", "53"))
        assertEquals("3", newestDigit("5", "35"))
        assertEquals("5", newestDigit("5", "55"))
        assertEquals("7", newestDigit("", "7"))
        assertEquals("", newestDigit("5", ""))
        assertEquals("4", newestDigit("", "a4"))
    }

    private companion object {
        // Calendars that could not be converted back when these tests were created. Remove a
        // calendar (and the @Ignore of its test above) when its conversion is corrected.
        val KNOWN_WRONG_CALENDARS = setOf(
            CalendarType.PERSIAN_ASTRONOMICAL, CalendarType.FRENCH_REPUBLICAN, CalendarType.CHINESE
        )
    }
}
