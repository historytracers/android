// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MyNicknameIsScreenStrings(
    val title: String,
    val numberHeader: String,
    val nameHeader: String,
    val nicknameHeader: String,
    val wordHeader: String,
    val togetherHeader: String,
    val meaningHeader: String,
    val oneThousand: String,
    val fullJar: String,
    val halfJar: String,
    /** Rows: nickname, word and both together. */
    val joinedWords: List<List<String>>,
    /** Rows: number, name and nickname. */
    val largeNicknames: List<List<String>>,
    val smallNicknames: List<List<String>>,
    /** Rows: word that begins with kilo and what it means. */
    val kiloMeanings: List<List<String>>,
)

val EnMyNicknameIsScreenStrings = MyNicknameIsScreenStrings(
    title = "My Nickname Is",
    numberHeader = "Number",
    nameHeader = "Name",
    nicknameHeader = "Nickname",
    wordHeader = "Word",
    togetherHeader = "Together",
    meaningHeader = "Meaning",
    oneThousand = "one thousand",
    fullJar = "1,000 mL",
    halfJar = "500 mL",
    joinedWords = listOf(
        listOf("kilo", "gram", "kilogram"),
        listOf("kilo", "meter", "kilometer"),
        listOf("centi", "meter", "centimeter"),
        listOf("milli", "liter", "milliliter"),
    ),
    largeNicknames = listOf(
        listOf("1,000", "thousand", "kilo"),
        listOf("1,000,000", "million", "mega"),
    ),
    smallNicknames = listOf(
        listOf("0.1", "tenth", "deci"),
        listOf("0.01", "hundredth", "centi"),
        listOf("0.001", "thousandth", "milli"),
        listOf("0.000001", "millionth", "micro"),
    ),
    kiloMeanings = listOf(
        listOf("kilogram", "1,000 grams"),
        listOf("kilometer", "1,000 meters"),
        listOf("kilo", "1,000 ... ?"),
    ),
)

val PtMyNicknameIsScreenStrings = MyNicknameIsScreenStrings(
    title = "Meu apelido é",
    numberHeader = "Número",
    nameHeader = "Nome",
    nicknameHeader = "Apelido",
    wordHeader = "Palavra",
    togetherHeader = "Juntos",
    meaningHeader = "Significado",
    oneThousand = "mil",
    fullJar = "1.000 mL",
    halfJar = "500 mL",
    joinedWords = listOf(
        listOf("quilo", "grama", "quilograma"),
        listOf("quilo", "metro", "quilômetro"),
        listOf("centi", "metro", "centímetro"),
        listOf("mili", "litro", "mililitro"),
    ),
    largeNicknames = listOf(
        listOf("1.000", "mil", "quilo"),
        listOf("1.000.000", "milhão", "mega"),
    ),
    smallNicknames = listOf(
        listOf("0,1", "décimo", "deci"),
        listOf("0,01", "centésimo", "centi"),
        listOf("0,001", "milésimo", "mili"),
        listOf("0,000001", "milionésimo", "micro"),
    ),
    kiloMeanings = listOf(
        listOf("quilograma", "1.000 gramas"),
        listOf("quilômetro", "1.000 metros"),
        listOf("quilo", "1.000 ... ?"),
    ),
)

val EsMyNicknameIsScreenStrings = MyNicknameIsScreenStrings(
    title = "Mi apodo es",
    numberHeader = "Número",
    nameHeader = "Nombre",
    nicknameHeader = "Apodo",
    wordHeader = "Palabra",
    togetherHeader = "Juntos",
    meaningHeader = "Significado",
    oneThousand = "mil",
    fullJar = "1.000 mL",
    halfJar = "500 mL",
    joinedWords = listOf(
        listOf("kilo", "gramo", "kilogramo"),
        listOf("kilo", "metro", "kilómetro"),
        listOf("centi", "metro", "centímetro"),
        listOf("mili", "litro", "mililitro"),
    ),
    largeNicknames = listOf(
        listOf("1.000", "mil", "kilo"),
        listOf("1.000.000", "millón", "mega"),
    ),
    smallNicknames = listOf(
        listOf("0,1", "décimo", "deci"),
        listOf("0,01", "centésimo", "centi"),
        listOf("0,001", "milésimo", "mili"),
        listOf("0,000001", "millonésimo", "micro"),
    ),
    kiloMeanings = listOf(
        listOf("kilogramo", "1.000 gramos"),
        listOf("kilómetro", "1.000 metros"),
        listOf("kilo", "1.000 ... ?"),
    ),
)

val LocalMyNicknameIsScreenStrings = staticCompositionLocalOf { EnMyNicknameIsScreenStrings }

fun myNicknameIsScreenStringsForLanguage(language: String): MyNicknameIsScreenStrings = when (language) {
    "pt-BR" -> PtMyNicknameIsScreenStrings
    "es-ES" -> EsMyNicknameIsScreenStrings
    else -> EnMyNicknameIsScreenStrings
}
