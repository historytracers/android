// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MultiplicationTableZeroScreenStrings(
    val title: String,
    val fullTitle: String,
)

val EnMultiplicationTableZeroScreenStrings = MultiplicationTableZeroScreenStrings(
    title = "The Same Result",
    fullTitle = "Multiplication Table (The Same Result)",
)

val PtMultiplicationTableZeroScreenStrings = MultiplicationTableZeroScreenStrings(
    title = "O Mesmo Resultado",
    fullTitle = "Tabuada (O Mesmo Resultado)",
)

val EsMultiplicationTableZeroScreenStrings = MultiplicationTableZeroScreenStrings(
    title = "El Mismo Resultado",
    fullTitle = "Tabla de Multiplicar (El Mismo Resultado)",
)

val LocalMultiplicationTableZeroScreenStrings = staticCompositionLocalOf { EnMultiplicationTableZeroScreenStrings }

fun multiplicationTableZeroScreenStringsForLanguage(language: String): MultiplicationTableZeroScreenStrings = when (language) {
    "pt-BR" -> PtMultiplicationTableZeroScreenStrings
    "es-ES" -> EsMultiplicationTableZeroScreenStrings
    else -> EnMultiplicationTableZeroScreenStrings
}
