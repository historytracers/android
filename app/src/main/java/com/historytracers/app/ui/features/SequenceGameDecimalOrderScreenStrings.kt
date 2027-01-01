// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class SequenceGameDecimalOrderScreenStrings(
    val title: String,
    val decimalSeparator: String,
    val groupSeparator: String,
    val numberHeader: String,
    val familyHeader: String,
    val level: String,
    val numberHint: String,
    val familyHint: String,
    val levelMessage: String,
    val finalMessage: String,
    val newGame: String,
    val playAgain: String,
    /** From 10^18 down to 10^-12, in the order used by the game. */
    val families: List<String>,
)

val EnSequenceGameDecimalOrderScreenStrings = SequenceGameDecimalOrderScreenStrings(
    title = "Sequence Games (Decimal Order)",
    decimalSeparator = ".",
    groupSeparator = ",",
    numberHeader = "Number",
    familyHeader = "Family",
    level = "Level %d of %d",
    numberHint = "%1\$s is in the %2\$s family, with values between %3\$s and %4\$s.",
    familyHint = "Numbers in the %1\$s family are between %2\$s and %3\$s.",
    levelMessage = "PERFECT! You matched all the numbers with the names of their families!",
    finalMessage = "Congratulations! You completed all three levels! 🎉",
    newGame = "New Game",
    playAgain = "Play again",
    families = listOf(
        "Quintillion", "Quadrillion", "Trillion", "Billion",
        "Million", "Thousand", "Units",
        "Tenths", "Hundredths", "Thousandths",
        "Millionths", "Billionths", "Trillionths",
    ),
)

val PtSequenceGameDecimalOrderScreenStrings = SequenceGameDecimalOrderScreenStrings(
    title = "Jogos de sequência (Ordem decimal)",
    decimalSeparator = ",",
    groupSeparator = ".",
    numberHeader = "Número",
    familyHeader = "Família",
    level = "Nível %d de %d",
    numberHint = "%1\$s pertence à família %2\$s, com valores entre %3\$s e %4\$s.",
    familyHint = "Os números da família %1\$s estão entre %2\$s e %3\$s.",
    levelMessage = "PERFEITO! Você associou todos os números aos nomes das suas famílias!",
    finalMessage = "Parabéns! Você completou os três níveis! 🎉",
    newGame = "Novo Jogo",
    playAgain = "Jogar de novo",
    families = listOf(
        "Quintilhão", "Quatrilhão", "Trilhão", "Bilhão",
        "Milhão", "Mil", "Unidades",
        "Décimos", "Centésimos", "Milésimos",
        "Milionésimos", "Bilionésimos", "Trilionésimos",
    ),
)

val EsSequenceGameDecimalOrderScreenStrings = SequenceGameDecimalOrderScreenStrings(
    title = "Juegos de secuencia (Orden decimal)",
    decimalSeparator = ",",
    groupSeparator = ".",
    numberHeader = "Número",
    familyHeader = "Familia",
    level = "Nivel %d de %d",
    numberHint = "%1\$s pertenece a la familia %2\$s, con valores entre %3\$s y %4\$s.",
    familyHint = "Los números de la familia %1\$s están entre %2\$s y %3\$s.",
    levelMessage = "¡PERFECTO! ¡Has emparejado todos los números con los nombres de sus familias!",
    finalMessage = "¡Felicitaciones! ¡Completaste los tres niveles! 🎉",
    newGame = "Nuevo juego",
    playAgain = "Jugar de nuevo",
    families = listOf(
        "Quintillón", "Cuatrillón", "Trillón", "Billón",
        "Millón", "Mil", "Unidades",
        "Décimos", "Centésimos", "Milésimos",
        "Millonésimos", "Billonésimos", "Trillonésimos",
    ),
)

val LocalSequenceGameDecimalOrderScreenStrings = staticCompositionLocalOf { EnSequenceGameDecimalOrderScreenStrings }

fun sequenceGameDecimalOrderScreenStringsForLanguage(language: String): SequenceGameDecimalOrderScreenStrings = when (language) {
    "pt-BR" -> PtSequenceGameDecimalOrderScreenStrings
    "es-ES" -> EsSequenceGameDecimalOrderScreenStrings
    else -> EnSequenceGameDecimalOrderScreenStrings
}
