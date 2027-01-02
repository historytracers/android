// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class DrawingTheTableOfOneScreenStrings(
    val title: String,
)

val EnDrawingTheTableOfOneScreenStrings = DrawingTheTableOfOneScreenStrings(
    title = "Drawing Multiplication",
)

val PtDrawingTheTableOfOneScreenStrings = DrawingTheTableOfOneScreenStrings(
    title = "Desenhando a Multiplica\u00e7\u00e3o",
)

val EsDrawingTheTableOfOneScreenStrings = DrawingTheTableOfOneScreenStrings(
    title = "Dibujando la Multiplicaci\u00f3n",
)

val LocalDrawingTheTableOfOneScreenStrings = staticCompositionLocalOf { EnDrawingTheTableOfOneScreenStrings }

fun drawingTheTableOfOneScreenStringsForLanguage(language: String): DrawingTheTableOfOneScreenStrings = when (language) {
    "pt-BR" -> PtDrawingTheTableOfOneScreenStrings
    "es-ES" -> EsDrawingTheTableOfOneScreenStrings
    else -> EnDrawingTheTableOfOneScreenStrings
}
