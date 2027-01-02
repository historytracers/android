// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class BuildingLikeEtruscanRomansScreenStrings(
    val title: String,
    val instruction: String,
    val completionMessage: String,
    val congratsMessage: String,
)

val EnBuildingLikeEtruscanRomansScreenStrings = BuildingLikeEtruscanRomansScreenStrings(
    title = "Building Like Etruscan-Romans",
    instruction = "Tap the question marks to reveal the hidden Etruscan-Roman numbers. Reveal them all to complete the level.",
    completionMessage = "\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89 CORRECT! \uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\nYou revealed all the Etruscan-Roman numbers!\nGreat job!",
    congratsMessage = "\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89 CONGRATULATIONS! \uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\nYou completed all the levels!\nExcellent work!",
)

val PtBuildingLikeEtruscanRomansScreenStrings = BuildingLikeEtruscanRomansScreenStrings(
    title = "Construindo Como Etrusco-Romanos",
    instruction = "Toque nos pontos de interroga\u00e7\u00e3o para revelar os n\u00fameros etrusco-romanos escondidos. Revele todos para completar o n\u00edvel.",
    completionMessage = "\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89 CORRETO! \uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\nVoc\u00ea revelou todos os n\u00fameros etrusco-romanos!\n\u00d3timo trabalho!",
    congratsMessage = "\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89 PARAB\u00c9NS! \uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\nVoc\u00ea completou todos os n\u00edveis!\nExcelente trabalho!",
)

val EsBuildingLikeEtruscanRomansScreenStrings = BuildingLikeEtruscanRomansScreenStrings(
    title = "Construyendo Como Etrusco-Romanos",
    instruction = "Toca los signos de interrogaci\u00f3n para revelar los n\u00fameros etrusco-romanos escondidos. Rev\u00e9lalos todos para completar el nivel.",
    completionMessage = "\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89 \u00a1CORRECTO! \uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\n\u00a1Revelaste todos los n\u00fameros etrusco-romanos!\n\u00a1Gran trabajo!",
    congratsMessage = "\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89 \u00a1FELICITACIONES! \uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\n\u00a1Completaste todos los niveles!\n\u00a1Excelente trabajo!",
)

val LocalBuildingLikeEtruscanRomansScreenStrings = staticCompositionLocalOf { EnBuildingLikeEtruscanRomansScreenStrings }

fun buildingLikeEtruscanRomansScreenStringsForLanguage(language: String): BuildingLikeEtruscanRomansScreenStrings = when (language) {
    "pt-BR" -> PtBuildingLikeEtruscanRomansScreenStrings
    "es-ES" -> EsBuildingLikeEtruscanRomansScreenStrings
    else -> EnBuildingLikeEtruscanRomansScreenStrings
}
