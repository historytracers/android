// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app

import com.google.gson.Gson
import com.historytracers.common.SMGameFile
import java.io.File

/** The three languages every text of the app must exist in. */
val LANGUAGES = listOf("en-US", "pt-BR", "es-ES")

/** A lesson file of `common/src/smartphone/<language>/<id>.json`. */
class Lesson(val language: String, val id: String, val game: SMGameFile) {
    override fun toString(): String = "$language/$id \"${game.title}\""
}

/** Access to the project's own files, so the tests check exactly what is shipped. */
object ProjectFiles {
    private val root: File = generateSequence(File("").absoluteFile) { it.parentFile }
        .first { File(it, "settings.gradle.kts").exists() }

    val assets = File(root, "app/src/main/assets")
    val kotlinSources = File(root, "app/src/main/java/com/historytracers/app")
    private val lessonsRoot = File(root, "common/src/smartphone")

    fun lessonFileNames(language: String): Set<String> =
        File(lessonsRoot, language).listFiles { file -> file.extension == "json" }
            .orEmpty().map { it.name }.toSet()

    val lessons: List<Lesson> by lazy {
        LANGUAGES.flatMap { language ->
            lessonFileNames(language).sorted().map { name ->
                val json = File(lessonsRoot, "$language/$name").readText()
                Lesson(language, name.removeSuffix(".json"), Gson().fromJson(json, SMGameFile::class.java))
            }
        }
    }

    /** Every Kotlin file of the app, by path relative to the app package. */
    val sources: Map<String, String> by lazy {
        kotlinSources.walkTopDown().filter { it.extension == "kt" }
            .associate { it.relativeTo(kotlinSources).invariantSeparatorsPath to it.readText() }
    }
}

/** Fails listing every problem at once, so one run shows all that must be corrected. */
fun assertNoProblems(rule: String, problems: List<String>) {
    if (problems.isNotEmpty()) {
        throw AssertionError("$rule (${problems.size}):\n- " + problems.joinToString("\n- "))
    }
}
