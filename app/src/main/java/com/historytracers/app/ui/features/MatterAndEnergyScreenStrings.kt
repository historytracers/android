// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MatterAndEnergyScreenStrings(
    val title: String,
)

val EnMatterAndEnergyScreenStrings = MatterAndEnergyScreenStrings(
    title = "Matter and Energy",
)

val PtMatterAndEnergyScreenStrings = MatterAndEnergyScreenStrings(
    title = "Mat\u00e9ria e Energia",
)

val EsMatterAndEnergyScreenStrings = MatterAndEnergyScreenStrings(
    title = "Materia y Energ\u00eda",
)

val LocalMatterAndEnergyScreenStrings = staticCompositionLocalOf { EnMatterAndEnergyScreenStrings }

fun matterAndEnergyScreenStringsForLanguage(language: String): MatterAndEnergyScreenStrings = when (language) {
    "pt-BR" -> PtMatterAndEnergyScreenStrings
    "es-ES" -> EsMatterAndEnergyScreenStrings
    else -> EnMatterAndEnergyScreenStrings
}
