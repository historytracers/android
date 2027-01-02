// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class DrawingTheTableOfZeroScreenStrings(
    val title: String,
)

val EnDrawingTheTableOfZeroScreenStrings = DrawingTheTableOfZeroScreenStrings(
    title = "Connecting the Multiplication",
)

val PtDrawingTheTableOfZeroScreenStrings = DrawingTheTableOfZeroScreenStrings(
    title = "Conectando a Multiplica\u00e7\u00e3o",
)

val EsDrawingTheTableOfZeroScreenStrings = DrawingTheTableOfZeroScreenStrings(
    title = "Conectando la Multiplicaci\u00f3n",
)

val LocalDrawingTheTableOfZeroScreenStrings = staticCompositionLocalOf { EnDrawingTheTableOfZeroScreenStrings }

fun drawingTheTableOfZeroScreenStringsForLanguage(language: String): DrawingTheTableOfZeroScreenStrings = when (language) {
    "pt-BR" -> PtDrawingTheTableOfZeroScreenStrings
    "es-ES" -> EsDrawingTheTableOfZeroScreenStrings
    else -> EnDrawingTheTableOfZeroScreenStrings
}
