// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class FillingSpacesScreenStrings(
    val title: String,
    val continuity: String,
)

val EnFillingSpacesScreenStrings = FillingSpacesScreenStrings(
    title = "Filling Spaces",
    continuity = "Continuity",
)

val PtFillingSpacesScreenStrings = FillingSpacesScreenStrings(
    title = "Preenchendo espaços",
    continuity = "Continuidade",
)

val EsFillingSpacesScreenStrings = FillingSpacesScreenStrings(
    title = "Llenando espacios",
    continuity = "Continuidad",
)

val LocalFillingSpacesScreenStrings = staticCompositionLocalOf { EnFillingSpacesScreenStrings }

fun fillingSpacesScreenStringsForLanguage(language: String): FillingSpacesScreenStrings = when (language) {
    "pt-BR" -> PtFillingSpacesScreenStrings
    "es-ES" -> EsFillingSpacesScreenStrings
    else -> EnFillingSpacesScreenStrings
}
