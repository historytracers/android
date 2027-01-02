// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MultiplicationTableMultiplyingWithFlowersScreenStrings(
    val title: String,
    val fullTitle: String,
)

val EnMultiplicationTableMultiplyingWithFlowersScreenStrings =
    MultiplicationTableMultiplyingWithFlowersScreenStrings(
        title = "Multiplying with Flowers",
        fullTitle = "Multiplication Table (Multiplying with Flowers)",
    )

val PtMultiplicationTableMultiplyingWithFlowersScreenStrings =
    MultiplicationTableMultiplyingWithFlowersScreenStrings(
        title = "Multiplicando com Flores",
        fullTitle = "Tabuada (Multiplicando com Flores)",
    )

val EsMultiplicationTableMultiplyingWithFlowersScreenStrings =
    MultiplicationTableMultiplyingWithFlowersScreenStrings(
        title = "Multiplicando con Flores",
        fullTitle = "Tabla de Multiplicar (Multiplicando con Flores)",
    )

val LocalMultiplicationTableMultiplyingWithFlowersScreenStrings =
    staticCompositionLocalOf { EnMultiplicationTableMultiplyingWithFlowersScreenStrings }

fun multiplicationTableMultiplyingWithFlowersScreenStringsForLanguage(
    language: String
): MultiplicationTableMultiplyingWithFlowersScreenStrings = when (language) {
    "pt-BR" -> PtMultiplicationTableMultiplyingWithFlowersScreenStrings
    "es-ES" -> EsMultiplicationTableMultiplyingWithFlowersScreenStrings
    else -> EnMultiplicationTableMultiplyingWithFlowersScreenStrings
}
