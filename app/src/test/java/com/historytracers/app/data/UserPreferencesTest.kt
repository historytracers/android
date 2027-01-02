// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import java.time.LocalDate

/** Score, streak, completed classes and backup, saved as the app saves them. */
@RunWith(RobolectricTestRunner::class)
class UserPreferencesTest {
    private val context: Context get() = RuntimeEnvironment.getApplication()
    private val preferences by lazy { UserPreferences(context) }
    private val everyDay = setOf("MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY")
    private val today: LocalDate get() = LocalDate.now()

    /** The app keeps one store per process, so each test starts by emptying it. */
    @Before
    fun emptyStore() = runBlocking<Unit> {
        listOf("getDataStore", "getDriveLinkDataStore").forEach { name ->
            val getter = Class.forName("com.historytracers.app.data.UserPreferencesKt")
                .getDeclaredMethod(name, Context::class.java).apply { isAccessible = true }
            @Suppress("UNCHECKED_CAST")
            (getter.invoke(null, context) as DataStore<Preferences>).edit { it.clear() }
        }
    }

    private suspend fun studiedOn(date: LocalDate, streak: Int) {
        preferences.setStreakDays(everyDay)
        preferences.setStreakCount(streak)
        preferences.setLastCompletedDate(date.toString())
        preferences.setCompletedDates(setOf(date.toString()))
    }

    @Test
    fun `a new user starts with nothing`() = runBlocking {
        assertEquals(0, preferences.score.first())
        assertEquals(0, preferences.streakCount.first())
        assertEquals("gregorian", preferences.calendar.first())
    }

    @Test
    fun `the streak grows only once a day`() = runBlocking {
        studiedOn(today.minusDays(1), streak = 4)
        preferences.recordLessonCompletion()
        preferences.recordLessonCompletion()
        assertEquals(5, preferences.streakCount.first())
        assertTrue(today.toString() in preferences.completedDates.first())
    }

    @Test
    fun `missing a chosen day restarts the streak`() = runBlocking {
        studiedOn(today.minusDays(3), streak = 9)
        assertEquals("The streak is shown broken before studying again", 0, preferences.streakCount.first())
        preferences.recordLessonCompletion()
        assertEquals(1, preferences.streakCount.first())
    }

    @Test
    fun `days that were not chosen do not break the streak`() = runBlocking {
        studiedOn(today.minusDays(3), streak = 9)
        preferences.setStreakDays(setOf(today.dayOfWeek.name))
        preferences.recordLessonCompletion()
        assertEquals(10, preferences.streakCount.first())
    }

    @Test
    fun `a level gives its bonus only once`() = runBlocking {
        preferences.setScore(20)
        assertEquals(30, preferences.claimLevel("level", 10))
        assertNull(preferences.claimLevel("level", 10))
        assertEquals(30, preferences.score.first())
    }

    @Test
    fun `a level with missing classes cannot be claimed`() = runBlocking {
        preferences.markReturningSectionCompleted("a")
        assertNull(preferences.claimReturningLevel(10, listOf("a", "b")))
        preferences.markReturningSectionCompleted("b")
        assertEquals(10, preferences.claimReturningLevel(10, listOf("a", "b")))
    }

    @Test
    fun `reset classes clears the classes and keeps the score`() = runBlocking {
        preferences.setScore(50)
        preferences.markFirstStepsSectionCompleted("my_hands")
        preferences.markFillingSpaces("continuity")
        preferences.claimLevel("level", 0)
        preferences.resetAllClasses()
        assertEquals(50, preferences.score.first())
        assertEquals(emptySet<String>(), preferences.completedFirstStepsSections.first())
        assertEquals(emptySet<String>(), preferences.claimedLevels.first())
    }

    private suspend fun UserPreferences.markFillingSpaces(section: String) = completeFillingSpacesSection(section)

    @Test
    fun `unknown languages and calendars are refused`() = runBlocking {
        preferences.setLanguage("pt-BR")
        preferences.setLanguage("xx-XX")
        assertEquals("pt-BR", preferences.language.first())
        preferences.setCalendar("hebrew")
        preferences.setCalendar("unknown")
        assertEquals("hebrew", preferences.calendar.first())
    }

    @Test
    fun `classes that moved to another hub stay completed`() = runBlocking {
        preferences.markAbacusSectionCompleted("abacus_history")
        preferences.migrateMovedAbacusLessonsToAnotherWayToCount()
        assertTrue("abacus_history" in preferences.completedAnotherWayToCountSections.first())
    }

    @Test
    fun `a backup brings the progress back`() = runBlocking {
        preferences.setScore(80)
        preferences.markFirstStepsSectionCompleted("my_hands")
        val backup = preferences.exportBackupJson()
        emptyStore()
        assertTrue(preferences.mergeBackupJson(backup))
        assertEquals(80, preferences.score.first())
        assertEquals(setOf("my_hands"), preferences.completedFirstStepsSections.first())
    }

    @Test
    fun `an old backup never takes progress away`() = runBlocking {
        preferences.setScore(10)
        preferences.markFirstStepsSectionCompleted("my_hands")
        val old = preferences.exportBackupJson()
        preferences.setScore(90)
        preferences.markFirstStepsSectionCompleted("numbers")
        assertTrue(preferences.mergeBackupJson(old))
        assertEquals(90, preferences.score.first())
        assertEquals(setOf("my_hands", "numbers"), preferences.completedFirstStepsSections.first())
    }

    @Test
    fun `a damaged backup is refused and changes nothing`() = runBlocking {
        preferences.setScore(10)
        listOf("", "not json", "{}", "[]", """{"schema":99,"values":{}}""", """{"schema":1}""").forEach {
            assertFalse(it, preferences.mergeBackupJson(it))
        }
        // A value of the wrong type is skipped.
        preferences.mergeBackupJson("""{"schema":1,"values":{"score":{"type":"string","value":"999"}}}""")
        assertEquals(10, preferences.score.first())
    }
}
