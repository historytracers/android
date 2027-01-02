// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MeasuringOneDirectionScreenStrings(
    val title: String,
    val labelA: String,
    val labelB: String,
    val labelC: String,
    val stringsEqual: String,
    val stringsDifferent: String,
)

val EnMeasuringOneDirectionScreenStrings = MeasuringOneDirectionScreenStrings(
    title = "Measuring in One Direction",
    labelA = "A",
    labelB = "B",
    labelC = "C",
    stringsEqual = "%1\$s and %2\$s are equal.",
    stringsDifferent = "%1\$s and %2\$s are different.",
)

val PtMeasuringOneDirectionScreenStrings = MeasuringOneDirectionScreenStrings(
    title = "Medindo em uma direção",
    labelA = "A",
    labelB = "B",
    labelC = "C",
    stringsEqual = "%1\$s e %2\$s são iguais.",
    stringsDifferent = "%1\$s e %2\$s são diferentes.",
)

val EsMeasuringOneDirectionScreenStrings = MeasuringOneDirectionScreenStrings(
    title = "Midiendo en una dirección",
    labelA = "A",
    labelB = "B",
    labelC = "C",
    stringsEqual = "%1\$s y %2\$s son iguales.",
    stringsDifferent = "%1\$s y %2\$s son diferentes.",
)

val LocalMeasuringOneDirectionScreenStrings = staticCompositionLocalOf { EnMeasuringOneDirectionScreenStrings }

fun measuringOneDirectionScreenStringsForLanguage(language: String): MeasuringOneDirectionScreenStrings = when (language) {
    "pt-BR" -> PtMeasuringOneDirectionScreenStrings
    "es-ES" -> EsMeasuringOneDirectionScreenStrings
    else -> EnMeasuringOneDirectionScreenStrings
}
