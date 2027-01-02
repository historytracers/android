// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class PracticingMethodScreenStrings(
    val title: String,
)

val EnPracticingMethodScreenStrings = PracticingMethodScreenStrings(
    title = "Practicing Method",
)

val PtPracticingMethodScreenStrings = PracticingMethodScreenStrings(
    title = "Praticando o método",
)

val EsPracticingMethodScreenStrings = PracticingMethodScreenStrings(
    title = "Practicando el método",
)

val LocalPracticingMethodScreenStrings = staticCompositionLocalOf { EnPracticingMethodScreenStrings }

fun practicingMethodScreenStringsForLanguage(language: String): PracticingMethodScreenStrings = when (language) {
    "pt-BR" -> PtPracticingMethodScreenStrings
    "es-ES" -> EsPracticingMethodScreenStrings
    else -> EnPracticingMethodScreenStrings
}
