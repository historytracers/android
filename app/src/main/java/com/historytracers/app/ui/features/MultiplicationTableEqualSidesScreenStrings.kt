// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MultiplicationTableEqualSidesScreenStrings(
    val title: String,
    val fullTitle: String,
)

val EnMultiplicationTableEqualSidesScreenStrings = MultiplicationTableEqualSidesScreenStrings(
    title = "Equal Sides",
    fullTitle = "Multiplication Table (Equal Sides)",
)

val PtMultiplicationTableEqualSidesScreenStrings = MultiplicationTableEqualSidesScreenStrings(
    title = "Lados Iguais",
    fullTitle = "Tabuada (Lados Iguais)",
)

val EsMultiplicationTableEqualSidesScreenStrings = MultiplicationTableEqualSidesScreenStrings(
    title = "Lados Iguales",
    fullTitle = "Tabla de Multiplicar (Lados Iguales)",
)

val LocalMultiplicationTableEqualSidesScreenStrings = staticCompositionLocalOf { EnMultiplicationTableEqualSidesScreenStrings }

fun multiplicationTableEqualSidesScreenStringsForLanguage(language: String): MultiplicationTableEqualSidesScreenStrings = when (language) {
    "pt-BR" -> PtMultiplicationTableEqualSidesScreenStrings
    "es-ES" -> EsMultiplicationTableEqualSidesScreenStrings
    else -> EnMultiplicationTableEqualSidesScreenStrings
}
