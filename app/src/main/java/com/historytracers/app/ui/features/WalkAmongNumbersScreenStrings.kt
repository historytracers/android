// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class WalkAmongNumbersScreenStrings(
    val title: String,
)

val EnWalkAmongNumbersScreenStrings = WalkAmongNumbersScreenStrings(
    title = "Walking Among Numbers",
)

val PtWalkAmongNumbersScreenStrings = WalkAmongNumbersScreenStrings(
    title = "Andar entre os n\u00fameros",
)

val EsWalkAmongNumbersScreenStrings = WalkAmongNumbersScreenStrings(
    title = "Caminar entre n\u00fameros",
)

val LocalWalkAmongNumbersScreenStrings = staticCompositionLocalOf { EnWalkAmongNumbersScreenStrings }

fun walkAmongNumbersScreenStringsForLanguage(language: String): WalkAmongNumbersScreenStrings = when (language) {
    "pt-BR" -> PtWalkAmongNumbersScreenStrings
    "es-ES" -> EsWalkAmongNumbersScreenStrings
    else -> EnWalkAmongNumbersScreenStrings
}
