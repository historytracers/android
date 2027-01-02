// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class BiggerOrSmallerScreenStrings(
    val title: String,
)

val EnBiggerOrSmallerScreenStrings = BiggerOrSmallerScreenStrings(
    title = "Bigger or Smaller",
)

val PtBiggerOrSmallerScreenStrings = BiggerOrSmallerScreenStrings(
    title = "Maior ou Menor",
)

val EsBiggerOrSmallerScreenStrings = BiggerOrSmallerScreenStrings(
    title = "Mayor o Menor",
)

val LocalBiggerOrSmallerScreenStrings = staticCompositionLocalOf { EnBiggerOrSmallerScreenStrings }

fun biggerOrSmallerScreenStringsForLanguage(language: String): BiggerOrSmallerScreenStrings = when (language) {
    "pt-BR" -> PtBiggerOrSmallerScreenStrings
    "es-ES" -> EsBiggerOrSmallerScreenStrings
    else -> EnBiggerOrSmallerScreenStrings
}
