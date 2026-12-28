// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MiddleEastArchaeologyScreenStrings(
    val title: String,
)

val EnMiddleEastArchaeologyScreenStrings = MiddleEastArchaeologyScreenStrings(
    title = "Middle-East Archaeology",
)

val PtMiddleEastArchaeologyScreenStrings = MiddleEastArchaeologyScreenStrings(
    title = "Arqueologia do Oriente Médio",
)

val EsMiddleEastArchaeologyScreenStrings = MiddleEastArchaeologyScreenStrings(
    title = "Arqueología de Oriente Medio",
)

val LocalMiddleEastArchaeologyScreenStrings = staticCompositionLocalOf { EnMiddleEastArchaeologyScreenStrings }

fun middleEastArchaeologyScreenStringsForLanguage(language: String): MiddleEastArchaeologyScreenStrings = when (language) {
    "pt-BR" -> PtMiddleEastArchaeologyScreenStrings
    "es-ES" -> EsMiddleEastArchaeologyScreenStrings
    else -> EnMiddleEastArchaeologyScreenStrings
}
