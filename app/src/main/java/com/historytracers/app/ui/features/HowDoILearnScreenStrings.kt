// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class HowDoILearnScreenStrings(
    val title: String,
)

val EnHowDoILearnScreenStrings = HowDoILearnScreenStrings(
    title = "How Do We Learn?",
)

val PtHowDoILearnScreenStrings = HowDoILearnScreenStrings(
    title = "Como aprendemos?",
)

val EsHowDoILearnScreenStrings = HowDoILearnScreenStrings(
    title = "\u00bfC\u00f3mo aprendemos?",
)

val LocalHowDoILearnScreenStrings = staticCompositionLocalOf { EnHowDoILearnScreenStrings }

fun howDoILearnScreenStringsForLanguage(language: String): HowDoILearnScreenStrings = when (language) {
    "pt-BR" -> PtHowDoILearnScreenStrings
    "es-ES" -> EsHowDoILearnScreenStrings
    else -> EnHowDoILearnScreenStrings
}
