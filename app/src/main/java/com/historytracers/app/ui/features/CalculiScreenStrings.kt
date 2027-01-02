// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class CalculiScreenStrings(
    val title: String,
    val instruction: String,
    val beadValues: String,
    val represent: String,
    val finalCongrats: String,
    val playAgain: String,
)

val EnCalculiScreenStrings = CalculiScreenStrings(
    title = "Calculi",
    instruction = "Make the number shown on the Calculi abacus.",
    beadValues = "Each marker below the bar is worth 1. Each marker above the bar is worth 5. Move the markers toward the bar.",
    represent = "Represent: %d",
    finalCongrats = "\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89 Congratulations! \uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\nYou completed all the levels!",
    playAgain = "Play Again",
)

val PtCalculiScreenStrings = CalculiScreenStrings(
    title = "Calculi",
    instruction = "Forme no \u00e1baco Calculi o n\u00famero mostrado.",
    beadValues = "Cada marcador abaixo da barra vale 1. Cada marcador acima da barra vale 5. Mova os marcadores na dire\u00e7\u00e3o da barra.",
    represent = "Represente: %d",
    finalCongrats = "\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89 Parab\u00e9ns! \uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\nVoc\u00ea completou todos os n\u00edveis!",
    playAgain = "Jogar Novamente",
)

val EsCalculiScreenStrings = CalculiScreenStrings(
    title = "Calculi",
    instruction = "Forma en el \u00e1baco Calculi el n\u00famero que aparece.",
    beadValues = "Cada marcador debajo de la barra vale 1. Cada marcador encima de la barra vale 5. Mueve los marcadores hacia la barra.",
    represent = "Representa: %d",
    finalCongrats = "\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89 \u00a1Felicitaciones! \uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\n\u00a1Completaste todos los niveles!",
    playAgain = "Jugar de Nuevo",
)

val LocalCalculiScreenStrings = staticCompositionLocalOf { EnCalculiScreenStrings }

fun calculiScreenStringsForLanguage(language: String): CalculiScreenStrings = when (language) {
    "pt-BR" -> PtCalculiScreenStrings
    "es-ES" -> EsCalculiScreenStrings
    else -> EnCalculiScreenStrings
}
