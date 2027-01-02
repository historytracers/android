// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class WhichMethodScreenStrings(
    val title: String,
)

val EnWhichMethodScreenStrings = WhichMethodScreenStrings(
    title = "Which Method?",
)

val PtWhichMethodScreenStrings = WhichMethodScreenStrings(
    title = "Qual método?",
)

val EsWhichMethodScreenStrings = WhichMethodScreenStrings(
    title = "¿Qué método?",
)

val LocalWhichMethodScreenStrings = staticCompositionLocalOf { EnWhichMethodScreenStrings }

fun whichMethodScreenStringsForLanguage(language: String): WhichMethodScreenStrings = when (language) {
    "pt-BR" -> PtWhichMethodScreenStrings
    "es-ES" -> EsWhichMethodScreenStrings
    else -> EnWhichMethodScreenStrings
}
