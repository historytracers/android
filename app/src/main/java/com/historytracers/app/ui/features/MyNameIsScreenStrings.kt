// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MyNameIsScreenStrings(
    val title: String,
    val wrongAnswerMessage: String,
    val scoreDoubledMessage: String,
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
    wrongAnswerMessage = "This is not the expected answer. But you have learned something new in your life, so we are going to reward you with 1 point in your score.",
    scoreDoubledMessage = "Great! Because you answered correctly, your score for this screen will be doubled. Keep paying attention and learning!",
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
    wrongAnswerMessage = "Esta n\u00e3o \u00e9 a resposta esperada. Mas voc\u00ea aprendeu algo novo na sua vida, ent\u00e3o vamos recompens\u00e1-lo com 1 ponto na sua pontua\u00e7\u00e3o.",
    scoreDoubledMessage = "\u00d3timo! Como voc\u00ea respondeu corretamente, sua pontua\u00e7\u00e3o nesta tela ser\u00e1 dobrada. Continue prestando aten\u00e7\u00e3o e aprendendo!",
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
    wrongAnswerMessage = "Esta no es la respuesta esperada. Pero has aprendido algo nuevo en tu vida, as\u00ed que vamos a recompensarte con 1 punto en tu puntuaci\u00f3n.",
    scoreDoubledMessage = "\u00a1Genial! Como respondiste correctamente, tu puntuaci\u00f3n en esta pantalla se duplicar\u00e1. \u00a1Sigue prestando atenci\u00f3n y aprendiendo!",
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
