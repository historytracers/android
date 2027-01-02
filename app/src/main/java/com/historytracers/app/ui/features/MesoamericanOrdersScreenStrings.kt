// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MesoamericanOrdersScreenStrings(
    val title: String,
    val hinduArabicLabel: String,
    val mesoamericanLabel: String,
    val orderLabel: String,
    val factorLabel: String,
    val units: String,
    val tens: String,
    val hundreds: String,
    val thousands: String,
    val tenThousands: String,
)

val EnMesoamericanOrdersScreenStrings = MesoamericanOrdersScreenStrings(
    title = "Mesoamerican Orders",
    hinduArabicLabel = "Indo-Arabic",
    mesoamericanLabel = "Mesoamerican",
    orderLabel = "Order",
    factorLabel = "Factor",
    units = "Units",
    tens = "Tens",
    hundreds = "Hundreds",
    thousands = "Thousands",
    tenThousands = "Ten-Thousands",
)

val PtMesoamericanOrdersScreenStrings = MesoamericanOrdersScreenStrings(
    title = "Ordens Mesoamericanas",
    hinduArabicLabel = "Indo-ar\u00e1bico",
    mesoamericanLabel = "Mesoamericano",
    orderLabel = "Ordem",
    factorLabel = "Fator",
    units = "Unidades",
    tens = "Dezenas",
    hundreds = "Centenas",
    thousands = "Milhares",
    tenThousands = "Dezenas de Milhar",
)

val EsMesoamericanOrdersScreenStrings = MesoamericanOrdersScreenStrings(
    title = "\u00d3rdenes Mesoamericanos",
    hinduArabicLabel = "Indoar\u00e1bigo",
    mesoamericanLabel = "Mesoamericano",
    orderLabel = "Orden",
    factorLabel = "Factor",
    units = "Unidades",
    tens = "Decenas",
    hundreds = "Centenas",
    thousands = "Miles",
    tenThousands = "Decenas de Mil",
)

val LocalMesoamericanOrdersScreenStrings = staticCompositionLocalOf { EnMesoamericanOrdersScreenStrings }

fun mesoamericanOrdersScreenStringsForLanguage(language: String): MesoamericanOrdersScreenStrings = when (language) {
    "pt-BR" -> PtMesoamericanOrdersScreenStrings
    "es-ES" -> EsMesoamericanOrdersScreenStrings
    else -> EnMesoamericanOrdersScreenStrings
}
