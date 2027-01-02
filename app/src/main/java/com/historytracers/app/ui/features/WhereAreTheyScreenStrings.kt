// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class WhereAreTheyScreenStrings(
    val title: String,
)

val EnWhereAreTheyScreenStrings = WhereAreTheyScreenStrings(
    title = "Where Are the Numbers?",
)

val PtWhereAreTheyScreenStrings = WhereAreTheyScreenStrings(
    title = "Onde est\u00e3o os n\u00fameros?",
)

val EsWhereAreTheyScreenStrings = WhereAreTheyScreenStrings(
    title = "\u00bfD\u00f3nde est\u00e1n los n\u00fameros?",
)

val LocalWhereAreTheyScreenStrings = staticCompositionLocalOf { EnWhereAreTheyScreenStrings }

fun whereAreTheyScreenStringsForLanguage(language: String): WhereAreTheyScreenStrings = when (language) {
    "pt-BR" -> PtWhereAreTheyScreenStrings
    "es-ES" -> EsWhereAreTheyScreenStrings
    else -> EnWhereAreTheyScreenStrings
}
