// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class AbacusHistoryScreenStrings(
    val title: String,
)

val EnAbacusHistoryScreenStrings = AbacusHistoryScreenStrings(
    title = "History of Abacuses",
)

val PtAbacusHistoryScreenStrings = AbacusHistoryScreenStrings(
    title = "Hist\u00f3ria dos \u00c1bacos",
)

val EsAbacusHistoryScreenStrings = AbacusHistoryScreenStrings(
    title = "Historia de los \u00c1bacos",
)

val LocalAbacusHistoryScreenStrings = staticCompositionLocalOf { EnAbacusHistoryScreenStrings }

fun abacusHistoryScreenStringsForLanguage(language: String): AbacusHistoryScreenStrings = when (language) {
    "pt-BR" -> PtAbacusHistoryScreenStrings
    "es-ES" -> EsAbacusHistoryScreenStrings
    else -> EnAbacusHistoryScreenStrings
}
