// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class OvercomingLimitsScreenStrings(
    val title: String,
    val mayaLabel: String,
    val hinduArabicLabel: String,
)

val EnOvercomingLimitsScreenStrings = OvercomingLimitsScreenStrings(
    title = "Overcoming Limits",
    mayaLabel = "Maya",
    hinduArabicLabel = "Indo-Arabic",
)

val PtOvercomingLimitsScreenStrings = OvercomingLimitsScreenStrings(
    title = "Superando os Limites",
    mayaLabel = "Maia",
    hinduArabicLabel = "Indo-ar\u00e1bico",
)

val EsOvercomingLimitsScreenStrings = OvercomingLimitsScreenStrings(
    title = "Superando los L\u00edmites",
    mayaLabel = "Maya",
    hinduArabicLabel = "Indoar\u00e1bigo",
)

val LocalOvercomingLimitsScreenStrings = staticCompositionLocalOf { EnOvercomingLimitsScreenStrings }

fun overcomingLimitsScreenStringsForLanguage(language: String): OvercomingLimitsScreenStrings = when (language) {
    "pt-BR" -> PtOvercomingLimitsScreenStrings
    "es-ES" -> EsOvercomingLimitsScreenStrings
    else -> EnOvercomingLimitsScreenStrings
}
