// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MeasuringOneDirectionScreenStrings(
    val title: String,
    val labelA: String,
    val labelB: String,
    val labelC: String,
    val stringsEqual: String,
    val stringsSameLength: String,
    val stringsSameColor: String,
    val stringsDifferent: String,
)

val EnMeasuringOneDirectionScreenStrings = MeasuringOneDirectionScreenStrings(
    title = "Measuring in One Direction",
    labelA = "A",
    labelB = "B",
    labelC = "C",
    stringsEqual = "%1\$s and %2\$s are equal: same length and same color!",
    stringsSameLength = "%1\$s and %2\$s: same length, but different colors.",
    stringsSameColor = "%1\$s and %2\$s: same color, but different lengths.",
    stringsDifferent = "%1\$s and %2\$s: different length and different color.",
)

val PtMeasuringOneDirectionScreenStrings = MeasuringOneDirectionScreenStrings(
    title = "Medindo em uma direção",
    labelA = "A",
    labelB = "B",
    labelC = "C",
    stringsEqual = "%1\$s e %2\$s são iguais: mesmo comprimento e mesma cor!",
    stringsSameLength = "%1\$s e %2\$s: mesmo comprimento, mas cores diferentes.",
    stringsSameColor = "%1\$s e %2\$s: mesma cor, mas comprimentos diferentes.",
    stringsDifferent = "%1\$s e %2\$s: comprimento e cor diferentes.",
)

val EsMeasuringOneDirectionScreenStrings = MeasuringOneDirectionScreenStrings(
    title = "Midiendo en una dirección",
    labelA = "A",
    labelB = "B",
    labelC = "C",
    stringsEqual = "%1\$s y %2\$s son iguales: ¡misma longitud y mismo color!",
    stringsSameLength = "%1\$s y %2\$s: misma longitud, pero colores diferentes.",
    stringsSameColor = "%1\$s y %2\$s: mismo color, pero longitudes diferentes.",
    stringsDifferent = "%1\$s y %2\$s: longitud y color diferentes.",
)

val LocalMeasuringOneDirectionScreenStrings = staticCompositionLocalOf { EnMeasuringOneDirectionScreenStrings }

fun measuringOneDirectionScreenStringsForLanguage(language: String): MeasuringOneDirectionScreenStrings = when (language) {
    "pt-BR" -> PtMeasuringOneDirectionScreenStrings
    "es-ES" -> EsMeasuringOneDirectionScreenStrings
    else -> EnMeasuringOneDirectionScreenStrings
}
