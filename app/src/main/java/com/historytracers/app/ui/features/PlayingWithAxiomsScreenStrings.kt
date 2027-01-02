// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class PlayingWithAxiomsScreenStrings(
    val title: String,
    val explanation: String,
    val levelWord: String,
    val exerciseWord: String,
    val of: String,
    val scoreProgress: String,
    val equationLabel: String,
    val arrowsLabel: String,
    val restart: String,
    val playAgain: String,
    val level1Desc: String,
    val level2Desc: String,
    val level3Desc: String,
    val instr1: String,
    val instr2: String,
    val instr3: String,
    val increase: String,
    val decrease: String,
    val levelComplete: String,
    val gameComplete: String,
)

val EnPlayingWithAxiomsScreenStrings = PlayingWithAxiomsScreenStrings(
    title = "Practicing the Axioms of Addition",
    explanation = "An axiom is a basic rule that we accept as true. Find the missing numbers and see the axioms of addition at work!",
    levelWord = "Level",
    exerciseWord = "Exercise",
    of = "of",
    scoreProgress = "Score: %d/%d",
    equationLabel = "Equation",
    arrowsLabel = "Arrows",
    restart = "Restart",
    playAgain = "Play again",
    level1Desc = "a + 0 = a",
    level2Desc = "a + b = b + a (Part 1)",
    level3Desc = "a + b = b + a (Part 2)",
    instr1 = "Adding 0 does not change the number. Tap the arrows until the two sides of the = sign are worth the same.",
    instr2 = "The numbers can swap places. One is missing on the right: tap the arrows to find it.",
    instr3 = "Now both are missing! Write on the right the same numbers as on the left, in swapped places.",
    increase = "Increase",
    decrease = "Decrease",
    levelComplete = "Congratulations, you finished level %d!",
    gameComplete = "Game complete! Congratulations!",
)

val PtPlayingWithAxiomsScreenStrings = PlayingWithAxiomsScreenStrings(
    title = "Praticando os axiomas da adi\u00e7\u00e3o",
    explanation = "Um axioma \u00e9 uma regra b\u00e1sica que aceitamos como verdadeira. Descubra os n\u00fameros que faltam e veja os axiomas da adi\u00e7\u00e3o funcionando!",
    levelWord = "N\u00edvel",
    exerciseWord = "Exerc\u00edcio",
    of = "de",
    scoreProgress = "Pontua\u00e7\u00e3o: %d/%d",
    equationLabel = "Equa\u00e7\u00e3o",
    arrowsLabel = "Setas",
    restart = "Reiniciar",
    playAgain = "Jogar novamente",
    level1Desc = "a + 0 = a",
    level2Desc = "a + b = b + a (Parte 1)",
    level3Desc = "a + b = b + a (Parte 2)",
    instr1 = "Somar 0 n\u00e3o muda o n\u00famero. Toque nas setas at\u00e9 os dois lados do sinal = valerem o mesmo.",
    instr2 = "Os n\u00fameros podem trocar de lugar. Falta um \u00e0 direita: toque nas setas para ach\u00e1-lo.",
    instr3 = "Agora faltam os dois! Coloque \u00e0 direita os mesmos n\u00fameros da esquerda, com os lugares trocados.",
    increase = "Aumentar",
    decrease = "Diminuir",
    levelComplete = "Parab\u00e9ns, voc\u00ea finalizou o n\u00edvel %d!",
    gameComplete = "Jogo conclu\u00eddo! Parab\u00e9ns!",
)

val EsPlayingWithAxiomsScreenStrings = PlayingWithAxiomsScreenStrings(
    title = "Practicando los axiomas de la suma",
    explanation = "Un axioma es una regla b\u00e1sica que aceptamos como verdadera. \u00a1Descubre los n\u00fameros que faltan y mira c\u00f3mo funcionan los axiomas de la suma!",
    levelWord = "Nivel",
    exerciseWord = "Ejercicio",
    of = "de",
    scoreProgress = "Puntuaci\u00f3n: %d/%d",
    equationLabel = "Ecuaci\u00f3n",
    arrowsLabel = "Flechas",
    restart = "Reiniciar",
    playAgain = "Jugar de nuevo",
    level1Desc = "a + 0 = a",
    level2Desc = "a + b = b + a (Parte 1)",
    level3Desc = "a + b = b + a (Parte 2)",
    instr1 = "Sumar 0 no cambia el n\u00famero. Toca las flechas hasta que los dos lados del signo = valgan lo mismo.",
    instr2 = "Los n\u00fameros pueden cambiar de lugar. Falta uno a la derecha: toca las flechas para hallarlo.",
    instr3 = "\u00a1Ahora faltan los dos! Pon a la derecha los mismos n\u00fameros de la izquierda, con los lugares cambiados.",
    increase = "Aumentar",
    decrease = "Disminuir",
    levelComplete = "\u00a1Felicitaciones, terminaste el nivel %d!",
    gameComplete = "\u00a1Juego completado! \u00a1Felicidades!",
)

val LocalPlayingWithAxiomsScreenStrings = staticCompositionLocalOf { EnPlayingWithAxiomsScreenStrings }

fun playingWithAxiomsScreenStringsForLanguage(language: String): PlayingWithAxiomsScreenStrings = when (language) {
    "pt-BR" -> PtPlayingWithAxiomsScreenStrings
    "es-ES" -> EsPlayingWithAxiomsScreenStrings
    else -> EnPlayingWithAxiomsScreenStrings
}
