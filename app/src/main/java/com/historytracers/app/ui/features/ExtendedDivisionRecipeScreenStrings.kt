// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class ExtendedDivisionRecipeScreenStrings(
    val title: String,
    val formatLabel: String,
    val resultBelow: String,
    val resultTop: String,
    val tableTitle: String,
    val tableRangeCaption: String,
    val divisionCaption: String,
)

val EnExtendedDivisionRecipeScreenStrings = ExtendedDivisionRecipeScreenStrings(
    title = "Extended Division Recipe",
    formatLabel = "Division format:",
    resultBelow = "Result below",
    resultTop = "Result on top",
    tableTitle = "Multiplication Table of 5",
    tableRangeCaption = "The results range from 0 to 50.",
    divisionCaption = "Division of 320 by 5.",
)

val PtExtendedDivisionRecipeScreenStrings = ExtendedDivisionRecipeScreenStrings(
    title = "Receita Estendida da Divis\u00E3o",
    formatLabel = "Formato da divis\u00E3o:",
    resultBelow = "Resultado abaixo",
    resultTop = "Resultado acima",
    tableTitle = "Tabuada do 5",
    tableRangeCaption = "Os resultados v\u00E3o de 0 a 50.",
    divisionCaption = "Divis\u00E3o de 320 por 5.",
)

val EsExtendedDivisionRecipeScreenStrings = ExtendedDivisionRecipeScreenStrings(
    title = "Receta Extendida de la Divisi\u00F3n",
    formatLabel = "Formato de la divisi\u00F3n:",
    resultBelow = "Resultado debajo",
    resultTop = "Resultado encima",
    tableTitle = "Tabla de Multiplicar del 5",
    tableRangeCaption = "Los resultados van de 0 a 50.",
    divisionCaption = "Divisi\u00F3n de 320 entre 5.",
)

val LocalExtendedDivisionRecipeScreenStrings =
    staticCompositionLocalOf { EnExtendedDivisionRecipeScreenStrings }

fun extendedDivisionRecipeScreenStringsForLanguage(language: String): ExtendedDivisionRecipeScreenStrings = when (language) {
    "pt-BR" -> PtExtendedDivisionRecipeScreenStrings
    "es-ES" -> EsExtendedDivisionRecipeScreenStrings
    else -> EnExtendedDivisionRecipeScreenStrings
}
