// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class FillingSpacesScreenStrings(
    val title: String,
    val continuity: String,
    val copyingNature: String,
    val newFrontiers: String,
    val greaterOrSmallerReal: String,
    /** Written inside the circle, with the decimal separator of the language. */
    val greaterOrSmallerRealSymbol: String,
    val myNameIs: String,
    val myNicknameIs: String,
    val sequenceGameDecimalOrder: String,
    /** Written inside the circle of the sequence game. */
    val sequenceGameDecimalOrderSymbol: String,
)

val EnFillingSpacesScreenStrings = FillingSpacesScreenStrings(
    title = "Filling Spaces",
    continuity = "Continuity",
    copyingNature = "Copying Nature",
    newFrontiers = "New Frontiers",
    greaterOrSmallerReal = "Greater or Smaller? (Real Numbers)",
    greaterOrSmallerRealSymbol = "1 < 3.1415",
    myNameIs = "My Name Is",
    myNicknameIs = "My Nickname Is",
    sequenceGameDecimalOrder = "Sequence Games (Decimal Order)",
    sequenceGameDecimalOrderSymbol = "10 tens",
)

val PtFillingSpacesScreenStrings = FillingSpacesScreenStrings(
    title = "Preenchendo espaços",
    continuity = "Continuidade",
    copyingNature = "Copiando a natureza",
    newFrontiers = "Novas fronteiras",
    greaterOrSmallerReal = "Maior ou Menor? (Números reais)",
    greaterOrSmallerRealSymbol = "1 < 3,1415",
    myNameIs = "Meu nome é",
    myNicknameIs = "Meu apelido é",
    sequenceGameDecimalOrder = "Jogos de sequência (Ordem decimal)",
    sequenceGameDecimalOrderSymbol = "10 dezenas",
)

val EsFillingSpacesScreenStrings = FillingSpacesScreenStrings(
    title = "Llenando espacios",
    continuity = "Continuidad",
    copyingNature = "Copiando la naturaleza",
    newFrontiers = "Nuevas fronteras",
    greaterOrSmallerReal = "¿Mayor o Menor? (Números reales)",
    greaterOrSmallerRealSymbol = "1 < 3,1415",
    myNameIs = "Mi nombre es",
    myNicknameIs = "Mi apodo es",
    sequenceGameDecimalOrder = "Juegos de secuencia (Orden decimal)",
    sequenceGameDecimalOrderSymbol = "10 decenas",
)

val LocalFillingSpacesScreenStrings = staticCompositionLocalOf { EnFillingSpacesScreenStrings }

fun fillingSpacesScreenStringsForLanguage(language: String): FillingSpacesScreenStrings = when (language) {
    "pt-BR" -> PtFillingSpacesScreenStrings
    "es-ES" -> EsFillingSpacesScreenStrings
    else -> EnFillingSpacesScreenStrings
}
