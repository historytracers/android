// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MultiplicationTableMyBodyScreenStrings(
    val title: String,
    val fullTitle: String,
    val figureCaption: String,
)

val EnMultiplicationTableMyBodyScreenStrings = MultiplicationTableMyBodyScreenStrings(
    title = "My Body, as a Multiplication Table",
    fullTitle = "Multiplication Table (My Body)",
    figureCaption = "Figure 1: our hands and our feet, each one with five fingers or five toes.",
)

val PtMultiplicationTableMyBodyScreenStrings = MultiplicationTableMyBodyScreenStrings(
    title = "Meu Corpo, como uma Tabuada",
    fullTitle = "Tabuada (Meu Corpo)",
    figureCaption = "Figura 1: as nossas m\u00e3os e os nossos p\u00e9s, cada um com cinco dedos.",
)

val EsMultiplicationTableMyBodyScreenStrings = MultiplicationTableMyBodyScreenStrings(
    title = "Mi Cuerpo, como una Tabla de Multiplicar",
    fullTitle = "Tabla de Multiplicar (Mi Cuerpo)",
    figureCaption = "Figura 1: nuestras manos y nuestros pies, cada uno con cinco dedos.",
)

val LocalMultiplicationTableMyBodyScreenStrings =
    staticCompositionLocalOf { EnMultiplicationTableMyBodyScreenStrings }

fun multiplicationTableMyBodyScreenStringsForLanguage(
    language: String
): MultiplicationTableMyBodyScreenStrings = when (language) {
    "pt-BR" -> PtMultiplicationTableMyBodyScreenStrings
    "es-ES" -> EsMultiplicationTableMyBodyScreenStrings
    else -> EnMultiplicationTableMyBodyScreenStrings
}
