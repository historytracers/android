// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class YupanaScreenStrings(
    val practicingAdditionYupana: String,
    val movingInYupana: String,
    val practicingMultiplicationYupana: String,
    val quipuOnTheYupana: String,
    val reverseMovements: String,
    val practicingSubtractionYupana: String,
)

val EnYupanaScreenStrings = YupanaScreenStrings(
    practicingAdditionYupana = "Practicing with the Yupana (Addition)",
    movingInYupana = "Moving in Yupana",
    practicingMultiplicationYupana = "Practicing Multiplication with Yupana",
    quipuOnTheYupana = "Quipu on the Yupana",
    reverseMovements = "Reverse Movements",
    practicingSubtractionYupana = "Practicing Subtraction with Yupana",
)

val PtYupanaScreenStrings = YupanaScreenStrings(
    practicingAdditionYupana = "Exercitando com a Yupana (Adi\u00e7\u00e3o)",
    movingInYupana = "Movendo no Yupana",
    practicingMultiplicationYupana = "Praticando Multiplica\u00e7\u00e3o com a Yupana",
    quipuOnTheYupana = "Quipu na Yupana",
    reverseMovements = "Movimentos Reversos",
    practicingSubtractionYupana = "Praticando Subtra\u00e7\u00e3o com a Yupana",
)

val EsYupanaScreenStrings = YupanaScreenStrings(
    practicingAdditionYupana = "Ejercitando con la Yupana (Adici\u00f3n)",
    movingInYupana = "Movi\u00e9ndose en Yupana",
    practicingMultiplicationYupana = "Practicando Multiplicaci\u00f3n con la Yupana",
    quipuOnTheYupana = "Quipu en la Yupana",
    reverseMovements = "Movimientos Inversos",
    practicingSubtractionYupana = "Practicando Resta con la Yupana",
)

val LocalYupanaScreenStrings = staticCompositionLocalOf { EnYupanaScreenStrings }

fun yupanaScreenStringsForLanguage(language: String): YupanaScreenStrings = when (language) {
    "pt-BR" -> PtYupanaScreenStrings
    "es-ES" -> EsYupanaScreenStrings
    else -> EnYupanaScreenStrings
}
