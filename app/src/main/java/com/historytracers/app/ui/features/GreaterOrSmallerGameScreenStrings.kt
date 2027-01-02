// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class GreaterOrSmallerGameScreenStrings(
    val title: String,
    val instruction: String,
    val inOrder: String,
    val notInOrder: String,
    val labelA: String,
    val labelB: String,
    val correctBigger: String,
    val correctMuchBigger: String,
    val wrongSmaller: String,
    val wrongMuchSmaller: String,
    val finalCongratulations: String,
    val playAgain: String,
)

val EnGreaterOrSmallerGameScreenStrings = GreaterOrSmallerGameScreenStrings(
    title = "Greater or Smaller (The Game)",
    instruction = "Are the numbers in order? In other words, is the right number bigger than the left one?",
    inOrder = "In order",
    notInOrder = "Not in order",
    labelA = "A",
    labelB = "B",
    correctBigger = "\uD83C\uDF89 Correct! %1\$s is greater than %2\$s: %2\$s\u00A0<\u00A0%1\$s",
    correctMuchBigger = "\uD83C\uDF89 Correct! %1\$s is much greater than %2\$s: %2\$s\u00A0\u226A\u00A0%1\$s",
    wrongSmaller = "Not quite. %1\$s is smaller than %2\$s: %1\$s\u00A0<\u00A0%2\$s",
    wrongMuchSmaller = "Not quite. %1\$s is much smaller than %2\$s: %1\$s\u00A0\u226A\u00A0%2\$s",
    finalCongratulations = "\uD83C\uDF89 You completed all the levels! \uD83C\uDF89",
    playAgain = "Play Again",
)

val PtGreaterOrSmallerGameScreenStrings = GreaterOrSmallerGameScreenStrings(
    title = "Maior ou Menor (O Jogo)",
    instruction = "Os números estão em ordem? Ou seja, o número da direita é maior que o da esquerda?",
    inOrder = "Em ordem",
    notInOrder = "Fora de ordem",
    labelA = "A",
    labelB = "B",
    correctBigger = "\uD83C\uDF89 Correto! %1\$s é maior que %2\$s: %2\$s\u00A0<\u00A0%1\$s",
    correctMuchBigger = "\uD83C\uDF89 Correto! %1\$s é muito maior que %2\$s: %2\$s\u00A0\u226A\u00A0%1\$s",
    wrongSmaller = "Quase! %1\$s é menor que %2\$s: %1\$s\u00A0<\u00A0%2\$s",
    wrongMuchSmaller = "Quase! %1\$s é muito menor que %2\$s: %1\$s\u00A0\u226A\u00A0%2\$s",
    finalCongratulations = "\uD83C\uDF89 Você completou todos os níveis! \uD83C\uDF89",
    playAgain = "Jogar Novamente",
)

val EsGreaterOrSmallerGameScreenStrings = GreaterOrSmallerGameScreenStrings(
    title = "Mayor o Menor (El Juego)",
    instruction = "¿Están los números en orden? Es decir, ¿el número de la derecha es mayor que el de la izquierda?",
    inOrder = "En orden",
    notInOrder = "Fuera de orden",
    labelA = "A",
    labelB = "B",
    correctBigger = "\uD83C\uDF89 ¡Correcto! %1\$s es mayor que %2\$s: %2\$s\u00A0<\u00A0%1\$s",
    correctMuchBigger = "\uD83C\uDF89 ¡Correcto! %1\$s es mucho mayor que %2\$s: %2\$s\u00A0\u226A\u00A0%1\$s",
    wrongSmaller = "¡Casi! %1\$s es menor que %2\$s: %1\$s\u00A0<\u00A0%2\$s",
    wrongMuchSmaller = "¡Casi! %1\$s es mucho menor que %2\$s: %1\$s\u00A0\u226A\u00A0%2\$s",
    finalCongratulations = "\uD83C\uDF89 ¡Completaste todos los niveles! \uD83C\uDF89",
    playAgain = "Jugar de Nuevo",
)

val LocalGreaterOrSmallerGameScreenStrings = staticCompositionLocalOf { EnGreaterOrSmallerGameScreenStrings }

fun greaterOrSmallerGameScreenStringsForLanguage(language: String): GreaterOrSmallerGameScreenStrings = when (language) {
    "pt-BR" -> PtGreaterOrSmallerGameScreenStrings
    "es-ES" -> EsGreaterOrSmallerGameScreenStrings
    else -> EnGreaterOrSmallerGameScreenStrings
}
