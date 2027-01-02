// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class NothingIsForeverScreenStrings(
    val title: String,
    val square: String,
    val circle: String,
    val transformerDescription: String,
)

val EnNothingIsForeverScreenStrings = NothingIsForeverScreenStrings(
    title = "Nothing Is Forever",
    square = "Square",
    circle = "Circle",
    transformerDescription = "A shape that changes from a square into a circle as the bar moves",
)

val PtNothingIsForeverScreenStrings = NothingIsForeverScreenStrings(
    title = "Nada é para sempre",
    square = "Quadrado",
    circle = "Círculo",
    transformerDescription = "Uma forma que muda de quadrado para círculo conforme a barra se move",
)

val EsNothingIsForeverScreenStrings = NothingIsForeverScreenStrings(
    title = "Nada es para siempre",
    square = "Cuadrado",
    circle = "Círculo",
    transformerDescription = "Una forma que cambia de cuadrado a círculo a medida que se mueve la barra",
)

val LocalNothingIsForeverScreenStrings = staticCompositionLocalOf { EnNothingIsForeverScreenStrings }

fun nothingIsForeverScreenStringsForLanguage(language: String): NothingIsForeverScreenStrings = when (language) {
    "pt-BR" -> PtNothingIsForeverScreenStrings
    "es-ES" -> EsNothingIsForeverScreenStrings
    else -> EnNothingIsForeverScreenStrings
}
