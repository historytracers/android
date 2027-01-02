// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui

import com.historytracers.app.ProjectFiles
import com.historytracers.app.assertNoProblems
import com.historytracers.app.ui.features.EnFirstStepsScreenStrings
import com.historytracers.app.ui.features.EsFirstStepsScreenStrings
import com.historytracers.app.ui.features.PtFirstStepsScreenStrings
import com.historytracers.app.ui.features.countingWithBonesScreenStringsForLanguage
import com.historytracers.app.ui.features.firstHandsScreenStringsForLanguage
import com.historytracers.app.ui.features.firstVoiceScreenStringsForLanguage
import com.historytracers.app.ui.features.familyPart1ScreenStringsForLanguage
import com.historytracers.app.ui.features.howDoILearnScreenStringsForLanguage
import com.historytracers.app.ui.features.hubTitleStringsForLanguage
import com.historytracers.app.ui.features.learningInLayersScreenStringsForLanguage
import com.historytracers.app.ui.features.limitsMinMaxScreenStringsForLanguage
import com.historytracers.app.ui.features.sunTzuLearningScreenStringsForLanguage
import com.historytracers.app.ui.features.theZeroScreenStringsForLanguage
import com.historytracers.app.ui.features.towardInfinityScreenStringsForLanguage
import com.historytracers.app.ui.features.whereAreTheyScreenStringsForLanguage
import com.historytracers.app.ui.features.whoAmIScreenStringsForLanguage
import com.historytracers.app.ui.features.advancingAndComplementingScreenStringsForLanguage
import com.historytracers.app.ui.features.carryOrNotCarryScreenStringsForLanguage
import com.historytracers.app.ui.features.carryingInAdditionScreenStringsForLanguage
import com.historytracers.app.ui.features.orderOfAdditionScreenStringsForLanguage
import com.historytracers.app.ui.features.playingWithAxiomsScreenStringsForLanguage
import com.historytracers.app.ui.features.practicingAdditionChosenScreenStringsForLanguage
import com.historytracers.app.ui.features.practicingAdditionRoadScreenStringsForLanguage
import com.historytracers.app.ui.features.practicingAdditionTypedScreenStringsForLanguage
import com.historytracers.app.ui.features.roadToSomewhereScreenStringsForLanguage
import com.historytracers.app.ui.features.runningAmongNumbersScreenStringsForLanguage
import com.historytracers.app.ui.features.sunTzuAdditionScreenStringsForLanguage
import com.historytracers.app.ui.features.walkAmongNumbersScreenStringsForLanguage
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.lang.reflect.Modifier

/** Checks the texts written in Kotlin (`ui/features` and `UiStrings.kt`) in the three languages. */
class TranslationsTest {
    private class Group(val name: String, val english: Any, val portuguese: Any, val spanish: Any)

    private val groups: List<Group> by lazy {
        val files = ProjectFiles.sources.keys.filter { it.startsWith("ui/features/") && it.endsWith("Strings.kt") } +
            "ui/UiStrings.kt"
        files.flatMap { path ->
            val type = Class.forName("com.historytracers.app." + path.removeSuffix(".kt").replace('/', '.') + "Kt")
            val getters = type.methods.filter { Modifier.isStatic(it.modifiers) && it.parameterCount == 0 }
                .associateBy { it.name }
            getters.keys.filter { it.startsWith("getEn") }.map { name ->
                fun value(language: String): Any = getters["get$language" + name.removePrefix("getEn")]
                    ?.invoke(null) ?: throw AssertionError("$path: $name has no $language version")
                Group(name.removePrefix("getEn"), value("En"), value("Pt"), value("Es"))
            }
        }
    }

    /** Every text inside [value], by its path: fields, lists and nested groups. */
    private fun texts(value: Any?, path: String): Map<String, String> = when (value) {
        null -> emptyMap()
        is String -> mapOf(path to value)
        is List<*> -> value.flatMapIndexed { index, item -> texts(item, "$path[$index]").toList() }.toMap()
        is Map<*, *> -> value.flatMap { (key, item) -> texts(item, "$path[$key]").toList() }.toMap()
        else -> if (!value.javaClass.name.startsWith("com.historytracers.app.ui")) emptyMap() else {
            value.javaClass.declaredFields.filterNot { Modifier.isStatic(it.modifiers) }.flatMap { field ->
                field.isAccessible = true
                texts(field.get(value), "$path.${field.name}").toList()
            }.toMap()
        }
    }

    /** `%d`, `%s`, `%1$d`...: a missing one shows a wrong text, an extra one closes the app. */
    private fun placeholders(text: String): List<String> =
        Regex("%(?:\\d+\\$)?[0-9.,]*[a-zA-Z]").findAll(text.replace("%%", "")).map { it.value }.sorted().toList()

    @Test
    fun `the three languages have the same texts`() {
        assertTrue("Too few groups of texts were found: ${groups.size}", groups.size > 100)
        assertNoProblems("Text missing in a language", groups.flatMap { group ->
            val english = texts(group.english, group.name).keys
            listOf("Pt" to group.portuguese, "Es" to group.spanish).flatMap { (language, value) ->
                val keys = texts(value, group.name).keys
                ((english - keys) + (keys - english)).map { "$language: $it" }
            }
        })
    }

    @Test
    fun `a text written in English is not empty in the other languages`() {
        assertNoProblems("Empty translation", groups.flatMap { group ->
            val english = texts(group.english, group.name)
            listOf("Pt" to group.portuguese, "Es" to group.spanish).flatMap { (language, value) ->
                texts(value, group.name).filter { (key, text) -> text.isBlank() && !english[key].isNullOrBlank() }
                    .map { "$language: ${it.key}" }
            }
        })
    }

    @Test
    fun `translations keep the same number and text marks`() {
        assertNoProblems("Different % marks", groups.flatMap { group ->
            val english = texts(group.english, group.name)
            listOf("Pt" to group.portuguese, "Es" to group.spanish).flatMap { (language, value) ->
                texts(value, group.name)
                    .filter { (key, text) -> placeholders(text) != placeholders(english[key].orEmpty()) }
                    .map { "$language: ${it.key}: \"${english[it.key]}\" / \"${it.value}\"" }
            }
        })
    }

    /** The result messages of the Yes/No questions live only in `UiStrings.kt`. */
    @Test
    fun `the yes and no messages are not copied into the screens`() {
        val shared = listOf(EnStrings, PtStrings, EsStrings)
            .flatMap { listOf(it.common.wrongAnswerMessage, it.common.scoreDoubledMessage) }.toSet()
        assertNoProblems("Copied message", groups.filterNot { it.english is UiStrings }.flatMap { group ->
            listOf(group.english, group.portuguese, group.spanish).flatMap { value ->
                texts(value, group.name).filterValues { it in shared }.keys
            }
        })
    }

    @Test
    fun `hub buttons have the title of the class they open`() {
        listOf("en-US", "pt-BR", "es-ES").forEach { language ->
            val hub = hubTitleStringsForLanguage(language)
            val firstSteps = when (language) {
                "pt-BR" -> PtFirstStepsScreenStrings
                "es-ES" -> EsFirstStepsScreenStrings
                else -> EnFirstStepsScreenStrings
            }
            val whoAmI = whoAmIScreenStringsForLanguage(language)
            assertEquals(learningInLayersScreenStringsForLanguage(language).title, whoAmI.learningInLayers)
            assertEquals(howDoILearnScreenStringsForLanguage(language).title, whoAmI.howDoILearn)
            assertEquals(sunTzuLearningScreenStringsForLanguage(language).title, whoAmI.sunTzuAndLearning)
            assertEquals(firstHandsScreenStringsForLanguage(language).title, firstSteps.firstHands)
            assertEquals(firstVoiceScreenStringsForLanguage(language).title, firstSteps.firstVoice)
            assertEquals(countingWithBonesScreenStringsForLanguage(language).title, firstSteps.countingWithBones)
            assertEquals(theZeroScreenStringsForLanguage(language).title, firstSteps.weHaveZero)
            assertEquals(limitsMinMaxScreenStringsForLanguage(language).title, firstSteps.limitsMinMax)
            assertEquals(whereAreTheyScreenStringsForLanguage(language).title, firstSteps.whereAreThey)
            assertEquals(towardInfinityScreenStringsForLanguage(language).title, hub.goingToInfinity)
            assertEquals(familyPart1ScreenStringsForLanguage(language).title, hub.familyPart1)

            val road = roadToSomewhereScreenStringsForLanguage(language)
            assertEquals(hub.aRoadToSomewhere, road.title)
            assertEquals(walkAmongNumbersScreenStringsForLanguage(language).title, road.walkAmongNumbers)
            assertEquals(carryingInAdditionScreenStringsForLanguage(language).title, road.carryingInAddition)
            assertEquals(orderOfAdditionScreenStringsForLanguage(language).title, road.theOrderOfAddition)
            assertEquals(playingWithAxiomsScreenStringsForLanguage(language).title, road.playingWithAxioms)
            assertEquals(runningAmongNumbersScreenStringsForLanguage(language).title, road.runningAmongNumbers)
            assertEquals(advancingAndComplementingScreenStringsForLanguage(language).title, road.advancingAndComplementing)
            assertEquals(carryOrNotCarryScreenStringsForLanguage(language).title, road.carryOrNotCarry)
            assertEquals(sunTzuAdditionScreenStringsForLanguage(language).title, road.sunTzuAddition)
            assertEquals(practicingAdditionRoadScreenStringsForLanguage(language).title, road.practicingAddition)
            assertEquals(practicingAdditionTypedScreenStringsForLanguage(language).title, road.practicingAdditionTyped)
            assertEquals(practicingAdditionChosenScreenStringsForLanguage(language).title, road.practicingAdditionChosen)
        }
    }
}
