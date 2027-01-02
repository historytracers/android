// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MultiplicationTableFirstSquareNumberScreenStrings(
    val title: String,
    val fullTitle: String,
)

val EnMultiplicationTableFirstSquareNumberScreenStrings = MultiplicationTableFirstSquareNumberScreenStrings(
    title = "The First Square Number",
    fullTitle = "Multiplication Table (The First Square Number)",
)

val PtMultiplicationTableFirstSquareNumberScreenStrings = MultiplicationTableFirstSquareNumberScreenStrings(
    title = "O Primeiro N\u00famero Quadrado",
    fullTitle = "Tabuada (O Primeiro N\u00famero Quadrado)",
)

val EsMultiplicationTableFirstSquareNumberScreenStrings = MultiplicationTableFirstSquareNumberScreenStrings(
    title = "El Primer N\u00famero Cuadrado",
    fullTitle = "Tabla de Multiplicar (El Primer N\u00famero Cuadrado)",
)

val LocalMultiplicationTableFirstSquareNumberScreenStrings =
    staticCompositionLocalOf { EnMultiplicationTableFirstSquareNumberScreenStrings }

fun multiplicationTableFirstSquareNumberScreenStringsForLanguage(
    language: String
): MultiplicationTableFirstSquareNumberScreenStrings = when (language) {
    "pt-BR" -> PtMultiplicationTableFirstSquareNumberScreenStrings
    "es-ES" -> EsMultiplicationTableFirstSquareNumberScreenStrings
    else -> EnMultiplicationTableFirstSquareNumberScreenStrings
}
