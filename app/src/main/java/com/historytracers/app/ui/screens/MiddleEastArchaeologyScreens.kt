// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import androidx.compose.runtime.Composable
import com.historytracers.app.ui.features.middleEastArchaeologyLevelsForLanguage
import com.historytracers.app.ui.features.middleEastArchaeologyScreenStringsForLanguage

/** Section recorded in [com.historytracers.app.data.UserPreferences.completedLiteratureAndFactsSections]. */
const val MIDDLE_EAST_ARCHAEOLOGY_SECTION_ID = "middle_east_archaeology"

private const val MIDDLE_EAST_ARCHAEOLOGY_KING_LIST_ID = "0cbccce4-934d-4500-8071-048a51a79033"
private const val MIDDLE_EAST_ARCHAEOLOGY_RULES_ID = "7a6b664e-678f-4d55-bfd1-01e06f435117"

private val MIDDLE_EAST_ARCHAEOLOGY_GAME = SourcesGame(
    smartphoneFile = "c5a80e3d-17f6-4b92-8d4e-6f2b90a7315c",
    endId = "cc4d4e37-affb-4605-88e7-1e60f0ca1d9b",
    sectionId = MIDDLE_EAST_ARCHAEOLOGY_SECTION_ID,
    title = { middleEastArchaeologyScreenStringsForLanguage(it).title },
    levels = { middleEastArchaeologyLevelsForLanguage(it) }
)

/** The Sumerian King List: the image is shown before the player reaches the levels. */
@Composable
fun MiddleEastArchaeologyKingListScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    SourcesGameTextScreen(
        MIDDLE_EAST_ARCHAEOLOGY_GAME,
        MIDDLE_EAST_ARCHAEOLOGY_KING_LIST_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigateNext = onNavigateNext
    )
}

@Composable
fun MiddleEastArchaeologyRulesScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    SourcesGameTextScreen(
        MIDDLE_EAST_ARCHAEOLOGY_GAME,
        MIDDLE_EAST_ARCHAEOLOGY_RULES_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev,
        onNavigateNext
    )
}

@Composable
fun MiddleEastArchaeologyGameScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateToLiteratureAndFacts: () -> Unit = {}
) {
    SourcesGamePlayScreen(
        MIDDLE_EAST_ARCHAEOLOGY_GAME,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev,
        onNavigateToLiteratureAndFacts
    )
}
