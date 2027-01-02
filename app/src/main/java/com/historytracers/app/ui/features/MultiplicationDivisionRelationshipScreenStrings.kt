// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MultiplicationDivisionRelationshipScreenStrings(
    val title: String,
)

val EnMultiplicationDivisionRelationshipScreenStrings = MultiplicationDivisionRelationshipScreenStrings(
    title = "The Relationship Between Multiplication and Division",
)

val PtMultiplicationDivisionRelationshipScreenStrings = MultiplicationDivisionRelationshipScreenStrings(
    title = "A Rela\u00E7\u00E3o Entre Multiplica\u00E7\u00E3o e Divis\u00E3o",
)

val EsMultiplicationDivisionRelationshipScreenStrings = MultiplicationDivisionRelationshipScreenStrings(
    title = "La Relaci\u00F3n Entre Multiplicaci\u00F3n y Divisi\u00F3n",
)

val LocalMultiplicationDivisionRelationshipScreenStrings =
    staticCompositionLocalOf { EnMultiplicationDivisionRelationshipScreenStrings }

fun multiplicationDivisionRelationshipScreenStringsForLanguage(
    language: String
): MultiplicationDivisionRelationshipScreenStrings = when (language) {
    "pt-BR" -> PtMultiplicationDivisionRelationshipScreenStrings
    "es-ES" -> EsMultiplicationDivisionRelationshipScreenStrings
    else -> EnMultiplicationDivisionRelationshipScreenStrings
}
