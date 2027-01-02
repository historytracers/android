// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MissingNumbersScreenStrings(
    val title: String,
    val etruscanRoman: String,
    val hinduArabic: String,
    val mesoamerican: String,
)

val EnMissingNumbersScreenStrings = MissingNumbersScreenStrings(
    title = "The Missing Numbers",
    etruscanRoman = "Etruscan-Roman",
    hinduArabic = "Indo-Arabic",
    mesoamerican = "Mesoamerican",
)

val PtMissingNumbersScreenStrings = MissingNumbersScreenStrings(
    title = "Os N\u00fameros Que Faltam",
    etruscanRoman = "Etrusco-Romano",
    hinduArabic = "Indo-ar\u00e1bico",
    mesoamerican = "Mesoamericano",
)

val EsMissingNumbersScreenStrings = MissingNumbersScreenStrings(
    title = "Los N\u00fameros Que Faltan",
    etruscanRoman = "Etrusco-Romano",
    hinduArabic = "Indoar\u00e1bigo",
    mesoamerican = "Mesoamericano",
)

val LocalMissingNumbersScreenStrings = staticCompositionLocalOf { EnMissingNumbersScreenStrings }

fun missingNumbersScreenStringsForLanguage(language: String): MissingNumbersScreenStrings = when (language) {
    "pt-BR" -> PtMissingNumbersScreenStrings
    "es-ES" -> EsMissingNumbersScreenStrings
    else -> EnMissingNumbersScreenStrings
}
