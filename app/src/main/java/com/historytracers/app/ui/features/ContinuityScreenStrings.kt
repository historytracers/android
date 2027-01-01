// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class ContinuityScreenStrings(
    val title: String,
    val fillingSpaces: String,
)

val EnContinuityScreenStrings = ContinuityScreenStrings(
    title = "The Language Is Continuous",
    fillingSpaces = "Filling Spaces",
)

val PtContinuityScreenStrings = ContinuityScreenStrings(
    title = "A linguagem é contínua",
    fillingSpaces = "Preenchendo espaços",
)

val EsContinuityScreenStrings = ContinuityScreenStrings(
    title = "El lenguaje es continuo",
    fillingSpaces = "Llenando espacios",
)

val LocalContinuityScreenStrings = staticCompositionLocalOf { EnContinuityScreenStrings }

fun continuityScreenStringsForLanguage(language: String): ContinuityScreenStrings = when (language) {
    "pt-BR" -> PtContinuityScreenStrings
    "es-ES" -> EsContinuityScreenStrings
    else -> EnContinuityScreenStrings
}
