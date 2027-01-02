// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class RoadToSomewhereScreenStrings(
    val title: String,
    val walkAmongNumbers: String,
    val carryingInAddition: String,
    val theOrderOfAddition: String,
    val runningAmongNumbers: String,
    val advancingAndComplementing: String,
    val carryOrNotCarry: String,
    val playingWithAxioms: String,
    val sunTzuAddition: String,
    val practicingAddition: String,
    val practicingAdditionTyped: String,
    val practicingAdditionChosen: String,
    val numberOne: String,
    val commutativeExpression: String,
    val axiomsExpression: String,
    val practicingExpression: String,
)

val EnRoadToSomewhereScreenStrings = RoadToSomewhereScreenStrings(
    title = "A Road to Somewhere",
    walkAmongNumbers = "Walking Among Numbers",
    carryingInAddition = "Carrying in Addition",
    theOrderOfAddition = "The Order of Addition",
    runningAmongNumbers = "Running Among Numbers",
    advancingAndComplementing = "Advancing and Complementing",
    carryOrNotCarry = "Carry or Not Carry?",
    playingWithAxioms = "Practicing the Axioms of Addition",
    sunTzuAddition = "Sun Tzu and Addition",
    practicingAddition = "Practicing Addition",
    practicingAdditionTyped = "Practicing Addition with Typed Values",
    practicingAdditionChosen = "Practicing Addition with Chosen Numbers",
    numberOne = "1",
    commutativeExpression = "1 + 2 = 2 + 1",
    axiomsExpression = "a + 0 = a,\na + b = b + a",
    practicingExpression = "12+34",
)

val PtRoadToSomewhereScreenStrings = RoadToSomewhereScreenStrings(
    title = "Uma estrada para algum lugar",
    walkAmongNumbers = "Andar entre os n\u00fameros",
    carryingInAddition = "O Vai-Um na Adi\u00e7\u00e3o",
    theOrderOfAddition = "A ordem da Adi\u00e7\u00e3o",
    runningAmongNumbers = "Correndo entre os n\u00fameros",
    advancingAndComplementing = "Avan\u00e7ando e Complementando",
    carryOrNotCarry = "Vai um ou n\u00e3o vai?",
    playingWithAxioms = "Praticando os axiomas da adi\u00e7\u00e3o",
    sunTzuAddition = "Sun Tzu e a Adi\u00e7\u00e3o",
    practicingAddition = "Praticando Adi\u00e7\u00e3o",
    practicingAdditionTyped = "Praticando Adi\u00e7\u00e3o com Valores Digitados",
    practicingAdditionChosen = "Praticando Adi\u00e7\u00e3o com N\u00fameros Escolhidos",
    numberOne = "1",
    commutativeExpression = "1 + 2 = 2 + 1",
    axiomsExpression = "a + 0 = a,\na + b = b + a",
    practicingExpression = "12+34",
)

val EsRoadToSomewhereScreenStrings = RoadToSomewhereScreenStrings(
    title = "Un camino a alg\u00fan lugar",
    walkAmongNumbers = "Caminar entre n\u00fameros",
    carryingInAddition = "El Llevar en la Adici\u00f3n",
    theOrderOfAddition = "El Orden de la Adici\u00f3n",
    runningAmongNumbers = "Corriendo entre n\u00fameros",
    advancingAndComplementing = "Avanzando y Complementando",
    carryOrNotCarry = "\u00bfSe lleva o no se lleva?",
    playingWithAxioms = "Practicando los axiomas de la suma",
    sunTzuAddition = "Sun Tzu y la Suma",
    practicingAddition = "Practicando Suma",
    practicingAdditionTyped = "Practicando Suma con Valores Escritos",
    practicingAdditionChosen = "Practicando Suma con N\u00fameros Elegidos",
    numberOne = "1",
    commutativeExpression = "1 + 2 = 2 + 1",
    axiomsExpression = "a + 0 = a,\na + b = b + a",
    practicingExpression = "12+34",
)

val LocalRoadToSomewhereScreenStrings = staticCompositionLocalOf { EnRoadToSomewhereScreenStrings }

fun roadToSomewhereScreenStringsForLanguage(language: String): RoadToSomewhereScreenStrings = when (language) {
    "pt-BR" -> PtRoadToSomewhereScreenStrings
    "es-ES" -> EsRoadToSomewhereScreenStrings
    else -> EnRoadToSomewhereScreenStrings
}
