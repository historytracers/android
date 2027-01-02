// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class EtruscanRomanTensScreenStrings(
    val title: String,
    val etruscanRoman: String,
    val hinduArabic: String,
)

val EnEtruscanRomanTensScreenStrings = EtruscanRomanTensScreenStrings(
    title = "Etruscan-Roman Tens",
    etruscanRoman = "Etruscan-Roman",
    hinduArabic = "Indo-Arabic",
)

val PtEtruscanRomanTensScreenStrings = EtruscanRomanTensScreenStrings(
    title = "Dezenas Etrusco-Romanas",
    etruscanRoman = "Etrusco-Romano",
    hinduArabic = "Indo-ar\u00e1bico",
)

val EsEtruscanRomanTensScreenStrings = EtruscanRomanTensScreenStrings(
    title = "Decenas Etrusco-Romanas",
    etruscanRoman = "Etrusco-Romano",
    hinduArabic = "Indoar\u00e1bigo",
)

val LocalEtruscanRomanTensScreenStrings = staticCompositionLocalOf { EnEtruscanRomanTensScreenStrings }

fun etruscanRomanTensScreenStringsForLanguage(language: String): EtruscanRomanTensScreenStrings = when (language) {
    "pt-BR" -> PtEtruscanRomanTensScreenStrings
    "es-ES" -> EsEtruscanRomanTensScreenStrings
    else -> EnEtruscanRomanTensScreenStrings
}
