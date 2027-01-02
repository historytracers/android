// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class HandsOnYupanaScreenStrings(
    val handsOnYupanaDescription: String,
    val handsOnYupanaOfflineMessage: String,
    val mapswire: String,
    val drawToCount: String,
    val tawantsuyuFigureCaption: String,
)

val EnHandsOnYupanaScreenStrings = HandsOnYupanaScreenStrings(
    handsOnYupanaDescription = "The map shows Tawantinsuyu, the land of the Incas. They used the Yupana to count in a way that reminds us of our hands.\n\nTap \"Draw to Count\" to learn how.",
    handsOnYupanaOfflineMessage = "The Tawantinsuyu map covers the modern-day regions of Ecuador, Peru, Bolivia, Argentina, and Chile.",
    mapswire = "Mapswire",
    drawToCount = "Draw to Count",
    tawantsuyuFigureCaption = "Figure 1: The Tawantinsuyu region. \u00a9 Mapswire",
)

val PtHandsOnYupanaScreenStrings = HandsOnYupanaScreenStrings(
    handsOnYupanaDescription = "O mapa mostra Tawantinsuyu, a terra dos incas. Eles usavam a Yupana para contar de um jeito que lembra as nossas m\u00e3os.\n\nToque em \"Desenhar para Contar\" para aprender como.",
    handsOnYupanaOfflineMessage = "O mapa de Tawantinsuyu cobre as regi\u00f5es atuais do Equador, Peru, Bol\u00edvia, Argentina e Chile.",
    mapswire = "Mapswire",
    drawToCount = "Desenhar para Contar",
    tawantsuyuFigureCaption = "Figura 1: Regi\u00e3o de Tawantinsuyu. \u00a9 Mapswire",
)

val EsHandsOnYupanaScreenStrings = HandsOnYupanaScreenStrings(
    handsOnYupanaDescription = "El mapa muestra Tawantinsuyu, la tierra de los incas. Ellos usaban la Yupana para contar de una forma que recuerda a nuestras manos.\n\nToca \"Dibujar para Contar\" para aprender c\u00f3mo.",
    handsOnYupanaOfflineMessage = "El mapa de Tawantinsuyu cubre las regiones actuales de Ecuador, Per\u00fa, Bolivia, Argentina y Chile.",
    mapswire = "Mapswire",
    drawToCount = "Dibujar para Contar",
    tawantsuyuFigureCaption = "Figura 1: Regi\u00f3n de Tawantinsuyu. \u00a9 Mapswire",
)

val LocalHandsOnYupanaScreenStrings = staticCompositionLocalOf { EnHandsOnYupanaScreenStrings }

fun handsOnYupanaScreenStringsForLanguage(language: String): HandsOnYupanaScreenStrings = when (language) {
    "pt-BR" -> PtHandsOnYupanaScreenStrings
    "es-ES" -> EsHandsOnYupanaScreenStrings
    else -> EnHandsOnYupanaScreenStrings
}
