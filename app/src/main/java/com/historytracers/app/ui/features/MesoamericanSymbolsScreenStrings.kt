// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MesoamericanSymbolsScreenStrings(
    val title: String,
    val mayaLabel: String,
    val hinduArabicLabel: String,
)

val EnMesoamericanSymbolsScreenStrings = MesoamericanSymbolsScreenStrings(
    title = "The Mesoamerican Symbols",
    mayaLabel = "Maya",
    hinduArabicLabel = "Indo-Arabic",
)

val PtMesoamericanSymbolsScreenStrings = MesoamericanSymbolsScreenStrings(
    title = "Os S\u00edmbolos Mesoamericanos",
    mayaLabel = "Maia",
    hinduArabicLabel = "Indo-ar\u00e1bico",
)

val EsMesoamericanSymbolsScreenStrings = MesoamericanSymbolsScreenStrings(
    title = "Los S\u00edmbolos Mesoamericanos",
    mayaLabel = "Maya",
    hinduArabicLabel = "Indoar\u00e1bigo",
)

val LocalMesoamericanSymbolsScreenStrings = staticCompositionLocalOf { EnMesoamericanSymbolsScreenStrings }

fun mesoamericanSymbolsScreenStringsForLanguage(language: String): MesoamericanSymbolsScreenStrings = when (language) {
    "pt-BR" -> PtMesoamericanSymbolsScreenStrings
    "es-ES" -> EsMesoamericanSymbolsScreenStrings
    else -> EnMesoamericanSymbolsScreenStrings
}
