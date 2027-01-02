// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class NewFrontiersScreenStrings(
    val title: String,
    /** Between the whole part and the decimal part of a number. */
    val decimalSeparator: String,
)

val EnNewFrontiersScreenStrings = NewFrontiersScreenStrings(
    title = "New Frontiers",
    decimalSeparator = ".",
)

val PtNewFrontiersScreenStrings = NewFrontiersScreenStrings(
    title = "Novas fronteiras",
    decimalSeparator = ",",
)

val EsNewFrontiersScreenStrings = NewFrontiersScreenStrings(
    title = "Nuevas fronteras",
    decimalSeparator = ",",
)

val LocalNewFrontiersScreenStrings = staticCompositionLocalOf { EnNewFrontiersScreenStrings }

fun newFrontiersScreenStringsForLanguage(language: String): NewFrontiersScreenStrings = when (language) {
    "pt-BR" -> PtNewFrontiersScreenStrings
    "es-ES" -> EsNewFrontiersScreenStrings
    else -> EnNewFrontiersScreenStrings
}
