// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class AddingSameNumbersScreenStrings(
    val title: String,
)

val EnAddingSameNumbersScreenStrings = AddingSameNumbersScreenStrings(
    title = "Adding the Same Numbers",
)

val PtAddingSameNumbersScreenStrings = AddingSameNumbersScreenStrings(
    title = "Somando o mesmo n\u00famero",
)

val EsAddingSameNumbersScreenStrings = AddingSameNumbersScreenStrings(
    title = "Sumando los mismos n\u00fameros",
)

val LocalAddingSameNumbersScreenStrings = staticCompositionLocalOf { EnAddingSameNumbersScreenStrings }

fun addingSameNumbersScreenStringsForLanguage(language: String): AddingSameNumbersScreenStrings = when (language) {
    "pt-BR" -> PtAddingSameNumbersScreenStrings
    "es-ES" -> EsAddingSameNumbersScreenStrings
    else -> EnAddingSameNumbersScreenStrings
}
