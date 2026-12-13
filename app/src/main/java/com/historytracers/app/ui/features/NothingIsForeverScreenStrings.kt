// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class NothingIsForeverScreenStrings(
    val title: String,
    val square: String,
    val circle: String,
    val transformerDescription: String,
    val wrongAnswerMessage: String,
    val scoreDoubledMessage: String,
)

val EnNothingIsForeverScreenStrings = NothingIsForeverScreenStrings(
    title = "Nothing Is Forever",
    square = "Square",
    circle = "Circle",
    transformerDescription = "A shape that changes from a square into a circle as the bar moves",
    wrongAnswerMessage = "This is not the expected answer. But you have learned something new, so we are going to reward you with 1 point in your score.",
    scoreDoubledMessage = "Great! Because you answered correctly, your score for this screen will be doubled. Keep paying attention and learning!",
)

val PtNothingIsForeverScreenStrings = NothingIsForeverScreenStrings(
    title = "Nada é para sempre",
    square = "Quadrado",
    circle = "Círculo",
    transformerDescription = "Uma forma que muda de quadrado para círculo conforme a barra se move",
    wrongAnswerMessage = "Esta não é a resposta esperada. Mas você aprendeu algo novo, então vamos recompensá-lo com 1 ponto na sua pontuação.",
    scoreDoubledMessage = "Ótimo! Como você respondeu corretamente, sua pontuação nesta tela será dobrada. Continue prestando atenção e aprendendo!",
)

val EsNothingIsForeverScreenStrings = NothingIsForeverScreenStrings(
    title = "Nada es para siempre",
    square = "Cuadrado",
    circle = "Círculo",
    transformerDescription = "Una forma que cambia de cuadrado a círculo a medida que se mueve la barra",
    wrongAnswerMessage = "Esta no es la respuesta esperada. Pero has aprendido algo nuevo, así que vamos a recompensarte con 1 punto en tu puntuación.",
    scoreDoubledMessage = "¡Genial! Como respondiste correctamente, tu puntuación en esta pantalla se duplicará. ¡Sigue prestando atención y aprendiendo!",
)

val LocalNothingIsForeverScreenStrings = staticCompositionLocalOf { EnNothingIsForeverScreenStrings }

fun nothingIsForeverScreenStringsForLanguage(language: String): NothingIsForeverScreenStrings = when (language) {
    "pt-BR" -> PtNothingIsForeverScreenStrings
    "es-ES" -> EsNothingIsForeverScreenStrings
    else -> EnNothingIsForeverScreenStrings
}
