// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class AroundTheWorldScreenStrings(
    val missingInstruction: String,
    val correctMessage: String,
    val targetLabel: String,
    val home: String,
)

val EnAroundTheWorldScreenStrings = AroundTheWorldScreenStrings(
    missingInstruction = "Which number is missing?",
    correctMessage = "\uD83C\uDF89 Correct! You earned 2 points. \uD83C\uDF89",
    targetLabel = "Show the number %d",
    home = "Main Menu",
)

val PtAroundTheWorldScreenStrings = AroundTheWorldScreenStrings(
    missingInstruction = "Qual n\u00famero est\u00e1 faltando?",
    correctMessage = "\uD83C\uDF89 Correto! Voc\u00ea ganhou 2 pontos. \uD83C\uDF89",
    targetLabel = "Mostre o n\u00famero %d",
    home = "Menu Principal",
)

val EsAroundTheWorldScreenStrings = AroundTheWorldScreenStrings(
    missingInstruction = "\u00bfQu\u00e9 n\u00famero falta?",
    correctMessage = "\uD83C\uDF89 \u00a1Correcto! Ganaste 2 puntos. \uD83C\uDF89",
    targetLabel = "Muestra el n\u00famero %d",
    home = "Men\u00fa Principal",
)

val LocalAroundTheWorldScreenStrings = staticCompositionLocalOf { EnAroundTheWorldScreenStrings }

fun aroundTheWorldScreenStringsForLanguage(language: String): AroundTheWorldScreenStrings = when (language) {
    "pt-BR" -> PtAroundTheWorldScreenStrings
    "es-ES" -> EsAroundTheWorldScreenStrings
    else -> EnAroundTheWorldScreenStrings
}
