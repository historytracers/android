// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.data

/**
 * Hubs whose scroll position is saved on this phone, so returning from a class shows the button
 * the user tapped even when the app was restarted inside the class. A new hub is added here and
 * takes its state from `rememberHubScrollStates` in `AppNavigation.kt`. The other hubs (First
 * Steps, Workout, Abacus, ...) have their own keys in [UserPreferences].
 */
enum class HubScroll(internal val preferenceName: String) {
    INDEX("index_scroll"),
    LANGUAGE_IS_CONTINUOUS("language_is_continuous_scroll"),
    FILLING_SPACES("filling_spaces_scroll"),
    PHYSICS("physics_scroll"),
    CHEMISTRY("chemistry_scroll"),
    HUMAN_HISTORY("human_history_scroll"),
    LITERATURE_AND_FACTS("literature_and_facts_scroll"),
    SCIENTIFIC_METHOD("scientific_method_scroll"),
    LONG_DIVISION("long_division_scroll"),
    MEASURING("measuring_scroll"),
    RETURNING("returning_scroll"),
    RUNNING_AND_GROWING("running_and_growing_scroll"),
    I_AM_NOT_LIKE_YOU("i_am_not_like_you_scroll")
}
