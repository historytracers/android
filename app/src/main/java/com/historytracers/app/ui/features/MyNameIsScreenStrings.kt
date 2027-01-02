// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MyNameIsScreenStrings(
    val title: String,
    /** Between the whole part and the decimal part of a number. */
    val decimalSeparator: String,
    val numberHeader: String,
    val nameHeader: String,
    val countingHeader: String,
    val newHeader: String,
    val one: String,
    val oneMillion: String,
    /** 10, 100, 1000 and 1000000, and the name of each one. */
    val countingNumbers: List<String>,
    val countingNames: List<String>,
    /** 0.1, 0.01, 0.001 and 0.000001, and the name of each one. */
    val newNumbers: List<String>,
    val newNames: List<String>,
)

val EnMyNameIsScreenStrings = MyNameIsScreenStrings(
    title = "My Name Is",
    decimalSeparator = ".",
    numberHeader = "Number",
    nameHeader = "Name",
    countingHeader = "Numbers We Count With",
    newHeader = "New Numbers",
    one = "one",
    oneMillion = "one million",
    countingNumbers = listOf("10", "100", "1,000", "1,000,000"),
    countingNames = listOf("ten", "hundred", "thousand", "million"),
    newNumbers = listOf("0.1", "0.01", "0.001", "0.000001"),
    newNames = listOf("tenth", "hundredth", "thousandth", "millionth"),
)

val PtMyNameIsScreenStrings = MyNameIsScreenStrings(
    title = "Meu nome é",
    decimalSeparator = ",",
    numberHeader = "Número",
    nameHeader = "Nome",
    countingHeader = "Números para contar",
    newHeader = "Números novos",
    one = "um",
    oneMillion = "um milhão",
    countingNumbers = listOf("10", "100", "1.000", "1.000.000"),
    countingNames = listOf("dez", "cem", "mil", "milhão"),
    newNumbers = listOf("0,1", "0,01", "0,001", "0,000001"),
    newNames = listOf("décimo", "centésimo", "milésimo", "milionésimo"),
)

val EsMyNameIsScreenStrings = MyNameIsScreenStrings(
    title = "Mi nombre es",
    decimalSeparator = ",",
    numberHeader = "Número",
    nameHeader = "Nombre",
    countingHeader = "Números para contar",
    newHeader = "Números nuevos",
    one = "uno",
    oneMillion = "un millón",
    countingNumbers = listOf("10", "100", "1.000", "1.000.000"),
    countingNames = listOf("diez", "cien", "mil", "millón"),
    newNumbers = listOf("0,1", "0,01", "0,001", "0,000001"),
    newNames = listOf("décimo", "centésimo", "milésimo", "millonésimo"),
)

val LocalMyNameIsScreenStrings = staticCompositionLocalOf { EnMyNameIsScreenStrings }

fun myNameIsScreenStringsForLanguage(language: String): MyNameIsScreenStrings = when (language) {
    "pt-BR" -> PtMyNameIsScreenStrings
    "es-ES" -> EsMyNameIsScreenStrings
    else -> EnMyNameIsScreenStrings
}
