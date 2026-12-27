// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class HumanHistoryScreenStrings(
    val title: String,
    val literatureAndFacts: String,
)

val EnHumanHistoryScreenStrings = HumanHistoryScreenStrings(
    title = "Human History",
    literatureAndFacts = "Literature and Facts",
)

val PtHumanHistoryScreenStrings = HumanHistoryScreenStrings(
    title = "História humana",
    literatureAndFacts = "Literatura e fatos",
)

val EsHumanHistoryScreenStrings = HumanHistoryScreenStrings(
    title = "Historia humana",
    literatureAndFacts = "Literatura y hechos",
)

val LocalHumanHistoryScreenStrings = staticCompositionLocalOf { EnHumanHistoryScreenStrings }

fun humanHistoryScreenStringsForLanguage(language: String): HumanHistoryScreenStrings = when (language) {
    "pt-BR" -> PtHumanHistoryScreenStrings
    "es-ES" -> EsHumanHistoryScreenStrings
    else -> EnHumanHistoryScreenStrings
}
