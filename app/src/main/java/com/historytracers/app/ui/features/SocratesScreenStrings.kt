// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class SocratesScreenStrings(
    val title: String,
)

val EnSocratesScreenStrings = SocratesScreenStrings(
    title = "I Only Know That I Know Nothing",
)

val PtSocratesScreenStrings = SocratesScreenStrings(
    title = "S\u00f3 sei que nada sei",
)

val EsSocratesScreenStrings = SocratesScreenStrings(
    title = "Solo s\u00e9 que nada s\u00e9",
)

val LocalSocratesScreenStrings = staticCompositionLocalOf { EnSocratesScreenStrings }

fun socratesScreenStringsForLanguage(language: String): SocratesScreenStrings = when (language) {
    "pt-BR" -> PtSocratesScreenStrings
    "es-ES" -> EsSocratesScreenStrings
    else -> EnSocratesScreenStrings
}
