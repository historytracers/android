// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class TheZeroScreenStrings(
    val title: String,
)

val EnTheZeroScreenStrings = TheZeroScreenStrings(
    title = "The Zero",
)

val PtTheZeroScreenStrings = TheZeroScreenStrings(
    title = "O zero",
)

val EsTheZeroScreenStrings = TheZeroScreenStrings(
    title = "El cero",
)

val LocalTheZeroScreenStrings = staticCompositionLocalOf { EnTheZeroScreenStrings }

fun theZeroScreenStringsForLanguage(language: String): TheZeroScreenStrings = when (language) {
    "pt-BR" -> PtTheZeroScreenStrings
    "es-ES" -> EsTheZeroScreenStrings
    else -> EnTheZeroScreenStrings
}
