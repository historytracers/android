// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MyBodyScreenStrings(
    val title: String,
)

val EnMyBodyScreenStrings = MyBodyScreenStrings(
    title = "My Body",
)

val PtMyBodyScreenStrings = MyBodyScreenStrings(
    title = "Meu corpo",
)

val EsMyBodyScreenStrings = MyBodyScreenStrings(
    title = "Mi cuerpo",
)

val LocalMyBodyScreenStrings = staticCompositionLocalOf { EnMyBodyScreenStrings }

fun myBodyScreenStringsForLanguage(language: String): MyBodyScreenStrings = when (language) {
    "pt-BR" -> PtMyBodyScreenStrings
    "es-ES" -> EsMyBodyScreenStrings
    else -> EnMyBodyScreenStrings
}
