// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class LanguageIsContinuousScreenStrings(
    val title: String,
    val fillingSpaces: String,
)

val EnLanguageIsContinuousScreenStrings = LanguageIsContinuousScreenStrings(
    title = "The Language Is Continuous",
    fillingSpaces = "Filling Spaces",
)

val PtLanguageIsContinuousScreenStrings = LanguageIsContinuousScreenStrings(
    title = "A linguagem é contínua",
    fillingSpaces = "Preenchendo espaços",
)

val EsLanguageIsContinuousScreenStrings = LanguageIsContinuousScreenStrings(
    title = "El lenguaje es continuo",
    fillingSpaces = "Llenando espacios",
)

val LocalLanguageIsContinuousScreenStrings = staticCompositionLocalOf { EnLanguageIsContinuousScreenStrings }

fun languageIsContinuousScreenStringsForLanguage(language: String): LanguageIsContinuousScreenStrings = when (language) {
    "pt-BR" -> PtLanguageIsContinuousScreenStrings
    "es-ES" -> EsLanguageIsContinuousScreenStrings
    else -> EnLanguageIsContinuousScreenStrings
}
