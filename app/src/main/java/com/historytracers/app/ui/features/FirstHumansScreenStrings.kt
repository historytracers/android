// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class FirstHumansScreenStrings(
    val title: String,
)

val EnFirstHumansScreenStrings = FirstHumansScreenStrings(
    title = "Are We the First Humans?",
)

val PtFirstHumansScreenStrings = FirstHumansScreenStrings(
    title = "Somos os primeiros humanos?",
)

val EsFirstHumansScreenStrings = FirstHumansScreenStrings(
    title = "¿Somos los primeros humanos?",
)

val LocalFirstHumansScreenStrings = staticCompositionLocalOf { EnFirstHumansScreenStrings }

fun firstHumansScreenStringsForLanguage(language: String): FirstHumansScreenStrings = when (language) {
    "pt-BR" -> PtFirstHumansScreenStrings
    "es-ES" -> EsFirstHumansScreenStrings
    else -> EnFirstHumansScreenStrings
}
