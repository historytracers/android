// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class FirstVoiceScreenStrings(
    val title: String,
)

val EnFirstVoiceScreenStrings = FirstVoiceScreenStrings(
    title = "The First Ones (Voice)",
)

val PtFirstVoiceScreenStrings = FirstVoiceScreenStrings(
    title = "Os primeiros (Voz)",
)

val EsFirstVoiceScreenStrings = FirstVoiceScreenStrings(
    title = "Los primeros (Voz)",
)

val LocalFirstVoiceScreenStrings = staticCompositionLocalOf { EnFirstVoiceScreenStrings }

fun firstVoiceScreenStringsForLanguage(language: String): FirstVoiceScreenStrings = when (language) {
    "pt-BR" -> PtFirstVoiceScreenStrings
    "es-ES" -> EsFirstVoiceScreenStrings
    else -> EnFirstVoiceScreenStrings
}
