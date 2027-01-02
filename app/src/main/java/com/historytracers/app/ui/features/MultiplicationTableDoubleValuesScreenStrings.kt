// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MultiplicationTableDoubleValuesScreenStrings(
    val title: String,
    val fullTitle: String,
)

val EnMultiplicationTableDoubleValuesScreenStrings = MultiplicationTableDoubleValuesScreenStrings(
    title = "Double Values",
    fullTitle = "Multiplication Table (Double Values)",
)

val PtMultiplicationTableDoubleValuesScreenStrings = MultiplicationTableDoubleValuesScreenStrings(
    title = "Valores Dobrados",
    fullTitle = "Tabuada (Valores Dobrados)",
)

val EsMultiplicationTableDoubleValuesScreenStrings = MultiplicationTableDoubleValuesScreenStrings(
    title = "Valores Duplicados",
    fullTitle = "Tabla de Multiplicar (Valores Duplicados)",
)

val LocalMultiplicationTableDoubleValuesScreenStrings = staticCompositionLocalOf { EnMultiplicationTableDoubleValuesScreenStrings }

fun multiplicationTableDoubleValuesScreenStringsForLanguage(language: String): MultiplicationTableDoubleValuesScreenStrings = when (language) {
    "pt-BR" -> PtMultiplicationTableDoubleValuesScreenStrings
    "es-ES" -> EsMultiplicationTableDoubleValuesScreenStrings
    else -> EnMultiplicationTableDoubleValuesScreenStrings
}
