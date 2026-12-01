// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class ReturningWithAbacusScreenStrings(
    val title: String,
    val play: String,
    val stepStart: String,
    val stepSet25: String,
    val stepTens: String,
    val stepComplement: String,
    val stepDone: String,
    val wrongAnswerMessage: String,
    val scoreDoubledMessage: String,
    val abacusLabel: String,
    val rodTens: String,
    val rodUnits: String,
    val rodAddAction: String,
    val rodRemoveAction: String,
    val rodClearAction: String,
)

val EnReturningWithAbacusScreenStrings = ReturningWithAbacusScreenStrings(
    title = "Returning with Abacus",
    play = "\u25B6 Play",
    stepStart = "Tap Play to start the demonstration.",
    stepSet25 = "\uD83D\uDCCC Set 25: 2 beads in the tens column and 5 in the units column.",
    stepTens = "\u2796 Move one bead back in the tens column. Now the abacus shows 15.",
    stepComplement = "\u2795 In the units column, move 3 beads toward the beam: that is the complement of 7 (10 \u2212 7 = 3). Now the abacus shows 18.",
    stepDone = "\uD83C\uDF89 We reached 18. So 25 \u2212 7 = 18.",
    wrongAnswerMessage = "Not this time. Returning the beads to their original position is the same as subtracting, so the answer is yes.",
    scoreDoubledMessage = "Your score for this screen was doubled because you answered correctly!",
    abacusLabel = "Abacus",
    rodTens = "Tens rod",
    rodUnits = "Units rod",
    rodAddAction = "%s: add one bead",
    rodRemoveAction = "%s: remove one bead",
    rodClearAction = "%s: clear",
)

val PtReturningWithAbacusScreenStrings = ReturningWithAbacusScreenStrings(
    title = "Retornando com \u00c1baco",
    play = "\u25B6 Reproduzir",
    stepStart = "Toque em Reproduzir para come\u00e7ar a demonstra\u00e7\u00e3o.",
    stepSet25 = "\uD83D\uDCCC Coloque 25: 2 contas na coluna das dezenas e 5 na coluna das unidades.",
    stepTens = "\u2796 Mova uma conta para tr\u00e1s na coluna das dezenas. Agora o \u00e1baco mostra 15.",
    stepComplement = "\u2795 Na coluna das unidades, mova 3 contas em dire\u00e7\u00e3o ao travess\u00e3o: esse \u00e9 o complemento de 7 (10 \u2212 7 = 3). Agora o \u00e1baco mostra 18.",
    stepDone = "\uD83C\uDF89 Chegamos a 18. Ent\u00e3o 25 \u2212 7 = 18.",
    wrongAnswerMessage = "N\u00e3o foi desta vez. Devolver as contas \u00e0 posi\u00e7\u00e3o original \u00e9 o mesmo que subtrair, ent\u00e3o a resposta \u00e9 sim.",
    scoreDoubledMessage = "Sua pontua\u00e7\u00e3o nesta tela foi dobrada porque voc\u00ea respondeu corretamente!",
    abacusLabel = "\u00c1baco",
    rodTens = "Coluna das dezenas",
    rodUnits = "Coluna das unidades",
    rodAddAction = "%s: adicionar uma conta",
    rodRemoveAction = "%s: remover uma conta",
    rodClearAction = "%s: limpar",
)

val EsReturningWithAbacusScreenStrings = ReturningWithAbacusScreenStrings(
    title = "Regresando con \u00c1baco",
    play = "\u25B6 Reproducir",
    stepStart = "Toca Reproducir para comenzar la demostraci\u00f3n.",
    stepSet25 = "\uD83D\uDCCC Coloca 25: 2 cuentas en la columna de las decenas y 5 en la columna de las unidades.",
    stepTens = "\u2796 Mueve una cuenta hacia atr\u00e1s en la columna de las decenas. Ahora el \u00e1baco muestra 15.",
    stepComplement = "\u2795 En la columna de las unidades, mueve 3 cuentas hacia el travesa\u00f1o: ese es el complemento de 7 (10 \u2212 7 = 3). Ahora el \u00e1baco muestra 18.",
    stepDone = "\uD83C\uDF89 Llegamos a 18. Entonces 25 \u2212 7 = 18.",
    wrongAnswerMessage = "No fue esta vez. Devolver las cuentas a su posici\u00f3n original es lo mismo que restar, as\u00ed que la respuesta es s\u00ed.",
    scoreDoubledMessage = "\u00a1Tu puntuaci\u00f3n en esta pantalla se duplic\u00f3 porque respondiste correctamente!",
    abacusLabel = "\u00c1baco",
    rodTens = "Columna de las decenas",
    rodUnits = "Columna de las unidades",
    rodAddAction = "%s: a\u00f1adir una cuenta",
    rodRemoveAction = "%s: quitar una cuenta",
    rodClearAction = "%s: limpiar",
)

val LocalReturningWithAbacusScreenStrings = staticCompositionLocalOf { EnReturningWithAbacusScreenStrings }

fun returningWithAbacusScreenStringsForLanguage(language: String): ReturningWithAbacusScreenStrings = when (language) {
    "pt-BR" -> PtReturningWithAbacusScreenStrings
    "es-ES" -> EsReturningWithAbacusScreenStrings
    else -> EnReturningWithAbacusScreenStrings
}
