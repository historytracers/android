// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class ExpandingScreenStrings(
    val title: String,
)

val EnExpandingScreenStrings = ExpandingScreenStrings(
    title = "Expanding...",
)

val PtExpandingScreenStrings = ExpandingScreenStrings(
    title = "Ampliando...",
)

val EsExpandingScreenStrings = ExpandingScreenStrings(
    title = "Ampliando...",
)

val LocalExpandingScreenStrings = staticCompositionLocalOf { EnExpandingScreenStrings }

fun expandingScreenStringsForLanguage(language: String): ExpandingScreenStrings = when (language) {
    "pt-BR" -> PtExpandingScreenStrings
    "es-ES" -> EsExpandingScreenStrings
    else -> EnExpandingScreenStrings
}
