// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class SubjectsScreenStrings(
    val fundamentals: String,
    val fundamentalsTagline: String,
    val continuity: String,
    val physics: String,
    val physicsTagline: String,
    val chemistry: String,
    val chemistryTagline: String,
    val life: String,
    val lifeTagline: String,
    val humanHistory: String,
    val comingSoon: String,
    val newContentCard: String,
    val tourMenu: String,
    val tourSubject: String,
    val tourOptions: String,
)

val EnSubjectsScreenStrings = SubjectsScreenStrings(
    fundamentals = "Fundamentals",
    fundamentalsTagline = "Everything Has a Unique Language",
    continuity = "The Language Is Continuous",
    physics = "Physics",
    physicsTagline = "The Laws of the Universe",
    chemistry = "Chemistry",
    chemistryTagline = "Matter and Us",
    life = "Life",
    lifeTagline = "What Is Life?",
    humanHistory = "Human History",
    comingSoon = "New classes are coming soon.",
    newContentCard = "\uD83C\uDF81 More free classes are on the way, and you can help us choose them!\n\nTap the menu \u2630 and choose About Us to learn how to ask for a new class and to see the latest news.",
    tourMenu = "Tap \u2630 to open the menu: language, settings and the other screens of the app.",
    tourSubject = "Tap a circle to open a subject and start a class.",
    tourOptions = "Tap the three dots at the top right to reset your classes and start again from the first one.",
)

val PtSubjectsScreenStrings = SubjectsScreenStrings(
    fundamentals = "Fundamentos",
    fundamentalsTagline = "Tudo tem uma linguagem única",
    continuity = "A linguagem é contínua",
    physics = "Física",
    physicsTagline = "As leis do universo",
    chemistry = "Química",
    chemistryTagline = "A matéria e nós",
    life = "Vida",
    lifeTagline = "O que é a vida?",
    humanHistory = "História humana",
    comingSoon = "Novas aulas estão chegando em breve.",
    newContentCard = "\uD83C\uDF81 Mais aulas gratuitas estão chegando, e você pode nos ajudar a escolhê-las!\n\nToque no menu \u2630 e escolha Sobre nós para descobrir como pedir uma nova aula e ver as novidades.",
    tourMenu = "Toque em \u2630 para abrir o menu: idioma, opções e as outras telas do aplicativo.",
    tourSubject = "Toque em um círculo para abrir um assunto e começar uma aula.",
    tourOptions = "Toque nos três pontinhos no canto superior direito para reiniciar suas aulas e começar de novo desde a primeira.",
)

val EsSubjectsScreenStrings = SubjectsScreenStrings(
    fundamentals = "Fundamentos",
    fundamentalsTagline = "Todo tiene un lenguaje único",
    continuity = "El lenguaje es continuo",
    physics = "Física",
    physicsTagline = "Las leyes del universo",
    chemistry = "Química",
    chemistryTagline = "La materia y nosotros",
    life = "Vida",
    lifeTagline = "¿Qué es la vida?",
    humanHistory = "Historia humana",
    comingSoon = "Pronto habrá nuevas clases.",
    newContentCard = "\uD83C\uDF81 ¡Más clases gratuitas están por llegar, y puedes ayudarnos a elegirlas!\n\nToca el menú \u2630 y elige Sobre nosotros para saber cómo pedir una clase nueva y ver las novedades.",
    tourMenu = "Toca \u2630 para abrir el menú: idioma, opciones y las demás pantallas de la aplicación.",
    tourSubject = "Toca un círculo para abrir un tema y empezar una clase.",
    tourOptions = "Toca los tres puntos de arriba a la derecha para reiniciar tus clases y empezar otra vez desde la primera.",
)

val LocalSubjectsScreenStrings = staticCompositionLocalOf { EnSubjectsScreenStrings }

fun subjectsScreenStringsForLanguage(language: String): SubjectsScreenStrings = when (language) {
    "pt-BR" -> PtSubjectsScreenStrings
    "es-ES" -> EsSubjectsScreenStrings
    else -> EnSubjectsScreenStrings
}
