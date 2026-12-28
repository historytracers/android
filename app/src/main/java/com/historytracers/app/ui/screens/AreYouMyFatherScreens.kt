// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import androidx.compose.runtime.Composable
import com.historytracers.app.ui.features.areYouMyFatherLevelsForLanguage
import com.historytracers.app.ui.features.areYouMyFatherScreenStringsForLanguage

/** Section recorded in [com.historytracers.app.data.UserPreferences.completedLiteratureAndFactsSections]. */
const val ARE_YOU_MY_FATHER_SECTION_ID = "are_you_my_father"

private const val ARE_YOU_MY_FATHER_PARENTS_ID = "d3913e97-00c6-4521-a0af-46460799985e"
private const val ARE_YOU_MY_FATHER_ANCESTORS_ID = "43be4579-d753-4fc2-9e87-ee60dac9741c"
private const val ARE_YOU_MY_FATHER_NAMES_ID = "06c9286b-7669-4372-b9b2-6a6bb40ae035"
private const val ARE_YOU_MY_FATHER_RULES_ID = "561930d8-d75e-4285-af13-e208bcd7eaa4"

private val ARE_YOU_MY_FATHER_GAME = SourcesGame(
    smartphoneFile = "a27d5f08-3c91-4e6b-9b1d-74e8c0d63f15",
    endId = "22dc3e1d-a839-4eff-bd68-9f945c782bcd",
    sectionId = ARE_YOU_MY_FATHER_SECTION_ID,
    title = { areYouMyFatherScreenStringsForLanguage(it).title },
    levels = { areYouMyFatherLevelsForLanguage(it) }
)

/** First question: is it always easy to find the parents of a person? */
@Composable
fun AreYouMyFatherParentsScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    SourcesGameTextScreen(
        ARE_YOU_MY_FATHER_GAME,
        ARE_YOU_MY_FATHER_PARENTS_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigateNext = onNavigateNext
    )
}

/** Second question: can someone invent ancestors? */
@Composable
fun AreYouMyFatherAncestorsScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    SourcesGameTextScreen(
        ARE_YOU_MY_FATHER_GAME,
        ARE_YOU_MY_FATHER_ANCESTORS_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev,
        onNavigateNext
    )
}

/** The last names of the time, the clue used in the levels. */
@Composable
fun AreYouMyFatherNamesScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    SourcesGameTextScreen(
        ARE_YOU_MY_FATHER_GAME,
        ARE_YOU_MY_FATHER_NAMES_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev,
        onNavigateNext
    )
}

@Composable
fun AreYouMyFatherRulesScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    SourcesGameTextScreen(
        ARE_YOU_MY_FATHER_GAME,
        ARE_YOU_MY_FATHER_RULES_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev,
        onNavigateNext
    )
}

@Composable
fun AreYouMyFatherGameScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateToLiteratureAndFacts: () -> Unit = {}
) {
    SourcesGamePlayScreen(
        ARE_YOU_MY_FATHER_GAME,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev,
        onNavigateToLiteratureAndFacts
    )
}
