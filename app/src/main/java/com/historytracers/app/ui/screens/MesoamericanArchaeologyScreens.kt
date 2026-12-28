// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import androidx.compose.runtime.Composable
import com.historytracers.app.ui.features.mesoamericanArchaeologyLevelsForLanguage
import com.historytracers.app.ui.features.mesoamericanArchaeologyScreenStringsForLanguage

/** Section recorded in [com.historytracers.app.data.UserPreferences.completedLiteratureAndFactsSections]. */
const val MESOAMERICAN_ARCHAEOLOGY_SECTION_ID = "mesoamerican_archaeology"

private const val MESOAMERICAN_ARCHAEOLOGY_ALTAR_Q_ID = "d634a323-c9e2-49e3-ad90-34f0c8ba54d2"
private const val MESOAMERICAN_ARCHAEOLOGY_RULES_ID = "bb3c7d18-825e-4a9b-a961-ca7bc9eb9228"

private val MESOAMERICAN_ARCHAEOLOGY_GAME = SourcesGame(
    smartphoneFile = "e94b6c17-2a5d-4f38-b1c6-83d07f5ea2b9",
    endId = "ce499663-65c1-4816-980a-667bac7ab123",
    sectionId = MESOAMERICAN_ARCHAEOLOGY_SECTION_ID,
    title = { mesoamericanArchaeologyScreenStringsForLanguage(it).title },
    levels = { mesoamericanArchaeologyLevelsForLanguage(it) }
)

/** Altar Q: the image is shown before the player reaches the levels. */
@Composable
fun MesoamericanArchaeologyAltarQScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    SourcesGameTextScreen(
        MESOAMERICAN_ARCHAEOLOGY_GAME,
        MESOAMERICAN_ARCHAEOLOGY_ALTAR_Q_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigateNext = onNavigateNext
    )
}

@Composable
fun MesoamericanArchaeologyRulesScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    SourcesGameTextScreen(
        MESOAMERICAN_ARCHAEOLOGY_GAME,
        MESOAMERICAN_ARCHAEOLOGY_RULES_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev,
        onNavigateNext
    )
}

@Composable
fun MesoamericanArchaeologyGameScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateToLiteratureAndFacts: () -> Unit = {}
) {
    SourcesGamePlayScreen(
        MESOAMERICAN_ARCHAEOLOGY_GAME,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev,
        onNavigateToLiteratureAndFacts
    )
}
