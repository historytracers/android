// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class AdvancingAndComplementingScreenStrings(
    val title: String,
    val introTitle: String,
    val introBody: String,
    val complementTitle: String,
    val complementBody: String,
    val ourselvesTitle: String,
    val ourselvesBody: String,
    val calculationCaption: String,
    val limitTitle: String,
    val limitBody: String,
    val figureCaption: String,
    val exercisingTitle: String,
    val exercisingBody: String,
    val exercisingInstruction: String,
    val msgBelow: String,
    val msgAt: String,
    val msgAbove: String,
    val thinkingTitle: String,
    val thinkingQuestion: String,
    val thinkingCorrect: String,
    val thinkingWrong: String,
    val conclusionTitle: String,
    val conclusionBody: String,
)

val EnAdvancingAndComplementingScreenStrings = AdvancingAndComplementingScreenStrings(
    title = "Advancing and Complementing",
    introTitle = "Introduction",
    introBody = "We already know that only one digit, from 0 to 9, fits in each column of a number. When we go beyond 9, we need the next column on the left.\n\nEach column is also called an order: the order of the units, the order of the tens, the order of the hundreds...\n\nIn this class, we will learn to find out, before adding, if we will need the next order. What helps us is called the complement.",
    complementTitle = "Complement to 10",
    complementBody = "The complement is how many are missing to reach 10.\n\nThink of a box with room for 10 eggs. There are 7 eggs inside. How many are missing to fill the box? 3! So the complement of 7 is 3.\n\nNow let us put more eggs in the box:\n\n- With fewer than 3, the box is not full yet.\n- With exactly 3, the box is full: we have 10.\n- With more than 3, some eggs do not fit: we need another box.",
    ourselvesTitle = "Ourselves",
    ourselvesBody = "Open one hand: it has 5 fingers. How many are missing to reach 10? Another 5, the fingers of the other hand! So the complement of 5 is 5.\n\nIf we add 4 to these 5 fingers, we get 9: we do not reach 10. But if we add 5 or more, we reach 10 or go beyond it. Look at Calculation 1:",
    calculationCaption = "Calculation 1: The numbers 5, 6, 7, 8 and 9, each one plus 5. The result is always 10 or more, so we always need the next order.",
    limitTitle = "My Complement, My Limit",
    limitBody = "Let us see the complement in a drawing. There is room for 10 squares, and 6 of them are blue. How many are missing to reach 10? The 4 yellow ones!\n\nSo the complement of 6 is 4, because 6 + 4 = 10. The complement is also our limit: if we add more than 4, we go beyond 10.",
    figureCaption = "Figure 1: The number 6 (blue) and its complement, 4 (yellow). Together they make ten squares.",
    exercisingTitle = "Exercising",
    exercisingBody = "Now it is your turn! We start with 6, and its complement is 4. Tap the arrows to choose the number that we add to 6.",
    exercisingInstruction = "What happens with less than 4? And with exactly 4? And with more than 4?",
    msgBelow = "Less than the complement: the sum stays below 10.",
    msgAt = "This is the complement: we reached 10 and carry 1!",
    msgAbove = "More than the complement: we passed 10 and carry 1!",
    thinkingTitle = "Let Us Think!",
    thinkingQuestion = "We have 7, and its complement is 3. We add 2, which is less than the complement.\n\nDo we carry 1 to the next order?",
    thinkingCorrect = "7 + 2 = 9. When we add less than the complement, we do not reach 10, so there is nothing to carry.",
    thinkingWrong = "Not yet. 7 + 2 = 9. When we add less than the complement, we do not reach 10, so there is nothing to carry.",
    conclusionTitle = "Conclusion",
    conclusionBody = "In this class, we learned that the complement is how many are missing to reach 10. Before adding, look at the complement of the first number:\n\n- If you add less than the complement, you do not carry. For example, 6 + 3 = 9.\n- If you add the complement or more, you carry 1. For example, 6 + 4 = 10 and 6 + 7 = 13.\n\nIn the next class, we will practice what we learned.",
)

val PtAdvancingAndComplementingScreenStrings = AdvancingAndComplementingScreenStrings(
    title = "Avançando e Complementando",
    introTitle = "Introdução",
    introBody = "Já sabemos que só cabe um dígito, de 0 a 9, em cada coluna de um número. Quando passamos de 9, precisamos da próxima coluna à esquerda.\n\nCada coluna também se chama ordem: a ordem das unidades, a ordem das dezenas, a ordem das centenas...\n\nNesta aula, vamos aprender a descobrir, antes de somar, se vamos precisar da próxima ordem. O que nos ajuda se chama complemento.",
    complementTitle = "Complemento até 10",
    complementBody = "O complemento é quanto falta para chegar a 10.\n\nPense em uma caixa onde cabem 10 ovos. Há 7 ovos dentro dela. Quantos faltam para encher a caixa? 3! Então o complemento de 7 é 3.\n\nAgora vamos colocar mais ovos na caixa:\n\n- Com menos de 3, a caixa ainda não está cheia.\n- Com exatamente 3, a caixa fica cheia: temos 10.\n- Com mais de 3, alguns ovos não cabem: precisamos de outra caixa.",
    ourselvesTitle = "Nós mesmos",
    ourselvesBody = "Abra uma mão: ela tem 5 dedos. Quantos faltam para chegar a 10? Mais 5, os dedos da outra mão! Então o complemento de 5 é 5.\n\nSe somarmos 4 a esses 5 dedos, temos 9: não chegamos a 10. Mas, se somarmos 5 ou mais, chegamos a 10 ou passamos dele. Veja o Cálculo 1:",
    calculationCaption = "Cálculo 1: Os números 5, 6, 7, 8 e 9, cada um mais 5. O resultado é sempre 10 ou mais, por isso sempre precisamos da próxima ordem.",
    limitTitle = "Meu complemento, meu limite",
    limitBody = "Vamos ver o complemento em um desenho. Há lugar para 10 quadrados, e 6 deles são azuis. Quantos faltam para chegar a 10? Os 4 amarelos!\n\nEntão o complemento de 6 é 4, porque 6 + 4 = 10. O complemento também é o nosso limite: se somarmos mais que 4, passamos de 10.",
    figureCaption = "Figura 1: O número 6 (azul) e o seu complemento, 4 (amarelo). Juntos, eles formam dez quadrados.",
    exercisingTitle = "Praticando",
    exercisingBody = "Agora é a sua vez! Começamos com 6, e o complemento dele é 4. Toque nas setas para escolher o número que somamos a 6.",
    exercisingInstruction = "O que acontece com menos de 4? E com exatamente 4? E com mais de 4?",
    msgBelow = "Menos que o complemento: a soma fica abaixo de 10.",
    msgAt = "Este é o complemento: chegamos a 10, e vai 1!",
    msgAbove = "Mais que o complemento: passamos de 10, e vai 1!",
    thinkingTitle = "Vamos Pensar!",
    thinkingQuestion = "Temos 7, e o complemento dele é 3. Somamos 2, que é menor que o complemento.\n\nVai 1 para a próxima ordem?",
    thinkingCorrect = "7 + 2 = 9. Quando somamos menos que o complemento, não chegamos a 10, então não vai 1.",
    thinkingWrong = "Ainda não. 7 + 2 = 9. Quando somamos menos que o complemento, não chegamos a 10, então não vai 1.",
    conclusionTitle = "Conclusão",
    conclusionBody = "Nesta aula, aprendemos que o complemento é quanto falta para chegar a 10. Antes de somar, olhe o complemento do primeiro número:\n\n- Se você somar menos que o complemento, não vai 1. Por exemplo, 6 + 3 = 9.\n- Se você somar o complemento ou mais, vai 1. Por exemplo, 6 + 4 = 10 e 6 + 7 = 13.\n\nNa próxima aula, vamos praticar o que aprendemos.",
)

val EsAdvancingAndComplementingScreenStrings = AdvancingAndComplementingScreenStrings(
    title = "Avanzando y Complementando",
    introTitle = "Introducción",
    introBody = "Ya sabemos que solo cabe un dígito, del 0 al 9, en cada columna de un número. Cuando pasamos de 9, necesitamos la siguiente columna a la izquierda.\n\nCada columna también se llama orden: el orden de las unidades, el orden de las decenas, el orden de las centenas...\n\nEn esta clase, aprenderemos a descubrir, antes de sumar, si vamos a necesitar el siguiente orden. Lo que nos ayuda se llama complemento.",
    complementTitle = "Complemento hasta 10",
    complementBody = "El complemento es cuánto falta para llegar a 10.\n\nPiensa en una caja donde caben 10 huevos. Hay 7 huevos dentro. ¿Cuántos faltan para llenar la caja? ¡3! Entonces el complemento de 7 es 3.\n\nAhora pongamos más huevos en la caja:\n\n- Con menos de 3, la caja todavía no está llena.\n- Con exactamente 3, la caja está llena: tenemos 10.\n- Con más de 3, algunos huevos no caben: necesitamos otra caja.",
    ourselvesTitle = "Nosotros mismos",
    ourselvesBody = "Abre una mano: tiene 5 dedos. ¿Cuántos faltan para llegar a 10? Otros 5, ¡los dedos de la otra mano! Entonces el complemento de 5 es 5.\n\nSi sumamos 4 a esos 5 dedos, tenemos 9: no llegamos a 10. Pero, si sumamos 5 o más, llegamos a 10 o lo pasamos. Mira el Cálculo 1:",
    calculationCaption = "Cálculo 1: Los números 5, 6, 7, 8 y 9, cada uno más 5. El resultado es siempre 10 o más, por eso siempre necesitamos el siguiente orden.",
    limitTitle = "Mi complemento, mi límite",
    limitBody = "Veamos el complemento en un dibujo. Hay lugar para 10 cuadrados, y 6 de ellos son azules. ¿Cuántos faltan para llegar a 10? ¡Los 4 amarillos!\n\nEntonces el complemento de 6 es 4, porque 6 + 4 = 10. El complemento también es nuestro límite: si sumamos más de 4, pasamos de 10.",
    figureCaption = "Figura 1: El número 6 (azul) y su complemento, 4 (amarillo). Juntos forman diez cuadrados.",
    exercisingTitle = "Practicando",
    exercisingBody = "¡Ahora te toca a ti! Empezamos con 6, y su complemento es 4. Toca las flechas para elegir el número que sumamos a 6.",
    exercisingInstruction = "¿Qué pasa con menos de 4? ¿Y con exactamente 4? ¿Y con más de 4?",
    msgBelow = "Menos que el complemento: la suma se queda por debajo de 10.",
    msgAt = "Este es el complemento: ¡llegamos a 10 y llevamos 1!",
    msgAbove = "Más que el complemento: ¡pasamos de 10 y llevamos 1!",
    thinkingTitle = "¡Pensemos!",
    thinkingQuestion = "Tenemos 7, y su complemento es 3. Sumamos 2, que es menor que el complemento.\n\n¿Llevamos 1 al siguiente orden?",
    thinkingCorrect = "7 + 2 = 9. Cuando sumamos menos que el complemento, no llegamos a 10, así que no llevamos nada.",
    thinkingWrong = "Todavía no. 7 + 2 = 9. Cuando sumamos menos que el complemento, no llegamos a 10, así que no llevamos nada.",
    conclusionTitle = "Conclusión",
    conclusionBody = "En esta clase, aprendimos que el complemento es cuánto falta para llegar a 10. Antes de sumar, mira el complemento del primer número:\n\n- Si sumas menos que el complemento, no llevas nada. Por ejemplo, 6 + 3 = 9.\n- Si sumas el complemento o más, llevas 1. Por ejemplo, 6 + 4 = 10 y 6 + 7 = 13.\n\nEn la próxima clase, practicaremos lo que aprendimos.",
)

val LocalAdvancingAndComplementingScreenStrings = staticCompositionLocalOf { EnAdvancingAndComplementingScreenStrings }

fun advancingAndComplementingScreenStringsForLanguage(language: String): AdvancingAndComplementingScreenStrings = when (language) {
    "pt-BR" -> PtAdvancingAndComplementingScreenStrings
    "es-ES" -> EsAdvancingAndComplementingScreenStrings
    else -> EnAdvancingAndComplementingScreenStrings
}
