// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class DrawingAndCoutingScreenStrings(
    val title: String,
)

val EnDrawingAndCoutingScreenStrings = DrawingAndCoutingScreenStrings(
    title = "Drawing and Counting",
)

val PtDrawingAndCoutingScreenStrings = DrawingAndCoutingScreenStrings(
    title = "Desenho e Contagem",
)

val EsDrawingAndCoutingScreenStrings = DrawingAndCoutingScreenStrings(
    title = "Dibujo y Conteo",
)

val LocalDrawingAndCoutingScreenStrings = staticCompositionLocalOf { EnDrawingAndCoutingScreenStrings }

fun drawingAndCoutingScreenStringsForLanguage(language: String): DrawingAndCoutingScreenStrings = when (language) {
    "pt-BR" -> PtDrawingAndCoutingScreenStrings
    "es-ES" -> EsDrawingAndCoutingScreenStrings
    else -> EnDrawingAndCoutingScreenStrings
}
