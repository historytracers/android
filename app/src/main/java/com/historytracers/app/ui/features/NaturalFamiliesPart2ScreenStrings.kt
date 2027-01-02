// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class NaturalFamiliesPart2ScreenStrings(
    val title: String,
)

val EnNaturalFamiliesPart2ScreenStrings = NaturalFamiliesPart2ScreenStrings(
    title = "Number Families (Part 2)",
)

val PtNaturalFamiliesPart2ScreenStrings = NaturalFamiliesPart2ScreenStrings(
    title = "Fam\u00edlias Num\u00e9ricas (Parte 2)",
)

val EsNaturalFamiliesPart2ScreenStrings = NaturalFamiliesPart2ScreenStrings(
    title = "Familias Num\u00e9ricas (Parte 2)",
)

val LocalNaturalFamiliesPart2ScreenStrings = staticCompositionLocalOf { EnNaturalFamiliesPart2ScreenStrings }

fun naturalFamiliesPart2ScreenStringsForLanguage(language: String): NaturalFamiliesPart2ScreenStrings = when (language) {
    "pt-BR" -> PtNaturalFamiliesPart2ScreenStrings
    "es-ES" -> EsNaturalFamiliesPart2ScreenStrings
    else -> EnNaturalFamiliesPart2ScreenStrings
}
