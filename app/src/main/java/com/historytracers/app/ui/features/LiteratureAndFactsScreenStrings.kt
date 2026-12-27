// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class LiteratureAndFactsScreenStrings(
    val title: String,
    val whichSource: String,
)

val EnLiteratureAndFactsScreenStrings = LiteratureAndFactsScreenStrings(
    title = "Literature and Facts",
    whichSource = "Which Source Do I Use?",
)

val PtLiteratureAndFactsScreenStrings = LiteratureAndFactsScreenStrings(
    title = "Literatura e fatos",
    whichSource = "Qual fonte eu uso?",
)

val EsLiteratureAndFactsScreenStrings = LiteratureAndFactsScreenStrings(
    title = "Literatura y hechos",
    whichSource = "¿Qué fuente uso?",
)

val LocalLiteratureAndFactsScreenStrings = staticCompositionLocalOf { EnLiteratureAndFactsScreenStrings }

fun literatureAndFactsScreenStringsForLanguage(language: String): LiteratureAndFactsScreenStrings = when (language) {
    "pt-BR" -> PtLiteratureAndFactsScreenStrings
    "es-ES" -> EsLiteratureAndFactsScreenStrings
    else -> EnLiteratureAndFactsScreenStrings
}
