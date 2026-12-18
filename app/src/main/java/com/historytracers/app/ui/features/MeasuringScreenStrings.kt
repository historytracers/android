// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MeasuringScreenStrings(
    val compareExpression: String,
    val biggerOrSmaller: String,
    val compareSymbols: String,
    val greaterOrSmallerGame: String,
    val measuringOneDirection: String,
    val measuringTwoDirections: String,
)

val EnMeasuringScreenStrings = MeasuringScreenStrings(
    compareExpression = "15 < 16",
    biggerOrSmaller = "Bigger or Smaller",
    compareSymbols = "> <",
    greaterOrSmallerGame = "Greater or Smaller (The Game)",
    measuringOneDirection = "Measuring in One Direction",
    measuringTwoDirections = "Measuring in Two Directions",
)

val PtMeasuringScreenStrings = MeasuringScreenStrings(
    compareExpression = "15 < 16",
    biggerOrSmaller = "Maior ou Menor",
    compareSymbols = "> <",
    greaterOrSmallerGame = "Maior ou Menor (O Jogo)",
    measuringOneDirection = "Medindo em uma direção",
    measuringTwoDirections = "Medindo em duas direções",
)

val EsMeasuringScreenStrings = MeasuringScreenStrings(
    compareExpression = "15 < 16",
    biggerOrSmaller = "Mayor o Menor",
    compareSymbols = "> <",
    greaterOrSmallerGame = "Mayor o Menor (El Juego)",
    measuringOneDirection = "Midiendo en una dirección",
    measuringTwoDirections = "Midiendo en dos direcciones",
)

val LocalMeasuringScreenStrings = staticCompositionLocalOf { EnMeasuringScreenStrings }

fun measuringScreenStringsForLanguage(language: String): MeasuringScreenStrings = when (language) {
    "pt-BR" -> PtMeasuringScreenStrings
    "es-ES" -> EsMeasuringScreenStrings
    else -> EnMeasuringScreenStrings
}
