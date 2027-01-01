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
)

val LocalFillingSpacesScreenStrings = staticCompositionLocalOf { EnFillingSpacesScreenStrings }

fun fillingSpacesScreenStringsForLanguage(language: String): FillingSpacesScreenStrings = when (language) {
    "pt-BR" -> PtFillingSpacesScreenStrings
    "es-ES" -> EsFillingSpacesScreenStrings
    else -> EnFillingSpacesScreenStrings
}
