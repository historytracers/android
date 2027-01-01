// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

/** In the feedback messages, %1$s is the larger number and %2$s the smaller one. */
data class GreaterOrSmallerRealScreenStrings(
    val title: String,
    val level: String,
    val inOrder: String,
    val notInOrder: String,
    val correct: String,
    val correctMuch: String,
    val wrong: String,
    val wrongMuch: String,
    val finalCongratulations: String,
    val playAgain: String,
)

val EnGreaterOrSmallerRealScreenStrings = GreaterOrSmallerRealScreenStrings(
    title = "Greater or Smaller? (Real Numbers)",
    level = "Level %d of %d",
    inOrder = "In order",
    notInOrder = "Not in order",
    correct = "🎉 Congratulations! Number %1\$s is bigger than %2\$s (%2\$s < %1\$s).",
    correctMuch = "🎉 Congratulations! Number %1\$s is much bigger than %2\$s (%1\$s ≫ %2\$s).",
    wrong = "Let us remember: The number %2\$s is smaller than number %1\$s. (%2\$s < %1\$s).",
    wrongMuch = "Let us remember: The number %2\$s is much smaller than number %1\$s. (%2\$s ≪ %1\$s).",
    finalCongratulations = "🎉🎉🎉 Congratulations! You completed all the levels! 🎉🎉🎉",
    playAgain = "Play again",
)

val PtGreaterOrSmallerRealScreenStrings = GreaterOrSmallerRealScreenStrings(
    title = "Maior ou Menor? (Números reais)",
    level = "Nível %d de %d",
    inOrder = "Em ordem",
    notInOrder = "Fora de ordem",
    correct = "🎉 Parabéns! O número %1\$s é maior que %2\$s (%2\$s < %1\$s).",
    correctMuch = "🎉 Parabéns! O número %1\$s é muito maior que %2\$s (%1\$s ≫ %2\$s).",
    wrong = "Vamos relembrar: O número %2\$s é menor que o número %1\$s. (%2\$s < %1\$s).",
    wrongMuch = "Vamos relembrar: O número %2\$s é muito menor que o número %1\$s. (%2\$s ≪ %1\$s).",
    finalCongratulations = "🎉🎉🎉 Parabéns! Você completou todos os níveis! 🎉🎉🎉",
    playAgain = "Jogar novamente",
)

val EsGreaterOrSmallerRealScreenStrings = GreaterOrSmallerRealScreenStrings(
    title = "¿Mayor o Menor? (Números reales)",
    level = "Nivel %d de %d",
    inOrder = "En orden",
    notInOrder = "Fuera de orden",
    correct = "🎉 ¡Felicitaciones! El número %1\$s es mayor que %2\$s (%2\$s < %1\$s).",
    correctMuch = "🎉 ¡Felicitaciones! El número %1\$s es mucho mayor que %2\$s (%1\$s ≫ %2\$s).",
    wrong = "Vamos a recordar: El número %2\$s es menor que el número %1\$s. (%2\$s < %1\$s).",
    wrongMuch = "Vamos a recordar: El número %2\$s es mucho menor que el número %1\$s. (%2\$s ≪ %1\$s).",
    finalCongratulations = "🎉🎉🎉 ¡Felicitaciones! ¡Completaste todos los niveles! 🎉🎉🎉",
    playAgain = "Jugar de nuevo",
)

val LocalGreaterOrSmallerRealScreenStrings = staticCompositionLocalOf { EnGreaterOrSmallerRealScreenStrings }

fun greaterOrSmallerRealScreenStringsForLanguage(language: String): GreaterOrSmallerRealScreenStrings = when (language) {
    "pt-BR" -> PtGreaterOrSmallerRealScreenStrings
    "es-ES" -> EsGreaterOrSmallerRealScreenStrings
    else -> EnGreaterOrSmallerRealScreenStrings
}
