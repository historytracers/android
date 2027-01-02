// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class TheSameResultScreenStrings(
    val title: String,
)

val EnTheSameResultScreenStrings = TheSameResultScreenStrings(
    title = "The Same Result",
)

val PtTheSameResultScreenStrings = TheSameResultScreenStrings(
    title = "O Mesmo Resultado",
)

val EsTheSameResultScreenStrings = TheSameResultScreenStrings(
    title = "El Mismo Resultado",
)

val LocalTheSameResultScreenStrings = staticCompositionLocalOf { EnTheSameResultScreenStrings }

fun theSameResultScreenStringsForLanguage(language: String): TheSameResultScreenStrings = when (language) {
    "pt-BR" -> PtTheSameResultScreenStrings
    "es-ES" -> EsTheSameResultScreenStrings
    else -> EnTheSameResultScreenStrings
}
