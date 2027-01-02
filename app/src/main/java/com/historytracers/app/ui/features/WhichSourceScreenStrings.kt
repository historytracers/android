// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class WhichSourceScreenStrings(
    val title: String,
)

val EnWhichSourceScreenStrings = WhichSourceScreenStrings(
    title = "Which Source Do I Use?",
)

val PtWhichSourceScreenStrings = WhichSourceScreenStrings(
    title = "Qual fonte eu uso?",
)

val EsWhichSourceScreenStrings = WhichSourceScreenStrings(
    title = "¿Qué fuente uso?",
)

val LocalWhichSourceScreenStrings = staticCompositionLocalOf { EnWhichSourceScreenStrings }

fun whichSourceScreenStringsForLanguage(language: String): WhichSourceScreenStrings = when (language) {
    "pt-BR" -> PtWhichSourceScreenStrings
    "es-ES" -> EsWhichSourceScreenStrings
    else -> EnWhichSourceScreenStrings
}
