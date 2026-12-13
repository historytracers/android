// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class ScientificMethodScreenStrings(
    val title: String,
    val whichMethod: String,
    val viewOfIbnAlHaytham: String,
    val theMethod: String,
    val practicingMethod: String,
    val nothingIsForever: String,
    val comingSoon: String,
)

val EnScientificMethodScreenStrings = ScientificMethodScreenStrings(
    title = "Scientific Method",
    whichMethod = "Which Method?",
    viewOfIbnAlHaytham = "The View of Ibn al-Haytham",
    theMethod = "The Method",
    practicingMethod = "Practicing Method",
    nothingIsForever = "Nothing Is Forever",
    comingSoon = "New classes are coming soon.",
)

val PtScientificMethodScreenStrings = ScientificMethodScreenStrings(
    title = "Método científico",
    whichMethod = "Qual método?",
    viewOfIbnAlHaytham = "A visão de Ibn al-Haytham",
    theMethod = "O método",
    practicingMethod = "Praticando o método",
    nothingIsForever = "Nada é para sempre",
    comingSoon = "Novas aulas estão chegando em breve.",
)

val EsScientificMethodScreenStrings = ScientificMethodScreenStrings(
    title = "Método científico",
    whichMethod = "¿Qué método?",
    viewOfIbnAlHaytham = "La visión de Ibn al-Haytham",
    theMethod = "El método",
    practicingMethod = "Practicando el método",
    nothingIsForever = "Nada es para siempre",
    comingSoon = "Pronto habrá nuevas clases.",
)

val LocalScientificMethodScreenStrings = staticCompositionLocalOf { EnScientificMethodScreenStrings }

fun scientificMethodScreenStringsForLanguage(language: String): ScientificMethodScreenStrings =
    when (language) {
        "pt-BR" -> PtScientificMethodScreenStrings
        "es-ES" -> EsScientificMethodScreenStrings
        else -> EnScientificMethodScreenStrings
    }
