// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.lessons

import com.historytracers.app.ProjectFiles
import com.historytracers.app.assertNoProblems
import org.junit.Test

/** Checks that the Kotlin screens and the lesson files know each other. */
class LessonScreensTest {
    private val uuid = Regex("\"([0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12})\"")
    private val english = ProjectFiles.lessons.filter { it.language == "en-US" }
    private val idsInCode: Map<String, Set<String>> =
        ProjectFiles.sources.mapValues { (_, code) -> uuid.findAll(code).map { it.groupValues[1] }.toSet() }

    /** A wrong id shows an error instead of the lesson, and its audio does not exist. */
    @Test
    fun `every contentId written in a screen exists in a lesson`() {
        val known = english.flatMap { lesson -> lesson.game.content.map { it.id } }.toSet()
        val contentId = Regex("contentId = " + uuid.pattern)
        assertNoProblems("Unknown contentId", ProjectFiles.sources.flatMap { (path, code) ->
            contentId.findAll(code).map { it.groupValues[1] }.filterNot { it in known }.map { "$path: $it" }
        })
    }

    /** Only for lessons whose screens are chosen by id; some loaders go by position instead. */
    @Test
    fun `no screen of an opened lesson is unreachable`() {
        val allIds = idsInCode.values.flatten().toSet()
        assertNoProblems("Screen that the app never shows", english.filter { it.id in allIds }.flatMap { lesson ->
            val ids = lesson.game.content.map { it.id }
            if (ids.none { it in allIds }) return@flatMap emptyList<String>()
            ids.filter { it !in allIds && it !in KNOWN_HIDDEN_SCREENS }.map { "$lesson: $it" }
        })
    }

    private companion object {
        // Written but not shown yet: "The Size of the Universe" and "What About Inside Us?".
        val KNOWN_HIDDEN_SCREENS = setOf(
            "5adb96b5-732c-43eb-b566-811d9e56e253",
            "5f9e8847-d1bc-4862-a66d-a06c5af9aead"
        )
    }
}
