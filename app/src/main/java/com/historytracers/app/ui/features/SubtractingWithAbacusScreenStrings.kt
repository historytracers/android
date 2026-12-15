// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class SubtractingWithAbacusScreenStrings(
    val instruction: String,
)

val EnSubtractingWithAbacusScreenStrings = SubtractingWithAbacusScreenStrings(
    instruction = "Set the abacus to show the initial number, then subtract each digit of the subtrahend by tapping the beads. Complete all steps to finish the subtraction.",
)

val PtSubtractingWithAbacusScreenStrings = SubtractingWithAbacusScreenStrings(
    instruction = "Coloque o \u00e1baco para mostrar o n\u00famero inicial e subtraia cada d\u00edgito do subtraendo tocando nas contas. Complete todos os passos para finalizar a subtra\u00e7\u00e3o.",
)

val EsSubtractingWithAbacusScreenStrings = SubtractingWithAbacusScreenStrings(
    instruction = "Coloca el \u00e1baco para mostrar el n\u00famero inicial y resta cada d\u00edgito del sustraendo tocando las cuentas. Completa todos los pasos para finalizar la resta.",
)

val LocalSubtractingWithAbacusScreenStrings = staticCompositionLocalOf { EnSubtractingWithAbacusScreenStrings }

fun subtractingWithAbacusScreenStringsForLanguage(language: String): SubtractingWithAbacusScreenStrings = when (language) {
    "pt-BR" -> PtSubtractingWithAbacusScreenStrings
    "es-ES" -> EsSubtractingWithAbacusScreenStrings
    else -> EnSubtractingWithAbacusScreenStrings
}
