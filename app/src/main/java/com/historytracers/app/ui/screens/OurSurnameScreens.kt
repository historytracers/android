// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import androidx.compose.runtime.Composable
import com.historytracers.app.ui.features.ourSurnameLevelsForLanguage
import com.historytracers.app.ui.features.ourSurnameScreenStringsForLanguage

/** Section recorded in [com.historytracers.app.data.UserPreferences.completedLiteratureAndFactsSections]. */
const val OUR_SURNAME_SECTION_ID = "our_surname"

private const val OUR_SURNAME_RELATIVES_ID = "2edc269d-5776-42fe-a520-78403ecf92ca"
private const val OUR_SURNAME_DIFFERENT_ID = "013e5e7d-3814-45a6-bf8b-303d20315ed9"
private const val OUR_SURNAME_MOVING_ID = "a65918ef-ebae-496b-af34-2863c37ae862"
private const val OUR_SURNAME_WOMEN_ID = "3dd2f784-8653-447c-976a-a475f8c906aa"
private const val OUR_SURNAME_WORDS_ID = "b5eec42b-0091-4f28-b01e-26e50b8baf1a"
private const val OUR_SURNAME_RULES_ID = "334638bd-cb87-4583-b327-dd25d2799ff9"

private val OUR_SURNAME_GAME = SourcesGame(
    smartphoneFile = "d86f2b41-7a0e-4c53-8e97-1b5c93fa6d28",
    endId = "76c566cd-2ab3-463e-a717-25c6302abadc",
    sectionId = OUR_SURNAME_SECTION_ID,
    title = { ourSurnameScreenStringsForLanguage(it).title },
    levels = { ourSurnameLevelsForLanguage(it) },
    // Every game shows how surnames change or are moved to hide a woman.
    minKinds = listOf("surname" to 2, "wish" to 1)
)

/** First question: do relatives always carry the same surname? */
@Composable
fun OurSurnameRelativesScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    SourcesGameTextScreen(
        OUR_SURNAME_GAME,
        OUR_SURNAME_RELATIVES_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigateNext = onNavigateNext
    )
}

/** Relatives can have different surnames, and a surname can be abandoned and used again. */
@Composable
fun OurSurnameDifferentScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    SourcesGameTextScreen(
        OUR_SURNAME_GAME,
        OUR_SURNAME_DIFFERENT_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev,
        onNavigateNext
    )
}

/** Second question: should a surname be moved to hide the women of a family? */
@Composable
fun OurSurnameMovingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    SourcesGameTextScreen(
        OUR_SURNAME_GAME,
        OUR_SURNAME_MOVING_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev,
        onNavigateNext
    )
}

/** Why women were hidden in some family stories. */
@Composable
fun OurSurnameWomenScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    SourcesGameTextScreen(
        OUR_SURNAME_GAME,
        OUR_SURNAME_WOMEN_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev,
        onNavigateNext
    )
}

/** The Leme family and the words used in the levels. */
@Composable
fun OurSurnameWordsScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    SourcesGameTextScreen(
        OUR_SURNAME_GAME,
        OUR_SURNAME_WORDS_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev,
        onNavigateNext
    )
}

@Composable
fun OurSurnameRulesScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    SourcesGameTextScreen(
        OUR_SURNAME_GAME,
        OUR_SURNAME_RULES_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev,
        onNavigateNext
    )
}

@Composable
fun OurSurnameGameScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateToLiteratureAndFacts: () -> Unit = {}
) {
    SourcesGamePlayScreen(
        OUR_SURNAME_GAME,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev,
        onNavigateToLiteratureAndFacts
    )
}
