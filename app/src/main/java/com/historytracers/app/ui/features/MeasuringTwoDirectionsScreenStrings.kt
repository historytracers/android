// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MeasuringTwoDirectionsScreenStrings(
    val title: String,
    val labelOne: String,
    val labelTwo: String,
    val width: String,
    val height: String,
    val rectsEqual: String,
    val rectsSameWidthDiffHeight: String,
    val rectsDiffWidthSameHeight: String,
    val rectsDiffWidthDiffHeight: String,
)

val EnMeasuringTwoDirectionsScreenStrings = MeasuringTwoDirectionsScreenStrings(
    title = "Measuring in Two Directions",
    labelOne = "Rectangle 1",
    labelTwo = "Rectangle 2",
    width = "Width",
    height = "Height",
    rectsEqual = "They are equal! Same width (%d) and same height (%d).",
    rectsSameWidthDiffHeight = "Almost! The width is the same (%d), but the heights are different (%d and %d).",
    rectsDiffWidthSameHeight = "Almost! The height is the same (%d), but the widths are different (%d and %d).",
    rectsDiffWidthDiffHeight = "Not equal yet: different widths (%d and %d) and different heights (%d and %d).",
)

val PtMeasuringTwoDirectionsScreenStrings = MeasuringTwoDirectionsScreenStrings(
    title = "Medindo em duas direções",
    labelOne = "Retângulo 1",
    labelTwo = "Retângulo 2",
    width = "Largura",
    height = "Altura",
    rectsEqual = "São iguais! Mesma largura (%d) e mesma altura (%d).",
    rectsSameWidthDiffHeight = "Quase! A largura é a mesma (%d), mas as alturas são diferentes (%d e %d).",
    rectsDiffWidthSameHeight = "Quase! A altura é a mesma (%d), mas as larguras são diferentes (%d e %d).",
    rectsDiffWidthDiffHeight = "Ainda não são iguais: larguras diferentes (%d e %d) e alturas diferentes (%d e %d).",
)

val EsMeasuringTwoDirectionsScreenStrings = MeasuringTwoDirectionsScreenStrings(
    title = "Midiendo en dos direcciones",
    labelOne = "Rectángulo 1",
    labelTwo = "Rectángulo 2",
    width = "Ancho",
    height = "Altura",
    rectsEqual = "¡Son iguales! Mismo ancho (%d) y misma altura (%d).",
    rectsSameWidthDiffHeight = "¡Casi! El ancho es el mismo (%d), pero las alturas son diferentes (%d y %d).",
    rectsDiffWidthSameHeight = "¡Casi! La altura es la misma (%d), pero los anchos son diferentes (%d y %d).",
    rectsDiffWidthDiffHeight = "Todavía no son iguales: anchos diferentes (%d y %d) y alturas diferentes (%d y %d).",
)

val LocalMeasuringTwoDirectionsScreenStrings = staticCompositionLocalOf { EnMeasuringTwoDirectionsScreenStrings }

fun measuringTwoDirectionsScreenStringsForLanguage(language: String): MeasuringTwoDirectionsScreenStrings = when (language) {
    "pt-BR" -> PtMeasuringTwoDirectionsScreenStrings
    "es-ES" -> EsMeasuringTwoDirectionsScreenStrings
    else -> EnMeasuringTwoDirectionsScreenStrings
}
