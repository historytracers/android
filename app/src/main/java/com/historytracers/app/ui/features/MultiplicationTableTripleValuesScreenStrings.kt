// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MultiplicationTableTripleValuesScreenStrings(
    val title: String,
    val fullTitle: String,
)

val EnMultiplicationTableTripleValuesScreenStrings = MultiplicationTableTripleValuesScreenStrings(
    title = "Triple Values",
    fullTitle = "Multiplication Table (Triple Values)",
)

val PtMultiplicationTableTripleValuesScreenStrings = MultiplicationTableTripleValuesScreenStrings(
    title = "Valores Triplicados",
    fullTitle = "Tabuada (Valores Triplicados)",
)

val EsMultiplicationTableTripleValuesScreenStrings = MultiplicationTableTripleValuesScreenStrings(
    title = "Valores Triplicados",
    fullTitle = "Tabla de Multiplicar (Valores Triplicados)",
)

val LocalMultiplicationTableTripleValuesScreenStrings = staticCompositionLocalOf { EnMultiplicationTableTripleValuesScreenStrings }

fun multiplicationTableTripleValuesScreenStringsForLanguage(language: String): MultiplicationTableTripleValuesScreenStrings = when (language) {
    "pt-BR" -> PtMultiplicationTableTripleValuesScreenStrings
    "es-ES" -> EsMultiplicationTableTripleValuesScreenStrings
    else -> EnMultiplicationTableTripleValuesScreenStrings
}
