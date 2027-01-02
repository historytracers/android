// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.historytracers.app.ui.components.AnswerSection
import com.historytracers.app.ui.components.YesNoQuestion
import com.historytracers.common.SMGameContent
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** The Yes/No section shared by every class: buttons, messages and points. */
@RunWith(RobolectricTestRunner::class)
class AnswerSectionTest {
    @get:Rule
    val compose = createComposeRule()

    private val points = mutableListOf<Int>()

    private fun show(strings: UiStrings, answer: String, score: Int = 2, ownMessage: String? = null) {
        val question = SMGameContent().apply {
            this.answer = answer
            this.score = score
        }
        compose.setContent {
            CompositionLocalProvider(LocalUiStrings provides strings) {
                Column {
                    if (ownMessage == null) AnswerSection(question, { points += it })
                    else AnswerSection(question, { points += it }, ownMessage)
                }
            }
        }
    }

    private fun checkRight(strings: UiStrings) {
        show(strings, answer = "yes")
        compose.onNodeWithText(strings.common.yes).performClick()
        compose.onNodeWithText(strings.common.correct, substring = true).assertIsDisplayed()
        compose.onNodeWithText(strings.common.scoreDoubledMessage).assertIsDisplayed()
        // The question is answered once: the buttons leave the screen.
        compose.onNodeWithText(strings.common.yes).assertDoesNotExist()
        compose.onNodeWithText(strings.common.no).assertDoesNotExist()
        assertEquals(listOf(2), points)
    }

    private fun checkWrong(strings: UiStrings) {
        show(strings, answer = "No")
        compose.onNodeWithText(strings.common.yes).performClick()
        compose.onNodeWithText(strings.common.wrongAnswerMessage).assertIsDisplayed()
        compose.onNodeWithText(strings.common.scoreDoubledMessage).assertDoesNotExist()
        assertEquals(listOf(1), points)
    }

    @Test fun `right answer in English`() = checkRight(EnStrings)
    @Test fun `right answer in Portuguese`() = checkRight(PtStrings)
    @Test fun `right answer in Spanish`() = checkRight(EsStrings)
    @Test fun `wrong answer in English`() = checkWrong(EnStrings)
    @Test fun `wrong answer in Portuguese`() = checkWrong(PtStrings)
    @Test fun `wrong answer in Spanish`() = checkWrong(EsStrings)

    @Test
    fun `no is the right answer when the lesson says so`() {
        show(EnStrings, answer = "no")
        compose.onNodeWithText(EnStrings.common.no).performClick()
        compose.onNodeWithText(EnStrings.common.scoreDoubledMessage).assertIsDisplayed()
        assertEquals(listOf(2), points)
    }

    /** The message promises a point, so a question worth 1 cannot give 0. */
    @Test
    fun `a wrong answer always gives a point`() {
        show(EnStrings, answer = "yes", score = 1)
        compose.onNodeWithText(EnStrings.common.no).performClick()
        assertEquals(listOf(1), points)
    }

    @Test
    fun `a question can have its own explanation`() {
        show(EnStrings, answer = "yes", ownMessage = "Look at the beads")
        compose.onNodeWithText(EnStrings.common.no).performClick()
        compose.onNodeWithText("Look at the beads").assertIsDisplayed()
        compose.onNodeWithText(EnStrings.common.wrongAnswerMessage).assertDoesNotExist()
    }

    @Test
    fun `a question outside a lesson file reports the result`() {
        val results = mutableListOf<Boolean>()
        compose.setContent {
            CompositionLocalProvider(LocalUiStrings provides EnStrings) {
                Column { YesNoQuestion(correctAnswer = true, onAnswered = { results += it }) }
            }
        }
        compose.onNodeWithText(EnStrings.common.no).performClick()
        assertEquals(listOf(false), results)
    }
}
