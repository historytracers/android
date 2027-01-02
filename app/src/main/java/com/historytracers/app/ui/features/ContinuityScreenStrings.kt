// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class ContinuityScreenStrings(
    val title: String,
    val numberOfParts: String,
    val lengthOfEachPart: String,
    val fewerParts: String,
    val moreParts: String,
)

val EnContinuityScreenStrings = ContinuityScreenStrings(
    title = "Continuity",
    numberOfParts = "Number of parts: %d",
    lengthOfEachPart = "Each part: 10 ÷ %d = %d",
    fewerParts = "Fewer parts",
    moreParts = "More parts",
)

val PtContinuityScreenStrings = ContinuityScreenStrings(
    title = "Continuidade",
    numberOfParts = "Número de partes: %d",
    lengthOfEachPart = "Cada parte: 10 ÷ %d = %d",
    fewerParts = "Menos partes",
    moreParts = "Mais partes",
)

val EsContinuityScreenStrings = ContinuityScreenStrings(
    title = "Continuidad",
    numberOfParts = "Número de partes: %d",
    lengthOfEachPart = "Cada parte: 10 ÷ %d = %d",
    fewerParts = "Menos partes",
    moreParts = "Más partes",
)

val LocalContinuityScreenStrings = staticCompositionLocalOf { EnContinuityScreenStrings }

fun continuityScreenStringsForLanguage(language: String): ContinuityScreenStrings = when (language) {
    "pt-BR" -> PtContinuityScreenStrings
    "es-ES" -> EsContinuityScreenStrings
    else -> EnContinuityScreenStrings
}
