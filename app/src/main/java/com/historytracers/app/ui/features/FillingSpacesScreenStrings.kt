// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class FillingSpacesScreenStrings(
    val title: String,
    val wrongAnswerMessage: String,
    val scoreDoubledMessage: String,
    val numberOfParts: String,
    val lengthOfEachPart: String,
    val fewerParts: String,
    val moreParts: String,
)

val EnFillingSpacesScreenStrings = FillingSpacesScreenStrings(
    title = "Filling Spaces",
    wrongAnswerMessage = "This is not the expected answer. But you have learned something new in your life, so we are going to reward you with 1 point in your score.",
    scoreDoubledMessage = "Great! Because you answered correctly, your score for this screen will be doubled. Keep paying attention and learning!",
    numberOfParts = "Number of parts: %d",
    lengthOfEachPart = "Each part: 10 ÷ %d = %d",
    fewerParts = "Fewer parts",
    moreParts = "More parts",
)

val PtFillingSpacesScreenStrings = FillingSpacesScreenStrings(
    title = "Preenchendo espaços",
    wrongAnswerMessage = "Esta n\u00e3o \u00e9 a resposta esperada. Mas voc\u00ea aprendeu algo novo na sua vida, ent\u00e3o vamos recompens\u00e1-lo com 1 ponto na sua pontua\u00e7\u00e3o.",
    scoreDoubledMessage = "\u00d3timo! Como voc\u00ea respondeu corretamente, sua pontua\u00e7\u00e3o nesta tela ser\u00e1 dobrada. Continue prestando aten\u00e7\u00e3o e aprendendo!",
    numberOfParts = "Número de partes: %d",
    lengthOfEachPart = "Cada parte: 10 ÷ %d = %d",
    fewerParts = "Menos partes",
    moreParts = "Mais partes",
)

val EsFillingSpacesScreenStrings = FillingSpacesScreenStrings(
    title = "Llenando espacios",
    wrongAnswerMessage = "Esta no es la respuesta esperada. Pero has aprendido algo nuevo en tu vida, as\u00ed que vamos a recompensarte con 1 punto en tu puntuaci\u00f3n.",
    scoreDoubledMessage = "\u00a1Genial! Como respondiste correctamente, tu puntuaci\u00f3n en esta pantalla se duplicar\u00e1. \u00a1Sigue prestando atenci\u00f3n y aprendiendo!",
    numberOfParts = "Número de partes: %d",
    lengthOfEachPart = "Cada parte: 10 ÷ %d = %d",
    fewerParts = "Menos partes",
    moreParts = "Más partes",
)

val LocalFillingSpacesScreenStrings = staticCompositionLocalOf { EnFillingSpacesScreenStrings }

fun fillingSpacesScreenStringsForLanguage(language: String): FillingSpacesScreenStrings = when (language) {
    "pt-BR" -> PtFillingSpacesScreenStrings
    "es-ES" -> EsFillingSpacesScreenStrings
    else -> EnFillingSpacesScreenStrings
}
