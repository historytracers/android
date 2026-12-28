// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class LiteratureAndFactsScreenStrings(
    val title: String,
    val whichSource: String,
    val firstHumans: String,
    val middleEastArchaeology: String,
    val mesoamericanArchaeology: String,
    val areYouMyFather: String,
    val ourSurname: String,
    val reviewing: String,
)

val EnLiteratureAndFactsScreenStrings = LiteratureAndFactsScreenStrings(
    title = "Literature and Facts",
    whichSource = "Which Source Do I Use?",
    firstHumans = "Are We the First Humans?",
    middleEastArchaeology = "Middle-East Archaeology",
    mesoamericanArchaeology = "Mesoamerican Archaeology",
    areYouMyFather = "Are You My Father?",
    ourSurname = "Our Surname",
    reviewing = "Reviewing",
)

val PtLiteratureAndFactsScreenStrings = LiteratureAndFactsScreenStrings(
    title = "Literatura e fatos",
    whichSource = "Qual fonte eu uso?",
    firstHumans = "Somos os primeiros humanos?",
    middleEastArchaeology = "Arqueologia do Oriente Médio",
    mesoamericanArchaeology = "Arqueologia mesoamericana",
    areYouMyFather = "Você é meu pai?",
    ourSurname = "Nosso sobrenome",
    reviewing = "Revisando",
)

val EsLiteratureAndFactsScreenStrings = LiteratureAndFactsScreenStrings(
    title = "Literatura y hechos",
    whichSource = "¿Qué fuente uso?",
    firstHumans = "¿Somos los primeros humanos?",
    middleEastArchaeology = "Arqueología de Oriente Medio",
    mesoamericanArchaeology = "Arqueología mesoamericana",
    areYouMyFather = "¿Eres mi padre?",
    ourSurname = "Nuestro apellido",
    reviewing = "Repasando",
)

val LocalLiteratureAndFactsScreenStrings = staticCompositionLocalOf { EnLiteratureAndFactsScreenStrings }

fun literatureAndFactsScreenStringsForLanguage(language: String): LiteratureAndFactsScreenStrings = when (language) {
    "pt-BR" -> PtLiteratureAndFactsScreenStrings
    "es-ES" -> EsLiteratureAndFactsScreenStrings
    else -> EnLiteratureAndFactsScreenStrings
}
