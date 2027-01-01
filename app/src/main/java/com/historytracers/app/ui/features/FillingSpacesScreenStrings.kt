// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class FillingSpacesScreenStrings(
    val title: String,
    val continuity: String,
    val copyingNature: String,
    val newFrontiers: String,
)

val EnFillingSpacesScreenStrings = FillingSpacesScreenStrings(
    title = "Filling Spaces",
    continuity = "Continuity",
    copyingNature = "Copying Nature",
    newFrontiers = "New Frontiers",
)

val PtFillingSpacesScreenStrings = FillingSpacesScreenStrings(
    title = "Preenchendo espaços",
    continuity = "Continuidade",
    copyingNature = "Copiando a natureza",
    newFrontiers = "Novas fronteiras",
)

val EsFillingSpacesScreenStrings = FillingSpacesScreenStrings(
    title = "Llenando espacios",
    continuity = "Continuidad",
    copyingNature = "Copiando la naturaleza",
    newFrontiers = "Nuevas fronteras",
)

val LocalFillingSpacesScreenStrings = staticCompositionLocalOf { EnFillingSpacesScreenStrings }

fun fillingSpacesScreenStringsForLanguage(language: String): FillingSpacesScreenStrings = when (language) {
    "pt-BR" -> PtFillingSpacesScreenStrings
    "es-ES" -> EsFillingSpacesScreenStrings
    else -> EnFillingSpacesScreenStrings
}
