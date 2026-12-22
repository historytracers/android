// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class WhereAreWeFromScreenStrings(
    val title: String,
    val sharedOrigin: String,
    val matterAndEnergy: String,
    val everythingWasTogether: String,
    val sharedWithWho: String,
    val theSameResult: String,
    val halfPiece: String,
    val oddOrEven: String,
    val oddOrEvenGame: String,
    val expanding: String,
    val groupingThrees: String,
)

val EnWhereAreWeFromScreenStrings = WhereAreWeFromScreenStrings(
    title = "Where Are We From?",
    sharedOrigin = "Shared Origin",
    matterAndEnergy = "Matter and Energy",
    everythingWasTogether = "Everything Was Together",
    sharedWithWho = "Sharing with Whom?",
    theSameResult = "The Same Result",
    halfPiece = "Half Piece",
    oddOrEven = "Odd or Even?",
    oddOrEvenGame = "Odd or Even? (The Game)",
    expanding = "Expanding...",
    groupingThrees = "Grouping in Threes",
)

val PtWhereAreWeFromScreenStrings = WhereAreWeFromScreenStrings(
    title = "De onde somos?",
    sharedOrigin = "Origem Compartilhada",
    matterAndEnergy = "Mat\u00e9ria e Energia",
    everythingWasTogether = "Tudo Estava Junto",
    sharedWithWho = "Compartilhar com quem?",
    theSameResult = "O Mesmo Resultado",
    halfPiece = "Meio Peda\u00e7o",
    oddOrEven = "Par ou \u00cdmpar?",
    oddOrEvenGame = "\u00cdmpar ou par? (O Jogo)",
    expanding = "Ampliando...",
    groupingThrees = "Agrupando de Três em Três",
)

val EsWhereAreWeFromScreenStrings = WhereAreWeFromScreenStrings(
    title = "\u00bfDe d\u00f3nde somos?",
    sharedOrigin = "Origen Compartido",
    matterAndEnergy = "Materia y Energ\u00eda",
    everythingWasTogether = "Todo Estaba Junto",
    sharedWithWho = "\u00bfCompartir con qui\u00e9n?",
    theSameResult = "El Mismo Resultado",
    halfPiece = "Medio Pedazo",
    oddOrEven = "\u00bfPar o Impar?",
    oddOrEvenGame = "\u00bfImpar o par? (El Juego)",
    expanding = "Ampliando...",
    groupingThrees = "Agrupando de Tres en Tres",
)

val LocalWhereAreWeFromScreenStrings = staticCompositionLocalOf { EnWhereAreWeFromScreenStrings }

fun whereAreWeFromScreenStringsForLanguage(language: String): WhereAreWeFromScreenStrings = when (language) {
    "pt-BR" -> PtWhereAreWeFromScreenStrings
    "es-ES" -> EsWhereAreWeFromScreenStrings
    else -> EnWhereAreWeFromScreenStrings
}
