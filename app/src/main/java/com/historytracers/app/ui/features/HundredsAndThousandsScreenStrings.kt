// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class HundredsAndThousandsScreenStrings(
    val title: String,
    val etruscanRoman: String,
    val hinduArabic: String,
    val tens: String,
    val hundreds: String,
    val thousands: String,
)

val EnHundredsAndThousandsScreenStrings = HundredsAndThousandsScreenStrings(
    title = "Hundreds and Thousands",
    etruscanRoman = "Etruscan-Roman",
    hinduArabic = "Indo-Arabic",
    tens = "Tens",
    hundreds = "Hundreds",
    thousands = "Thousands",
)

val PtHundredsAndThousandsScreenStrings = HundredsAndThousandsScreenStrings(
    title = "Centenas e Milhares",
    etruscanRoman = "Etrusco-Romano",
    hinduArabic = "Indo-ar\u00e1bico",
    tens = "Dezenas",
    hundreds = "Centenas",
    thousands = "Milhares",
)

val EsHundredsAndThousandsScreenStrings = HundredsAndThousandsScreenStrings(
    title = "Centenas y Millares",
    etruscanRoman = "Etrusco-Romano",
    hinduArabic = "Indoar\u00e1bigo",
    tens = "Decenas",
    hundreds = "Centenas",
    thousands = "Millares",
)

val LocalHundredsAndThousandsScreenStrings = staticCompositionLocalOf { EnHundredsAndThousandsScreenStrings }

fun hundredsAndThousandsScreenStringsForLanguage(language: String): HundredsAndThousandsScreenStrings = when (language) {
    "pt-BR" -> PtHundredsAndThousandsScreenStrings
    "es-ES" -> EsHundredsAndThousandsScreenStrings
    else -> EnHundredsAndThousandsScreenStrings
}
