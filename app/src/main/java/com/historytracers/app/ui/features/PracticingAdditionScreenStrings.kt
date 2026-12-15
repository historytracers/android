// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class PracticingAdditionScreenStrings(
    val title: String,
    val instruction: String,
)

val EnPracticingAdditionScreenStrings = PracticingAdditionScreenStrings(
    title = "Practicing Addition",
    instruction = "Set the value shown in each step by tapping the beads on the abacus. Complete all steps to finish the exercise.",
)

val PtPracticingAdditionScreenStrings = PracticingAdditionScreenStrings(
    title = "Praticando Adi\u00e7\u00e3o",
    instruction = "Defina o valor mostrado em cada passo tocando nas contas do \u00e1baco. Complete todos os passos para finalizar o exerc\u00edcio.",
)

val EsPracticingAdditionScreenStrings = PracticingAdditionScreenStrings(
    title = "Practicando Suma",
    instruction = "Establece el valor mostrado en cada paso tocando las cuentas del \u00e1baco. Completa todos los pasos para finalizar el ejercicio.",
)

val LocalPracticingAdditionScreenStrings = staticCompositionLocalOf { EnPracticingAdditionScreenStrings }

fun practicingAdditionScreenStringsForLanguage(language: String): PracticingAdditionScreenStrings = when (language) {
    "pt-BR" -> PtPracticingAdditionScreenStrings
    "es-ES" -> EsPracticingAdditionScreenStrings
    else -> EnPracticingAdditionScreenStrings
}
