// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class FirstHandsScreenStrings(
    val title: String,
)

val EnFirstHandsScreenStrings = FirstHandsScreenStrings(
    title = "The First Ones (Hands)",
)

val PtFirstHandsScreenStrings = FirstHandsScreenStrings(
    title = "Os primeiros (M\u00e3os)",
)

val EsFirstHandsScreenStrings = FirstHandsScreenStrings(
    title = "Los primeros (Manos)",
)

val LocalFirstHandsScreenStrings = staticCompositionLocalOf { EnFirstHandsScreenStrings }

fun firstHandsScreenStringsForLanguage(language: String): FirstHandsScreenStrings = when (language) {
    "pt-BR" -> PtFirstHandsScreenStrings
    "es-ES" -> EsFirstHandsScreenStrings
    else -> EnFirstHandsScreenStrings
}
