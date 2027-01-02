// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class TotallyEqualScreenStrings(
    val title: String,
)

val EnTotallyEqualScreenStrings = TotallyEqualScreenStrings(
    title = "Totally Equal",
)

val PtTotallyEqualScreenStrings = TotallyEqualScreenStrings(
    title = "Totalmente iguais",
)

val EsTotallyEqualScreenStrings = TotallyEqualScreenStrings(
    title = "Totalmente iguales",
)

val LocalTotallyEqualScreenStrings = staticCompositionLocalOf { EnTotallyEqualScreenStrings }

fun totallyEqualScreenStringsForLanguage(language: String): TotallyEqualScreenStrings = when (language) {
    "pt-BR" -> PtTotallyEqualScreenStrings
    "es-ES" -> EsTotallyEqualScreenStrings
    else -> EnTotallyEqualScreenStrings
}
