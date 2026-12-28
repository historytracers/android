// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class AreYouMyFatherScreenStrings(
    val title: String,
)

val EnAreYouMyFatherScreenStrings = AreYouMyFatherScreenStrings(
    title = "Are You My Father?",
)

val PtAreYouMyFatherScreenStrings = AreYouMyFatherScreenStrings(
    title = "Você é meu pai?",
)

val EsAreYouMyFatherScreenStrings = AreYouMyFatherScreenStrings(
    title = "¿Eres mi padre?",
)

val LocalAreYouMyFatherScreenStrings = staticCompositionLocalOf { EnAreYouMyFatherScreenStrings }

fun areYouMyFatherScreenStringsForLanguage(language: String): AreYouMyFatherScreenStrings = when (language) {
    "pt-BR" -> PtAreYouMyFatherScreenStrings
    "es-ES" -> EsAreYouMyFatherScreenStrings
    else -> EnAreYouMyFatherScreenStrings
}
