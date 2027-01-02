// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class IPreferThisScreenStrings(
    val title: String,
    val etruscanRoman: String,
    val hinduArabic: String,
    val mesoamerican: String,
    val horizontalLabel: String,
    val verticalLabel: String,
)

val EnIPreferThisScreenStrings = IPreferThisScreenStrings(
    title = "I Prefer This",
    etruscanRoman = "Etruscan-Roman",
    hinduArabic = "Indo-Arabic",
    mesoamerican = "Mesoamerican",
    horizontalLabel = "Horizontal",
    verticalLabel = "Vertical",
)

val PtIPreferThisScreenStrings = IPreferThisScreenStrings(
    title = "Eu Prefiro Este",
    etruscanRoman = "Etrusco-Romano",
    hinduArabic = "Indo-ar\u00e1bico",
    mesoamerican = "Mesoamericano",
    horizontalLabel = "Horizontal",
    verticalLabel = "Vertical",
)

val EsIPreferThisScreenStrings = IPreferThisScreenStrings(
    title = "Yo Prefiero Este",
    etruscanRoman = "Etrusco-Romano",
    hinduArabic = "Indoar\u00e1bigo",
    mesoamerican = "Mesoamericano",
    horizontalLabel = "Horizontal",
    verticalLabel = "Vertical",
)

val LocalIPreferThisScreenStrings = staticCompositionLocalOf { EnIPreferThisScreenStrings }

fun iPreferThisScreenStringsForLanguage(language: String): IPreferThisScreenStrings = when (language) {
    "pt-BR" -> PtIPreferThisScreenStrings
    "es-ES" -> EsIPreferThisScreenStrings
    else -> EnIPreferThisScreenStrings
}
