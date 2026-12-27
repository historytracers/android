// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MesoamericanArchaeologyScreenStrings(
    val title: String,
)

val EnMesoamericanArchaeologyScreenStrings = MesoamericanArchaeologyScreenStrings(
    title = "Mesoamerican Archaeology",
)

val PtMesoamericanArchaeologyScreenStrings = MesoamericanArchaeologyScreenStrings(
    title = "Arqueologia mesoamericana",
)

val EsMesoamericanArchaeologyScreenStrings = MesoamericanArchaeologyScreenStrings(
    title = "Arqueología mesoamericana",
)

val LocalMesoamericanArchaeologyScreenStrings = staticCompositionLocalOf { EnMesoamericanArchaeologyScreenStrings }

fun mesoamericanArchaeologyScreenStringsForLanguage(language: String): MesoamericanArchaeologyScreenStrings = when (language) {
    "pt-BR" -> PtMesoamericanArchaeologyScreenStrings
    "es-ES" -> EsMesoamericanArchaeologyScreenStrings
    else -> EnMesoamericanArchaeologyScreenStrings
}
