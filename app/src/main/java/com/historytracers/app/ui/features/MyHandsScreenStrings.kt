// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MyHandsScreenStrings(
    val title: String,
)

val EnMyHandsScreenStrings = MyHandsScreenStrings(
    title = "My Hands",
)

val PtMyHandsScreenStrings = MyHandsScreenStrings(
    title = "Minhas m\u00e3os",
)

val EsMyHandsScreenStrings = MyHandsScreenStrings(
    title = "Mis manos",
)

val LocalMyHandsScreenStrings = staticCompositionLocalOf { EnMyHandsScreenStrings }

fun myHandsScreenStringsForLanguage(language: String): MyHandsScreenStrings = when (language) {
    "pt-BR" -> PtMyHandsScreenStrings
    "es-ES" -> EsMyHandsScreenStrings
    else -> EnMyHandsScreenStrings
}
