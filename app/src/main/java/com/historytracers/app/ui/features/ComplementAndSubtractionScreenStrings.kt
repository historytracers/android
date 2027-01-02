// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class ComplementAndSubtractionScreenStrings(
    val title: String,
)

val EnComplementAndSubtractionScreenStrings = ComplementAndSubtractionScreenStrings(
    title = "Complement and Subtraction",
)

val PtComplementAndSubtractionScreenStrings = ComplementAndSubtractionScreenStrings(
    title = "Complemento e Subtra\u00e7\u00e3o",
)

val EsComplementAndSubtractionScreenStrings = ComplementAndSubtractionScreenStrings(
    title = "Complemento y Resta",
)

val LocalComplementAndSubtractionScreenStrings = staticCompositionLocalOf { EnComplementAndSubtractionScreenStrings }

fun complementAndSubtractionScreenStringsForLanguage(language: String): ComplementAndSubtractionScreenStrings = when (language) {
    "pt-BR" -> PtComplementAndSubtractionScreenStrings
    "es-ES" -> EsComplementAndSubtractionScreenStrings
    else -> EnComplementAndSubtractionScreenStrings
}
