// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class TextOrNumberScreenStrings(
    val title: String,
    val tableNumeralSystem: String,
    val tableNumbers: String,
    val etruscanRoman: String,
    val hinduArabic: String,
    val etruscan: String,
    val memoryVisualizing: String,
    val memoryReinforce: String,
    val memoryStoring: String,
)

val EnTextOrNumberScreenStrings = TextOrNumberScreenStrings(
    title = "Text or Number",
    tableNumeralSystem = "Numeral system",
    tableNumbers = "Numbers",
    etruscanRoman = "Etruscan-Roman",
    hinduArabic = "Indo-Arabic",
    etruscan = "Etruscan",
    memoryVisualizing = "Visualizing",
    memoryReinforce = "Reinforce",
    memoryStoring = "Storing",
)

val PtTextOrNumberScreenStrings = TextOrNumberScreenStrings(
    title = "Texto ou N\u00famero",
    tableNumeralSystem = "Sistema num\u00e9rico",
    tableNumbers = "N\u00fameros",
    etruscanRoman = "Etrusco-Romano",
    hinduArabic = "Indo-ar\u00e1bico",
    etruscan = "Etrusco",
    memoryVisualizing = "Visualizar",
    memoryReinforce = "Refor\u00e7ar",
    memoryStoring = "Armazenar",
)

val EsTextOrNumberScreenStrings = TextOrNumberScreenStrings(
    title = "Texto o N\u00famero",
    tableNumeralSystem = "Sistema num\u00e9rico",
    tableNumbers = "N\u00fameros",
    etruscanRoman = "Etrusco-Romano",
    hinduArabic = "Indoar\u00e1bigo",
    etruscan = "Etrusco",
    memoryVisualizing = "Visualizar",
    memoryReinforce = "Reforzar",
    memoryStoring = "Almacenar",
)

val LocalTextOrNumberScreenStrings = staticCompositionLocalOf { EnTextOrNumberScreenStrings }

fun textOrNumberScreenStringsForLanguage(language: String): TextOrNumberScreenStrings = when (language) {
    "pt-BR" -> PtTextOrNumberScreenStrings
    "es-ES" -> EsTextOrNumberScreenStrings
    else -> EnTextOrNumberScreenStrings
}
