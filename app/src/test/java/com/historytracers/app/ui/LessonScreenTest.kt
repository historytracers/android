// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.historytracers.app.ui.features.socratesScreenStringsForLanguage
import com.historytracers.app.ui.screens.SocratesQuestionScreen
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** Opens a real class with its real lesson file and answers its question. */
@OptIn(ExperimentalTestApi::class)
@RunWith(RobolectricTestRunner::class)
class LessonScreenTest {
    @get:Rule
    val compose = createComposeRule()

    private var score by mutableIntStateOf(100)

    private fun open(language: String, strings: UiStrings) {
        compose.setContent {
            CompositionLocalProvider(LocalUiStrings provides strings, LocalAppLanguage provides language) {
                SocratesQuestionScreen(currentScore = score, onScoreChanged = { score = it })
            }
        }
        compose.waitUntilAtLeastOneExists(hasText(strings.common.yes), 10_000)
        compose.onNodeWithText(socratesScreenStringsForLanguage(language).title).assertIsDisplayed()
    }

    @Test
    fun `a right answer doubles the points of the screen`() {
        open("pt-BR", PtStrings)
        compose.runOnIdle { assertEquals("Points for opening the screen", 102, score) }
        compose.onNodeWithText(PtStrings.common.yes).performClick()
        compose.onNodeWithText(PtStrings.common.scoreDoubledMessage).assertIsDisplayed()
        compose.runOnIdle { assertEquals(104, score) }
    }

    @Test
    fun `a wrong answer gives one more point`() {
        open("es-ES", EsStrings)
        compose.onNodeWithText(EsStrings.common.no).performClick()
        compose.onNodeWithText(EsStrings.common.wrongAnswerMessage).assertIsDisplayed()
        compose.runOnIdle { assertEquals(103, score) }
    }
}
