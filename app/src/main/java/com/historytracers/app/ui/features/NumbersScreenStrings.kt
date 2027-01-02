// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class NumbersScreenStrings(
    val title: String,
)

val EnNumbersScreenStrings = NumbersScreenStrings(
    title = "Numbers",
)

val PtNumbersScreenStrings = NumbersScreenStrings(
    title = "N\u00fameros",
)

val EsNumbersScreenStrings = NumbersScreenStrings(
    title = "N\u00fameros",
)

val LocalNumbersScreenStrings = staticCompositionLocalOf { EnNumbersScreenStrings }

fun numbersScreenStringsForLanguage(language: String): NumbersScreenStrings = when (language) {
    "pt-BR" -> PtNumbersScreenStrings
    "es-ES" -> EsNumbersScreenStrings
    else -> EnNumbersScreenStrings
}
