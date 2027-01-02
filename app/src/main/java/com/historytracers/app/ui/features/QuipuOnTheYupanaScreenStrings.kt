// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class QuipuOnTheYupanaScreenStrings(
    val title: String,
    val heading: String,
    val intro: String,
    val instructions: String,
    val levelLabel: String,
    val newNumber: String,
    val nextLevel: String,
    val orderUnits: String,
    val orderTens: String,
    val orderHundreds: String,
    val orderThousands: String,
    val msgStart: String,
    val msgReading: String,
    val msgLevelComplete: String,
    val msgAllLevels: String,
    val msgOverflow: String,
)

val EnQuipuOnTheYupanaScreenStrings = QuipuOnTheYupanaScreenStrings(
    title = "Quipu on the Yupana",
    heading = "Read and Set the Number",
    intro = "Read the number on the quipu and write it on the Yupana, as the Inca counters did long ago.",
    instructions = "- Count the knots on the highlighted string.\n- On the Yupana, use the bottom row for the units, the next row for the tens, and the row above for the hundreds.\n- Tap a square to add a mark. Tap it again to remove it.\n\nA row with no marks is worth zero.",
    levelLabel = "Level",
    newNumber = "New number",
    nextLevel = "Next level",
    orderUnits = "Units",
    orderTens = "Tens",
    orderHundreds = "Hundreds",
    orderThousands = "Thousands",
    msgStart = "Read the highlighted string and write its number on the Yupana.",
    msgReading = "Keep going: write the number of the highlighted string.",
    msgLevelComplete = "\uD83C\uDF89 Level complete! Tap Next level to continue or New number to redo this level.",
    msgAllLevels = "\uD83C\uDF89\uD83C\uDFC6 All levels complete! \uD83C\uDFC6\uD83C\uDF89 You read every quipu! Tap Next level to start again at level 1 or New number to redo this level.",
    msgOverflow = "\u26a0\ufe0f Too many! The %s row cannot hold more than 9. Remove some marks and try again.",
)

val PtQuipuOnTheYupanaScreenStrings = QuipuOnTheYupanaScreenStrings(
    title = "Quipu na Yupana",
    heading = "Leia e Represente o N\u00famero",
    intro = "Leia o n\u00famero do quipu e escreva-o na Yupana, como faziam os antigos contadores incas.",
    instructions = "- Conte os n\u00f3s do cord\u00e3o destacado.\n- Na Yupana, use a linha de baixo para as unidades, a seguinte para as dezenas e a de cima para as centenas.\n- Toque em um quadrado para colocar uma marca. Toque de novo para tir\u00e1-la.\n\nUma linha sem marcas vale zero.",
    levelLabel = "N\u00edvel",
    newNumber = "Novo n\u00famero",
    nextLevel = "Pr\u00f3ximo n\u00edvel",
    orderUnits = "Unidades",
    orderTens = "Dezenas",
    orderHundreds = "Centenas",
    orderThousands = "Milhares",
    msgStart = "Leia o cord\u00e3o destacado e escreva o n\u00famero dele na Yupana.",
    msgReading = "Continue: escreva o n\u00famero do cord\u00e3o destacado.",
    msgLevelComplete = "\uD83C\uDF89 N\u00edvel conclu\u00eddo! Toque em Pr\u00f3ximo n\u00edvel para continuar ou em Novo n\u00famero para refazer este n\u00edvel.",
    msgAllLevels = "\uD83C\uDF89\uD83C\uDFC6 Todos os n\u00edveis conclu\u00eddos! \uD83C\uDFC6\uD83C\uDF89 Voc\u00ea leu todos os quipus! Toque em Pr\u00f3ximo n\u00edvel para come\u00e7ar de novo no n\u00edvel 1 ou em Novo n\u00famero para refazer este n\u00edvel.",
    msgOverflow = "\u26a0\ufe0f Passou do limite! A linha de %s n\u00e3o pode ter mais de 9. Tire algumas marcas e tente de novo.",
)

val EsQuipuOnTheYupanaScreenStrings = QuipuOnTheYupanaScreenStrings(
    title = "Quipu en la Yupana",
    heading = "Lee y Representa el N\u00famero",
    intro = "Lee el n\u00famero del quipu y escr\u00edbelo en la Yupana, como hac\u00edan los antiguos contadores incas.",
    instructions = "- Cuenta los nudos de la cuerda resaltada.\n- En la Yupana, usa la fila de abajo para las unidades, la siguiente para las decenas y la de arriba para las centenas.\n- Toca un cuadrado para poner una marca. T\u00f3calo de nuevo para quitarla.\n\nUna fila sin marcas vale cero.",
    levelLabel = "Nivel",
    newNumber = "Nuevo n\u00famero",
    nextLevel = "Siguiente nivel",
    orderUnits = "Unidades",
    orderTens = "Decenas",
    orderHundreds = "Centenas",
    orderThousands = "Millares",
    msgStart = "Lee la cuerda resaltada y escribe su n\u00famero en la Yupana.",
    msgReading = "Contin\u00faa: escribe el n\u00famero de la cuerda resaltada.",
    msgLevelComplete = "\uD83C\uDF89 \u00a1Nivel completado! Toca Siguiente nivel para continuar o Nuevo n\u00famero para repetir este nivel.",
    msgAllLevels = "\uD83C\uDF89\uD83C\uDFC6 \u00a1Todos los niveles completados! \uD83C\uDFC6\uD83C\uDF89 \u00a1Le\u00edste todos los quipus! Toca Siguiente nivel para empezar de nuevo en el nivel 1 o Nuevo n\u00famero para repetir este nivel.",
    msgOverflow = "\u26a0\ufe0f \u00a1Te pasaste! La fila de %s no puede tener m\u00e1s de 9. Quita algunas marcas e int\u00e9ntalo de nuevo.",
)

val LocalQuipuOnTheYupanaScreenStrings = staticCompositionLocalOf { EnQuipuOnTheYupanaScreenStrings }

fun quipuOnTheYupanaScreenStringsForLanguage(language: String): QuipuOnTheYupanaScreenStrings = when (language) {
    "pt-BR" -> PtQuipuOnTheYupanaScreenStrings
    "es-ES" -> EsQuipuOnTheYupanaScreenStrings
    else -> EnQuipuOnTheYupanaScreenStrings
}
