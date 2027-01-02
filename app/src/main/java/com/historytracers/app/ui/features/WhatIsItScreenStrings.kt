// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class WhatIsItScreenStrings(
    val title: String,
    val fullTitle: String,
)

val EnWhatIsItScreenStrings = WhatIsItScreenStrings(
    title = "What Is It?",
    fullTitle = "Multiplication Table (What Is It?)",
)

val PtWhatIsItScreenStrings = WhatIsItScreenStrings(
    title = "O que \u00e9 isto?",
    fullTitle = "Tabuada (O que \u00e9 isto?)",
)

val EsWhatIsItScreenStrings = WhatIsItScreenStrings(
    title = "\u00bfQu\u00e9 es esto?",
    fullTitle = "Tabla de Multiplicar (\u00bfQu\u00e9 es esto?)",
)

val LocalWhatIsItScreenStrings = staticCompositionLocalOf { EnWhatIsItScreenStrings }

fun whatIsItScreenStringsForLanguage(language: String): WhatIsItScreenStrings = when (language) {
    "pt-BR" -> PtWhatIsItScreenStrings
    "es-ES" -> EsWhatIsItScreenStrings
    else -> EnWhatIsItScreenStrings
}
