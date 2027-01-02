// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

/** One answer of a question; [why] explains why it is right or wrong. */
data class SourceOption(val text: String, val why: String)

/** One question of a level; [answer] is the index of the right option. */
data class SourceStep(val question: String, val answer: Int, val options: List<SourceOption>)

/**
 * One level of the game. Its title and what the sources say come from the smartphone JSON
 * content [contentId]; [kind] is used to draw a balanced set of levels.
 */
data class SourceLevel(val contentId: String, val kind: String, val steps: List<SourceStep>)

/** Texts shared by the games that compare sources (e.g. Middle-East Archaeology). */
data class SourcesGameStrings(
    /** Level (%d) of total (%d). */
    val levelProgress: String,
    /** Question (%d) of total (%d). */
    val questionProgress: String,
    /** Right answers on the first try (%d) of total (%d). */
    val firstTryScore: String,
    val playAgain: String,
    /** Feedback of the yes/no questions of the introduction. */
)

val EnSourcesGameStrings = SourcesGameStrings(
    levelProgress = "Level %d of %d",
    questionProgress = "Question %d of %d",
    firstTryScore = "You answered %d of %d questions correctly on the first try.",
    playAgain = "Play again",
)

val PtSourcesGameStrings = SourcesGameStrings(
    levelProgress = "Nível %d de %d",
    questionProgress = "Pergunta %d de %d",
    firstTryScore = "Você respondeu corretamente %d de %d perguntas na primeira tentativa.",
    playAgain = "Jogar de novo",
)

val EsSourcesGameStrings = SourcesGameStrings(
    levelProgress = "Nivel %d de %d",
    questionProgress = "Pregunta %d de %d",
    firstTryScore = "Respondiste correctamente %d de %d preguntas en el primer intento.",
    playAgain = "Jugar de nuevo",
)

val LocalSourcesGameStrings = staticCompositionLocalOf { EnSourcesGameStrings }

fun sourcesGameStringsForLanguage(language: String): SourcesGameStrings = when (language) {
    "pt-BR" -> PtSourcesGameStrings
    "es-ES" -> EsSourcesGameStrings
    else -> EnSourcesGameStrings
}
