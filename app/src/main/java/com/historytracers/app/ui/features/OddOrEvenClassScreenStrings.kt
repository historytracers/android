// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class OddOrEvenClassScreenStrings(
    val title: String,
)

val EnOddOrEvenClassScreenStrings = OddOrEvenClassScreenStrings(
    title = "Odd or Even?",
)

val PtOddOrEvenClassScreenStrings = OddOrEvenClassScreenStrings(
    title = "Par ou Ímpar?",
)

val EsOddOrEvenClassScreenStrings = OddOrEvenClassScreenStrings(
    title = "¿Par o Impar?",
)

val LocalOddOrEvenClassScreenStrings = staticCompositionLocalOf { EnOddOrEvenClassScreenStrings }

fun oddOrEvenClassScreenStringsForLanguage(language: String): OddOrEvenClassScreenStrings = when (language) {
    "pt-BR" -> PtOddOrEvenClassScreenStrings
    "es-ES" -> EsOddOrEvenClassScreenStrings
    else -> EnOddOrEvenClassScreenStrings
}
