// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class HistoricalEqualityPyramidsScreenStrings(
    val title: String,
)

val EnHistoricalEqualityPyramidsScreenStrings = HistoricalEqualityPyramidsScreenStrings(
    title = "Historical Equality (Pyramids)",
)

val PtHistoricalEqualityPyramidsScreenStrings = HistoricalEqualityPyramidsScreenStrings(
    title = "Igualdade Hist\u00f3rica (Pir\u00e2mides)",
)

val EsHistoricalEqualityPyramidsScreenStrings = HistoricalEqualityPyramidsScreenStrings(
    title = "Igualdad Hist\u00f3rica (Pir\u00e1mides)",
)

val LocalHistoricalEqualityPyramidsScreenStrings = staticCompositionLocalOf { EnHistoricalEqualityPyramidsScreenStrings }

fun historicalEqualityPyramidsScreenStringsForLanguage(language: String): HistoricalEqualityPyramidsScreenStrings = when (language) {
    "pt-BR" -> PtHistoricalEqualityPyramidsScreenStrings
    "es-ES" -> EsHistoricalEqualityPyramidsScreenStrings
    else -> EnHistoricalEqualityPyramidsScreenStrings
}
