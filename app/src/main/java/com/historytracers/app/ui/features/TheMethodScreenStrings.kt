// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class TheMethodScreenStrings(
    val title: String,
)

val EnTheMethodScreenStrings = TheMethodScreenStrings(
    title = "The Method",
)

val PtTheMethodScreenStrings = TheMethodScreenStrings(
    title = "O método",
)

val EsTheMethodScreenStrings = TheMethodScreenStrings(
    title = "El método",
)

val LocalTheMethodScreenStrings = staticCompositionLocalOf { EnTheMethodScreenStrings }

fun theMethodScreenStringsForLanguage(language: String): TheMethodScreenStrings = when (language) {
    "pt-BR" -> PtTheMethodScreenStrings
    "es-ES" -> EsTheMethodScreenStrings
    else -> EnTheMethodScreenStrings
}
