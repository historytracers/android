// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.lessons

import com.historytracers.app.LANGUAGES
import com.historytracers.app.Lesson
import com.historytracers.app.ProjectFiles
import com.historytracers.app.assertNoProblems
import com.historytracers.app.ui.components.localAssetUriFor
import com.historytracers.app.ui.components.sanitizeSourceUrl
import com.historytracers.common.SMGameContent
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/** Checks every lesson file of `common/src/smartphone`, in the three languages. */
class LessonFilesTest {
    private val lessons = ProjectFiles.lessons

    private fun screens(): List<Triple<Lesson, Int, SMGameContent>> = lessons.flatMap { lesson ->
        lesson.game.content.orEmpty().mapIndexed { index, screen -> Triple(lesson, index + 1, screen) }
    }

    private fun isYesOrNo(answer: Any): Boolean = answer.toString().lowercase() in setOf("yes", "no")

    @Test
    fun `every lesson exists in the three languages`() {
        val english = ProjectFiles.lessonFileNames("en-US")
        assertTrue("No lesson was found", english.isNotEmpty())
        LANGUAGES.forEach { assertEquals(it, english, ProjectFiles.lessonFileNames(it)) }
    }

    @Test
    fun `every lesson has a title and screens with unique ids`() {
        assertNoProblems("Incomplete lesson", lessons.mapNotNull { lesson ->
            val ids = lesson.game.content.orEmpty().map { it.id }
            when {
                lesson.game.type != "sm_game" -> "$lesson: type is ${lesson.game.type}"
                lesson.game.title.isNullOrBlank() -> "$lesson: no title"
                ids.isEmpty() -> "$lesson: no screens"
                ids.any { it.isNullOrBlank() } -> "$lesson: a screen has no id"
                ids.size != ids.toSet().size -> "$lesson: two screens have the same id"
                else -> null
            }
        })
    }

    @Test
    fun `translations have the same screens, answers and points`() {
        val problems = lessons.groupBy { it.id }.values.flatMap { translations ->
            fun shape(lesson: Lesson) = lesson.game.content.orEmpty()
                .map { Triple(it.id, it.answer?.toString()?.lowercase(), it.score) }
            val english = translations.first { it.language == "en-US" }
            translations.filter { shape(it) != shape(english) }.map { "$it differs from English" }
        }
        assertNoProblems("Translations out of step", problems)
    }

    @Test
    fun `every screen starts with a title`() {
        assertNoProblems("Screen without a #### title", screens().mapNotNull { (lesson, number, screen) ->
            val first = screen.text?.firstOrNull()
            val hasTitle = first?.format?.contains("markdown") == true &&
                Regex("^#### \\S").containsMatchIn(first.text.orEmpty())
            if (hasTitle) null else "$lesson, screen $number"
        })
    }

    @Test
    fun `no text is empty and bold marks are closed`() {
        assertNoProblems("Broken text", screens().flatMap { (lesson, number, screen) ->
            screen.text.orEmpty().mapNotNull { entry ->
                val text = entry.text.orEmpty()
                when {
                    text.isBlank() -> "$lesson, screen $number: empty text"
                    text.split("**").size % 2 == 0 -> "$lesson, screen $number: ** not closed"
                    text.split("===").size % 2 == 0 -> "$lesson, screen $number: === not closed"
                    else -> null
                }
            }
        })
    }

    @Test
    fun `questions are answered with yes or no`() {
        assertNoProblems("Unknown answer", screens().mapNotNull { (lesson, number, screen) ->
            screen.answer?.takeUnless(::isYesOrNo)?.let { "$lesson, screen $number: answer is $it" }
        })
    }

    /** A wrong answer gives half of the score, and its message promises 1 point. */
    @Test
    fun `questions are worth at least 2 points`() {
        assertNoProblems("Question worth too little", screens().mapNotNull { (lesson, number, screen) ->
            if (screen.answer != null && screen.score < 2) "$lesson, screen $number: score ${screen.score}" else null
        })
    }

    @Test
    fun `next and previous point to screens of the same lesson`() {
        assertNoProblems("Broken link between screens", screens().flatMap { (lesson, number, screen) ->
            val ids = lesson.game.content.map { it.id }
            listOfNotNull(screen.next, screen.prev)
                .filter { it.isNotBlank() && it !in ids && (lesson.id to it) !in KNOWN_BROKEN_LINKS }
                .map { "$lesson, screen $number -> $it" }
        })
    }

    @Test
    fun `every source has a name and a link that can be opened`() {
        assertNoProblems("Source that cannot be opened", screens().flatMap { (lesson, number, screen) ->
            screen.sourceMenu.orEmpty()
                .filter { it.text.isNullOrBlank() || sanitizeSourceUrl(it.page.orEmpty()) == null }
                .filter { (lesson.id to it.page.orEmpty()) !in KNOWN_SOURCES_WITHOUT_LINK }
                .map { "$lesson, screen $number: ${it.text} -> ${it.page}" }
        })
    }

    @Test
    fun `every date mark has its date`() {
        assertNoProblems("<htdateN> without a date", screens().flatMap { (lesson, number, screen) ->
            screen.text.orEmpty().flatMap { entry ->
                Regex("<htdate(\\d+)>").findAll(entry.text.orEmpty())
                    .filter { it.groupValues[1].toInt() >= entry.fillDates.orEmpty().size }
                    .map { "$lesson, screen $number: ${it.value}" }
            }
        })
    }

    @Test
    fun `images bundled with the app exist`() {
        val urls = screens().flatMap { (_, _, screen) ->
            screen.text.orEmpty().flatMap { entry ->
                Regex("<img[^>]*src\\s*=\\s*[\"']([^\"']+)").findAll(entry.text.orEmpty()).map { it.groupValues[1] }
            }
        }.toSet()
        val bundled = urls.mapNotNull { url -> localAssetUriFor(url)?.removePrefix("file:///android_asset/") }
        assertTrue("No bundled image was found", bundled.isNotEmpty())
        assertNoProblems("Bundled image missing", bundled.filterNot { File(ProjectFiles.assets, it).exists() })
        assertNoProblems("Image address that is not https", urls.filterNot { it.startsWith("https://") })
    }

    private companion object {
        // Problems that existed when these tests were created. Remove an entry when it is
        // corrected; never add one to make a new lesson pass.
        val KNOWN_BROKEN_LINKS = setOf(
            "8afa1bd2-2d16-4224-a7c2-d02cb31dc69f" to "f81a230b-4956-4ed7-9b3a-a832e01f5027"
        )
        val KNOWN_SOURCES_WITHOUT_LINK = setOf(
            "93b8800e-6f1d-4a79-b53f-7607a59f96b2" to "Homo erectus - Homo ergaster",
            "a27d5f08-3c91-4e6b-9b1d-74e8c0d63f15" to "http://hdl.handle.net/10400.26/1830",
            "c5a80e3d-17f6-4b92-8d4e-6f2b90a7315c" to "http://www.jstor.org/stable/545577",
            "ba31be57-9c2b-484f-ad79-3e3f39ee41ae" to "",
            "f0d93bc2-6685-4feb-b173-d58a41412bad" to ""
        )
    }
}
