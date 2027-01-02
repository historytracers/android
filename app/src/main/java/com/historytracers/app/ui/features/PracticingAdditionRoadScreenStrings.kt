// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class PracticingAdditionRoadScreenStrings(
    // Intro: practice exercise
    val practiceTitle: String,
    val practiceIntro: String,
    val practiceStep1: String,
    val practiceStep2: String,
    val practiceStep3: String,
    val practiceComplement: String,
    val practiceFinish: String,
    val start: String,
    // Game screen
    val title: String,
    val gameInstruction: String,
    val orderUnits: String,
    val orderTens: String,
    val orderHundreds: String,
    val questionTemplate: String,
    val incomingNote: String,
    val msgCarry: String,
    val msgNoCarry: String,
    val squaresLabel: String,
    val squaresUsed: String,
    val complementPending: String,
    val complementUsed: String,
    val addOneSquare: String,
    val removeOneSquare: String,
    val nextColumn: String,
    val newProblem: String,
    val medal: String,
)

val EnPracticingAdditionRoadScreenStrings = PracticingAdditionRoadScreenStrings(
    practiceTitle = "Practicing Addition",
    practiceIntro = "Reading helps, but we really learn by practicing! You will add two numbers, one column at a time: first the units, then the tens, then the hundreds. In each column:",
    practiceStep1 = "The light blue squares show the digit at the top, plus the 1 that came from the column on the right, if there is one.",
    practiceStep2 = "The light yellow squares are yours! Tap the up arrow to add one and the down arrow to remove one, until you have as many as the digit at the bottom.",
    practiceStep3 = "When there are ten squares, they become a group: it is the 1 that we carry to the next column. The squares outside the group stay in the column.",
    practiceComplement = "Tip: before tapping, think of the complement. How many squares are missing to reach ten?",
    practiceFinish = "At the end of each addition, you win a medal (\uD83E\uDD47) and can try another one!",
    start = "Start",
    title = "Practicing Addition",
    gameInstruction = "Add one column at a time, starting with the units. Tap the arrows to add or remove light yellow squares, until you have as many as the digit at the bottom. Ten squares become a group: it is the 1 that we carry to the next column.",
    orderUnits = "Units",
    orderTens = "Tens",
    orderHundreds = "Hundreds",
    questionTemplate = "The %s column has %d. Tap the arrows to add as many squares as the digit at the bottom.",
    incomingNote = "Remember the 1 that came from the column on the right: %d + 1 = %d.",
    msgCarry = "%1\$d + %2\$d = %3\$d. It reaches 10: we write %4\$d in the %5\$s column and carry 1 to the next one.",
    msgNoCarry = "%1\$d + %2\$d = %3\$d. It does not reach 10: we write %4\$d in the %5\$s column.",
    squaresLabel = "The squares of this column",
    squaresUsed = "Squares added: %d.",
    complementPending = "The complement of %1\$d is %2\$d. Still missing to reach ten: %3\$d.",
    complementUsed = "The complement of %1\$d is %2\$d: with %2\$d squares we reached ten. Outside the group: %3\$d.",
    addOneSquare = "Add one square",
    removeOneSquare = "Remove one square",
    nextColumn = "Next column",
    newProblem = "New problem",
    medal = "\uD83E\uDD47",
)

val PtPracticingAdditionRoadScreenStrings = PracticingAdditionRoadScreenStrings(
    practiceTitle = "Praticando Adi\u00e7\u00e3o",
    practiceIntro = "Ler ajuda, mas aprendemos de verdade praticando! Voc\u00ea vai somar dois n\u00fameros, uma coluna de cada vez: primeiro as unidades, depois as dezenas, depois as centenas. Em cada coluna:",
    practiceStep1 = "Os quadrados azul-claro mostram o d\u00edgito de cima, mais o 1 que veio da coluna da direita, se houver.",
    practiceStep2 = "Os quadrados amarelo-claro s\u00e3o seus! Toque na seta para cima para somar um e na seta para baixo para tirar um, at\u00e9 ter tantos quanto o d\u00edgito de baixo.",
    practiceStep3 = "Quando h\u00e1 dez quadrados, eles viram um grupo: \u00e9 o 1 que vai para a pr\u00f3xima coluna. Os quadrados fora do grupo ficam na coluna.",
    practiceComplement = "Dica: antes de tocar, pense no complemento. Quantos quadrados faltam para chegar a dez?",
    practiceFinish = "No fim de cada soma, voc\u00ea ganha uma medalha (\uD83E\uDD47) e pode tentar outra!",
    start = "Come\u00e7ar",
    title = "Praticando Adi\u00e7\u00e3o",
    gameInstruction = "Some uma coluna de cada vez, come\u00e7ando pelas unidades. Toque nas setas para somar ou tirar quadrados amarelo-claro, at\u00e9 ter tantos quanto o d\u00edgito de baixo. Dez quadrados viram um grupo: \u00e9 o 1 que vai para a pr\u00f3xima coluna.",
    orderUnits = "Unidades",
    orderTens = "Dezenas",
    orderHundreds = "Centenas",
    questionTemplate = "A coluna das %s tem %d. Toque nas setas para somar tantos quadrados quanto o d\u00edgito de baixo.",
    incomingNote = "Lembre-se do 1 que veio da coluna da direita: %d + 1 = %d.",
    msgCarry = "%1\$d + %2\$d = %3\$d. Chega a 10: escrevemos %4\$d na coluna das %5\$s, e vai 1 para a pr\u00f3xima.",
    msgNoCarry = "%1\$d + %2\$d = %3\$d. N\u00e3o chega a 10: escrevemos %4\$d na coluna das %5\$s.",
    squaresLabel = "Os quadrados desta coluna",
    squaresUsed = "Quadrados somados: %d.",
    complementPending = "O complemento de %1\$d \u00e9 %2\$d. Ainda falta para chegar a dez: %3\$d.",
    complementUsed = "O complemento de %1\$d \u00e9 %2\$d: com %2\$d, chegamos a dez. Fora do grupo: %3\$d.",
    addOneSquare = "Somar um quadrado",
    removeOneSquare = "Remover um quadrado",
    nextColumn = "Pr\u00f3xima coluna",
    newProblem = "Novo problema",
    medal = "\uD83E\uDD47",
)

val EsPracticingAdditionRoadScreenStrings = PracticingAdditionRoadScreenStrings(
    practiceTitle = "Practicando Suma",
    practiceIntro = "Leer ayuda, \u00a1pero aprendemos de verdad practicando! Vas a sumar dos n\u00fameros, una columna a la vez: primero las unidades, despu\u00e9s las decenas, despu\u00e9s las centenas. En cada columna:",
    practiceStep1 = "Los cuadrados azul claro muestran el d\u00edgito de arriba, m\u00e1s el 1 que vino de la columna de la derecha, si lo hay.",
    practiceStep2 = "\u00a1Los cuadrados amarillo claro son tuyos! Toca la flecha hacia arriba para sumar uno y la flecha hacia abajo para quitar uno, hasta tener tantos como el d\u00edgito de abajo.",
    practiceStep3 = "Cuando hay diez cuadrados, se convierten en un grupo: es el 1 que llevamos a la siguiente columna. Los cuadrados fuera del grupo se quedan en la columna.",
    practiceComplement = "Consejo: antes de tocar, piensa en el complemento. \u00bfCu\u00e1ntos cuadrados faltan para llegar a diez?",
    practiceFinish = "Al final de cada suma, \u00a1ganas una medalla (\uD83E\uDD47) y puedes intentar otra!",
    start = "Empezar",
    title = "Practicando Suma",
    gameInstruction = "Suma una columna a la vez, empezando por las unidades. Toca las flechas para sumar o quitar cuadrados amarillo claro, hasta tener tantos como el d\u00edgito de abajo. Diez cuadrados se convierten en un grupo: es el 1 que llevamos a la siguiente columna.",
    orderUnits = "Unidades",
    orderTens = "Decenas",
    orderHundreds = "Centenas",
    questionTemplate = "La columna de las %s tiene %d. Toca las flechas para sumar tantos cuadrados como el d\u00edgito de abajo.",
    incomingNote = "Recuerda el 1 que vino de la columna de la derecha: %d + 1 = %d.",
    msgCarry = "%1\$d + %2\$d = %3\$d. Llega a 10: escribimos %4\$d en la columna de las %5\$s y llevamos 1 a la siguiente.",
    msgNoCarry = "%1\$d + %2\$d = %3\$d. No llega a 10: escribimos %4\$d en la columna de las %5\$s.",
    squaresLabel = "Los cuadrados de esta columna",
    squaresUsed = "Cuadrados sumados: %d.",
    complementPending = "El complemento de %1\$d es %2\$d. Todav\u00eda falta para llegar a diez: %3\$d.",
    complementUsed = "El complemento de %1\$d es %2\$d: con %2\$d, llegamos a diez. Fuera del grupo: %3\$d.",
    addOneSquare = "Sumar un cuadrado",
    removeOneSquare = "Quitar un cuadrado",
    nextColumn = "Siguiente columna",
    newProblem = "Nuevo problema",
    medal = "\uD83E\uDD47",
)

val LocalPracticingAdditionRoadScreenStrings = staticCompositionLocalOf { EnPracticingAdditionRoadScreenStrings }

fun practicingAdditionRoadScreenStringsForLanguage(language: String): PracticingAdditionRoadScreenStrings = when (language) {
    "pt-BR" -> PtPracticingAdditionRoadScreenStrings
    "es-ES" -> EsPracticingAdditionRoadScreenStrings
    else -> EnPracticingAdditionRoadScreenStrings
}
