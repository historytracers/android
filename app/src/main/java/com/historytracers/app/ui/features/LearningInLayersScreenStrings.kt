// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class LearningInLayersScreenStrings(
    val title: String,
)

val EnLearningInLayersScreenStrings = LearningInLayersScreenStrings(
    title = "Learning in Layers",
)

val PtLearningInLayersScreenStrings = LearningInLayersScreenStrings(
    title = "Aprendendo em camadas",
)

val EsLearningInLayersScreenStrings = LearningInLayersScreenStrings(
    title = "Aprendiendo en capas",
)

val LocalLearningInLayersScreenStrings = staticCompositionLocalOf { EnLearningInLayersScreenStrings }

fun learningInLayersScreenStringsForLanguage(language: String): LearningInLayersScreenStrings = when (language) {
    "pt-BR" -> PtLearningInLayersScreenStrings
    "es-ES" -> EsLearningInLayersScreenStrings
    else -> EnLearningInLayersScreenStrings
}
