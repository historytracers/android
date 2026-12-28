// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import androidx.compose.runtime.Composable
import com.historytracers.app.ui.features.reviewingScreenStringsForLanguage

/** Section recorded in [com.historytracers.app.data.UserPreferences.completedLiteratureAndFactsSections]. */
const val REVIEWING_SECTION_ID = "reviewing"

private const val REVIEWING_INTRO_ID = "53ab98c2-a5bb-4ebf-9e14-1613e32221af"
private const val REVIEWING_AUTHORS_ID = "63cf8504-762e-463a-8864-4c7743de6438"
private const val REVIEWING_DETECTIVES_ID = "aa67edf2-e6c5-4f8f-824f-5e099cd06c4d"
private const val REVIEWING_PEOPLE_ID = "a7015bc5-4cfa-48c5-8753-b15958ef6a93"
private const val REVIEWING_QUESTION_ID = "8813d2cd-e933-4baa-8bd6-8666cf1e9144"
private const val REVIEWING_SCIENCE_ID = "24e5296b-0196-4f0b-b826-b5649cbc9cce"
private const val REVIEWING_STORY_ID = "66d23fcd-8093-4726-a101-54fa76c977d3"
private const val REVIEWING_CONCLUSION_ID = "1a0bcd9c-7f55-4174-bbe6-0fde1afff9f3"

/** This class has only text screens, so it has no levels. */
private val REVIEWING_CLASS = SourcesGame(
    smartphoneFile = "4f7a1c96-3be2-4d08-9a75-c61e8d20b4f3",
    endId = REVIEWING_CONCLUSION_ID,
    sectionId = REVIEWING_SECTION_ID,
    title = { reviewingScreenStringsForLanguage(it).title },
    levels = { emptyList() }
)

/** Introduction: this class reviews the basis of the previous classes. */
@Composable
fun ReviewingIntroScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    SourcesGameTextScreen(
        REVIEWING_CLASS,
        REVIEWING_INTRO_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigateNext = onNavigateNext
    )
}

/** Authors are free to choose what they put in their works. */
@Composable
fun ReviewingAuthorsScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    SourcesGameTextScreen(
        REVIEWING_CLASS,
        REVIEWING_AUTHORS_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Historians and archaeologists find out if a text is a description or a poem. */
@Composable
fun ReviewingDetectivesScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    SourcesGameTextScreen(
        REVIEWING_CLASS,
        REVIEWING_DETECTIVES_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Invented and hidden people make the investigation harder. */
@Composable
fun ReviewingPeopleScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    SourcesGameTextScreen(
        REVIEWING_CLASS,
        REVIEWING_PEOPLE_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Question: are historians also doing science? */
@Composable
fun ReviewingQuestionScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    SourcesGameTextScreen(
        REVIEWING_CLASS,
        REVIEWING_QUESTION_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Yes: how History follows the steps of the scientific method. */
@Composable
fun ReviewingScienceScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    SourcesGameTextScreen(
        REVIEWING_CLASS,
        REVIEWING_SCIENCE_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Mental exercise: invites the user to create a story that nobody can prove. */
@Composable
fun ReviewingStoryScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    SourcesGameTextScreen(
        REVIEWING_CLASS,
        REVIEWING_STORY_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Conclusion: what was learned in this class. */
@Composable
fun ReviewingConclusionScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateToLiteratureAndFacts: () -> Unit = {}
) {
    SourcesGameTextScreen(
        REVIEWING_CLASS,
        REVIEWING_CONCLUSION_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateToLiteratureAndFacts = onNavigateToLiteratureAndFacts
    )
}
