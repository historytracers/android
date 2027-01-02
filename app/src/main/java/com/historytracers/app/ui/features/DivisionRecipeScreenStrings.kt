// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class DivisionRecipeScreenStrings(
    val title: String,
    val formatLabel: String,
    val resultBelow: String,
    val resultTop: String,
    val groupsCaption: String,
)

val EnDivisionRecipeScreenStrings = DivisionRecipeScreenStrings(
    title = "Division Recipe",
    formatLabel = "Division format:",
    resultBelow = "Result below",
    resultTop = "Result on top",
    groupsCaption = "Four groups of three squares: 4 \u00D7 3 = 12.",
)

val PtDivisionRecipeScreenStrings = DivisionRecipeScreenStrings(
    title = "Receita da Divis\u00E3o",
    formatLabel = "Formato da divis\u00E3o:",
    resultBelow = "Resultado abaixo",
    resultTop = "Resultado acima",
    groupsCaption = "Quatro grupos de tr\u00EAs quadrados: 4 \u00D7 3 = 12.",
)

val EsDivisionRecipeScreenStrings = DivisionRecipeScreenStrings(
    title = "Receta de la Divisi\u00F3n",
    formatLabel = "Formato de la divisi\u00F3n:",
    resultBelow = "Resultado debajo",
    resultTop = "Resultado encima",
    groupsCaption = "Cuatro grupos de tres cuadrados: 4 \u00D7 3 = 12.",
)

val LocalDivisionRecipeScreenStrings = staticCompositionLocalOf { EnDivisionRecipeScreenStrings }

fun divisionRecipeScreenStringsForLanguage(language: String): DivisionRecipeScreenStrings = when (language) {
    "pt-BR" -> PtDivisionRecipeScreenStrings
    "es-ES" -> EsDivisionRecipeScreenStrings
    else -> EnDivisionRecipeScreenStrings
}
