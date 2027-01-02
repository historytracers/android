// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class IbnAlHaythamScreenStrings(
    val title: String,
)

val EnIbnAlHaythamScreenStrings = IbnAlHaythamScreenStrings(
    title = "The View of Ibn al-Haytham",
)

val PtIbnAlHaythamScreenStrings = IbnAlHaythamScreenStrings(
    title = "A visão de Ibn al-Haytham",
)

val EsIbnAlHaythamScreenStrings = IbnAlHaythamScreenStrings(
    title = "La visión de Ibn al-Haytham",
)

val LocalIbnAlHaythamScreenStrings = staticCompositionLocalOf { EnIbnAlHaythamScreenStrings }

fun ibnAlHaythamScreenStringsForLanguage(language: String): IbnAlHaythamScreenStrings = when (language) {
    "pt-BR" -> PtIbnAlHaythamScreenStrings
    "es-ES" -> EsIbnAlHaythamScreenStrings
    else -> EnIbnAlHaythamScreenStrings
}
