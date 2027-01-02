// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class PracticingAdditionTypedScreenStrings(
    // Intro screen
    val introBody: String,
    val checkingBody: String,
    val complementBody: String,
    val finishBody: String,
    val start: String,
    // Game screen
    val title: String,
    val orderUnits: String,
    val orderTens: String,
    val orderHundreds: String,
    val questionTemplate: String,
    val incomingNote: String,
    val msgCarry: String,
    val msgNoCarry: String,
    val wrongDigit: String,
    val wrongCarry: String,
    val congrats: String,
    val perfect: String,
    val nextColumn: String,
    val newProblem: String,
    val squaresLabel: String,
    val squaresUsed: String,
    val complementPending: String,
    val complementUsed: String,
    val digitLabel: String,
    val carryLabel: String,
)

val EnPracticingAdditionTypedScreenStrings = PracticingAdditionTypedScreenStrings(
    introBody = "Now you will write the numbers yourself! Add one column at a time, starting with the units, and write below the line the digit that stays in the column. If the sum reaches ten, also write 1 in the small box at the top: it is the 1 that we carry to the next column.",
    checkingBody = "The app checks each number as you write it. The squares below show the sum in colors. If something is wrong, a tip appears and you can try again. When everything is right, the button for the next column appears.",
    complementBody = "Here is an example: 7 + 5. The complement of 7 is 3, because 3 are missing to reach ten. We have 5, so we reach ten and 2 are left over. We write 2 and carry 1: 7 + 5 = 12.",
    finishBody = "At the end of each addition, you can try another one.",
    start = "Start",
    title = "Practicing Addition with Typed Values",
    orderUnits = "Units",
    orderTens = "Tens",
    orderHundreds = "Hundreds",
    questionTemplate = "The %s column has %d. Add %d and write below the line the digit that stays. Did the sum reach ten? Then also write 1 in the small box at the top.",
    incomingNote = "Remember the 1 that came from the column on the right: %d + 1 = %d.",
    msgCarry = "%1\$d + %2\$d = %3\$d. It reaches 10: we write %4\$d in the %5\$s column and carry 1 to the next one.",
    msgNoCarry = "%1\$d + %2\$d = %3\$d. It does not reach 10: we write %4\$d in the %5\$s column.",
    wrongDigit = "Not this digit yet. The complement of %1\$d is %2\$d: this is how many are missing to reach ten. Use it to find the digit of the %3\$s column.",
    wrongCarry = "Look at the 1 that we carry: %1\$d + %2\$d reaches ten, so write 1 in the small box at the top.",
    congrats = "\u2705 Correct! Tap 'Next column' to continue.",
    perfect = "\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89 PERFECT! \uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\n%d + %d = %d\nGreat job!",
    nextColumn = "Next column",
    newProblem = "New problem",
    squaresLabel = "The squares of this column",
    squaresUsed = "Squares added: %d.",
    complementPending = "The complement of %1\$d is %2\$d. Still missing to reach ten: %3\$d.",
    complementUsed = "The complement of %1\$d is %2\$d: with %2\$d squares we reached ten. Outside the group: %3\$d.",
    digitLabel = "Digit that stays in the column",
    carryLabel = "The 1 that goes to the next column",
)

val PtPracticingAdditionTypedScreenStrings = PracticingAdditionTypedScreenStrings(
    introBody = "Agora \u00e9 voc\u00ea quem escreve os n\u00fameros! Some uma coluna de cada vez, come\u00e7ando pelas unidades, e escreva embaixo da linha o d\u00edgito que fica na coluna. Se a soma chegar a dez, escreva tamb\u00e9m 1 na caixinha de cima: \u00e9 o 1 que vai para a pr\u00f3xima coluna.",
    checkingBody = "O aplicativo confere cada n\u00famero enquanto voc\u00ea escreve. Os quadrados embaixo mostram a soma com cores. Se algo estiver errado, aparece uma dica, e voc\u00ea pode tentar de novo. Quando tudo estiver certo, aparece o bot\u00e3o para a pr\u00f3xima coluna.",
    complementBody = "Veja um exemplo: 7 + 5. O complemento de 7 \u00e9 3, porque faltam 3 para chegar a dez. Temos 5, ent\u00e3o chegamos a dez e sobram 2. Escrevemos 2, e vai 1: 7 + 5 = 12.",
    finishBody = "No fim de cada soma, voc\u00ea pode tentar outra.",
    start = "Come\u00e7ar",
    title = "Praticando Adi\u00e7\u00e3o com Valores Digitados",
    orderUnits = "Unidades",
    orderTens = "Dezenas",
    orderHundreds = "Centenas",
    questionTemplate = "A coluna das %s tem %d. Some %d e escreva embaixo da linha o d\u00edgito que fica. A soma chegou a dez? Ent\u00e3o escreva tamb\u00e9m 1 na caixinha de cima.",
    incomingNote = "Lembre-se do 1 que veio da coluna da direita: %d + 1 = %d.",
    msgCarry = "%1\$d + %2\$d = %3\$d. Chega a 10: escrevemos %4\$d na coluna das %5\$s, e vai 1 para a pr\u00f3xima.",
    msgNoCarry = "%1\$d + %2\$d = %3\$d. N\u00e3o chega a 10: escrevemos %4\$d na coluna das %5\$s.",
    wrongDigit = "Ainda n\u00e3o \u00e9 esse d\u00edgito. O complemento de %1\$d \u00e9 %2\$d: \u00e9 quanto falta para chegar a dez. Use-o para achar o d\u00edgito da coluna das %3\$s.",
    wrongCarry = "Olhe o vai-um: %1\$d + %2\$d chega a dez, ent\u00e3o escreva 1 na caixinha de cima.",
    congrats = "\u2705 Correto! Toque em 'Pr\u00f3xima coluna' para continuar.",
    perfect = "\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89 PERFEITO! \uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\n%d + %d = %d\nBom trabalho!",
    nextColumn = "Pr\u00f3xima coluna",
    newProblem = "Novo problema",
    squaresLabel = "Os quadrados desta coluna",
    squaresUsed = "Quadrados somados: %d.",
    complementPending = "O complemento de %1\$d \u00e9 %2\$d. Ainda falta para chegar a dez: %3\$d.",
    complementUsed = "O complemento de %1\$d \u00e9 %2\$d: com %2\$d, chegamos a dez. Fora do grupo: %3\$d.",
    digitLabel = "D\u00edgito que fica na coluna",
    carryLabel = "O 1 que vai para a pr\u00f3xima coluna",
)

val EsPracticingAdditionTypedScreenStrings = PracticingAdditionTypedScreenStrings(
    introBody = "\u00a1Ahora t\u00fa escribes los n\u00fameros! Suma una columna a la vez, empezando por las unidades, y escribe debajo de la l\u00ednea el d\u00edgito que se queda en la columna. Si la suma llega a diez, escribe tambi\u00e9n 1 en la casilla de arriba: es el 1 que llevamos a la siguiente columna.",
    checkingBody = "La aplicaci\u00f3n comprueba cada n\u00famero mientras escribes. Los cuadrados de abajo muestran la suma con colores. Si algo est\u00e1 mal, aparece una pista y puedes intentarlo otra vez. Cuando todo est\u00e1 bien, aparece el bot\u00f3n para la siguiente columna.",
    complementBody = "Mira un ejemplo: 7 + 5. El complemento de 7 es 3, porque faltan 3 para llegar a diez. Tenemos 5, as\u00ed que llegamos a diez y sobran 2. Escribimos 2 y llevamos 1: 7 + 5 = 12.",
    finishBody = "Al final de cada suma, puedes intentar otra.",
    start = "Empezar",
    title = "Practicando Suma con Valores Escritos",
    orderUnits = "Unidades",
    orderTens = "Decenas",
    orderHundreds = "Centenas",
    questionTemplate = "La columna de las %s tiene %d. Suma %d y escribe debajo de la l\u00ednea el d\u00edgito que se queda. \u00bfLa suma lleg\u00f3 a diez? Entonces escribe tambi\u00e9n 1 en la casilla de arriba.",
    incomingNote = "Recuerda el 1 que vino de la columna de la derecha: %d + 1 = %d.",
    msgCarry = "%1\$d + %2\$d = %3\$d. Llega a 10: escribimos %4\$d en la columna de las %5\$s y llevamos 1 a la siguiente.",
    msgNoCarry = "%1\$d + %2\$d = %3\$d. No llega a 10: escribimos %4\$d en la columna de las %5\$s.",
    wrongDigit = "Todav\u00eda no es ese d\u00edgito. El complemento de %1\$d es %2\$d: es cu\u00e1nto falta para llegar a diez. \u00dasalo para hallar el d\u00edgito de la columna de las %3\$s.",
    wrongCarry = "Mira el 1 que llevamos: %1\$d + %2\$d llega a diez, as\u00ed que escribe 1 en la casilla de arriba.",
    congrats = "\u2705 \u00a1Correcto! Toca 'Siguiente columna' para continuar.",
    perfect = "\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89 \u00a1PERFECTO! \uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\n%d + %d = %d\n\u00a1Buen trabajo!",
    nextColumn = "Siguiente columna",
    newProblem = "Nuevo problema",
    squaresLabel = "Los cuadrados de esta columna",
    squaresUsed = "Cuadrados sumados: %d.",
    complementPending = "El complemento de %1\$d es %2\$d. Todav\u00eda falta para llegar a diez: %3\$d.",
    complementUsed = "El complemento de %1\$d es %2\$d: con %2\$d, llegamos a diez. Fuera del grupo: %3\$d.",
    digitLabel = "D\u00edgito que se queda en la columna",
    carryLabel = "El 1 que llevamos a la siguiente columna",
)

val LocalPracticingAdditionTypedScreenStrings = staticCompositionLocalOf { EnPracticingAdditionTypedScreenStrings }

fun practicingAdditionTypedScreenStringsForLanguage(language: String): PracticingAdditionTypedScreenStrings = when (language) {
    "pt-BR" -> PtPracticingAdditionTypedScreenStrings
    "es-ES" -> EsPracticingAdditionTypedScreenStrings
    else -> EnPracticingAdditionTypedScreenStrings
}
