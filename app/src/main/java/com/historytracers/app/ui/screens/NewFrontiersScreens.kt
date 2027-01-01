// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.features.newFrontiersScreenStringsForLanguage

/** Section recorded in [com.historytracers.app.data.UserPreferences.completedFillingSpacesSections]. */
const val NEW_FRONTIERS_SECTION_ID = "new_frontiers"

private const val SMARTPHONE_GAME_FILE = "e6dda8af-21e0-4d27-a366-458e5fc5f6ab"

private const val INTRO_ID = "160314f7-6f2c-4a5f-ae30-6c3cde7fc38a"
private const val FIRST_STEP_ID = "77ae00d7-0b8a-400e-ba67-a0e6811e5f3c"
private const val NOTATION_ID = "efe43e6e-15b1-44fa-b32d-0b14ab22717e"
private const val COMPARING_ID = "8e5b0d96-a4a0-456c-8cf7-983a0893a4ae"
private const val THINKING_ID = "8f339e7d-dd3b-4b68-8ab6-113fefc5c4ba"
private const val CLOSER_ID = "d9054b9e-b73d-4e3a-b0ea-ad3aa730f046"
private const val NEXT_INTERVAL_ID = "c1e3aad9-b2a8-49b1-b173-08ab98c2ee74"
private const val CONCLUSION_ID = "eefe746d-b5f1-4410-b152-d5a17036090a"

private val NEW_FRONTIERS_CLASS = FillingSpacesClass(
    smartphoneFile = SMARTPHONE_GAME_FILE,
    sectionId = NEW_FRONTIERS_SECTION_ID,
    texts = { language ->
        val strings = newFrontiersScreenStringsForLanguage(language)
        FillingSpacesClassTexts(strings.title, strings.wrongAnswerMessage, strings.scoreDoubledMessage)
    },
    figure = { contentId -> NewFrontiersFigureFor(contentId) }
)

/** Introduction: areas split into small rectangles, and how to name the values inside one. */
@Composable
fun NewFrontiersIntroScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = NEW_FRONTIERS_CLASS,
        contentId = INTRO_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigateNext = onNavigateNext
    )
}

/** Ten rectangles again, now between 0 and 1, whose marks have no name yet. */
@Composable
fun NewFrontiersFirstStepScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = NEW_FRONTIERS_CLASS,
        contentId = FIRST_STEP_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** The decimal separator gives a name to each mark between 0 and 1. */
@Composable
fun NewFrontiersNotationScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = NEW_FRONTIERS_CLASS,
        contentId = NOTATION_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** The path from 0 to 10 beside the path from 0 to 1. */
@Composable
fun NewFrontiersComparingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = NEW_FRONTIERS_CLASS,
        contentId = COMPARING_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Yes/No question: which decimal is closer to the next whole number? */
@Composable
fun NewFrontiersThinkingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = NEW_FRONTIERS_CLASS,
        contentId = THINKING_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Answer: the digit after the separator shows how close the next whole number is. */
@Composable
fun NewFrontiersCloserScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = NEW_FRONTIERS_CLASS,
        contentId = CLOSER_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** The same idea between 1 and 2. */
@Composable
fun NewFrontiersNextIntervalScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = NEW_FRONTIERS_CLASS,
        contentId = NEXT_INTERVAL_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Conclusion: completes the class and returns to its hub. */
@Composable
fun NewFrontiersConclusionScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateToFillingSpaces: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = NEW_FRONTIERS_CLASS,
        contentId = CONCLUSION_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateToFillingSpaces = onNavigateToFillingSpaces
    )
}

/** Whole numbers from 0 to 10. */
private val WHOLE_LABELS = (0..10).map { it.toString() }

/** Only the two ends of the space between 0 and 1. */
private val ENDS_LABELS = List(11) { if (it == 0) "0" else if (it == 10) "1" else "" }

/** The marks from [whole] to the next whole number: 0.0, 0.1, ..., 1.0. */
internal fun decimalLabels(whole: Int, separator: String): List<String> =
    (0..10).map { "${whole + it / 10}$separator${it % 10}" }

/** Figure of each screen, as in the graphs of the original text; the conclusion has none. */
@Composable
private fun NewFrontiersFigureFor(contentId: String) {
    val separator = newFrontiersScreenStringsForLanguage(LocalAppLanguage.current).decimalSeparator
    when (contentId) {
        INTRO_ID -> PaperOnPath(labels = WHOLE_LABELS, parts = 10)
        FIRST_STEP_ID -> PaperOnPath(labels = ENDS_LABELS, parts = 10)
        NOTATION_ID, THINKING_ID -> PaperOnPath(labels = decimalLabels(0, separator), parts = 10)
        COMPARING_ID -> {
            PaperOnPath(labels = WHOLE_LABELS, parts = 10)
            Spacer(Modifier.height(16.dp))
            PaperOnPath(labels = decimalLabels(0, separator), parts = 10)
        }
        // The two rectangles between 0.8 and 1.0.
        CLOSER_ID -> PaperOnPath(labels = decimalLabels(0, separator), parts = 10, highlightedParts = 8..9)
        NEXT_INTERVAL_ID -> PaperOnPath(labels = decimalLabels(1, separator), parts = 10)
    }
}
