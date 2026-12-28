// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import com.historytracers.app.ui.components.topBarIconButtonSize
import com.historytracers.app.ui.components.ScreenBackButton
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.DirectionsWalk
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.historytracers.app.ui.components.HubPreviousButton
import com.historytracers.app.R
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.AutoSizeTitleText
import com.historytracers.app.ui.features.hubTitleStringsForLanguage
import com.historytracers.app.ui.features.miscStringsForLanguage
import com.historytracers.app.ui.features.subjectsScreenStringsForLanguage
import com.historytracers.app.ui.features.yupanaSharedStringsForLanguage
import com.historytracers.app.ui.theme.ButtonYellow
import com.historytracers.app.ui.theme.ButtonYellowDark
import com.historytracers.app.ui.theme.OnButtonYellow
import kotlinx.coroutines.launch

private val whoAmISectionIds = listOf(
    "i_dont_know", "learning_in_shells", "how_do_i_learn", "sun_tzu_and_learning"
)

private val firstStepsSectionIds = listOf(
    "my_hands", "first_hands",
    "counting_with_bones", "first_voice", "my_body", "drawing", "numbers", "the_zero", "sequence_game",
    "family_part1", "sequence_game_families", "building", "natural_families_part2",
    "sequence_game_orders", "going_to_infinity", "limits_min_max", "where_are_they"
)

private val iAmNotLikeYouSectionIds = listOf(
    "to_be_or_not_to_be", "totally_equal", "equality_in_history_metate",
    "equality_in_history", "equal_same_group_or_different"
)

private val workoutSectionIds = listOf(
    "exercising_hands", "exercising_feet_and_hands", "exercising_addition",
    "exercising_multiplication", "exercising_multiplication_l2"
)

private val abacusSectionIds = listOf(
    "adding_with_abacus", "complement_to_ten", "adding_large_numbers", "practicing_addition",
    "multiplication_table", "carrying", "multiplying_with_abacus", "multiplying_with_abacus_l2",
    "multiplying_without_limits", "subtracting_with_abacus", "returning_with_abacus"
)

private val yupanaSectionIds = listOf(
    "moving_in_yupana", "practicing_addition",
    "multiplying_with_yupana", "practicing_multiplication_yupana", "reverse_movements",
    "practicing_subtraction_yupana"
)

private val roadToSomewhereSectionIds = listOf(
    "walk_among_numbers", "carrying_in_addition", "order_of_addition", "playing_with_axioms",
    "running_among_numbers", "advancing_and_complementing", "carry_or_not_carry", "sun_tzu_addition",
    "practicing_addition", "practicing_addition_typed", "practicing_addition_chosen"
)

private val whereAreWeFromSectionIds = listOf(
    "shared_origin", "matter_energy", "everything_together", "sharing_with_whom", "the_same_result", "half_piece",
    "odd_or_even", "odd_or_even_game", "expanding", "grouping_threes"
)

private val anotherWayToCountSectionIds = listOf(
    "quipus", "practicing_with_quipus", "hands_on_yupana", "large_numbers", "quipu_on_the_yupana", "mesoamerican_symbols", "overcoming_limits", "building_like_a_mesoamerican", "mesoamerican_orders", "text_or_number", "missing_numbers", "i_prefer_this", "etruscan_roman_tens", "building_like_etruscan_romans", "hundreds_and_thousands", "i_represent_you", "calculi",
    "soroban_writing", "suanpan_writing", "schyoty_writing", "large_numbers_writing", "abacus_history"
)

private val runningAndGrowingSectionIds = listOf(
    "adding_the_same_number", "the_result_is", "inversion"
)

private val aroundTheWorldSectionIds = listOf(
    "around_the_world"
)

private val aroundTheWorldAdditionSectionIds = listOf(
    "around_the_world_addition"
)

private val returningSectionIds = listOf(
    "walking_backwards", "complement_and_subtraction", "sun_tzu_subtraction", "practicing_subtraction",
    "practicing_subtraction_typed", "practicing_subtraction_chosen"
)

private val measuringSectionIds = listOf(
    "bigger_or_smaller", "greater_or_smaller_game", "measuring_one_direction",
    "measuring_two_directions"
)

private val longDivisionSectionIds = listOf(
    "multiplication_and_division_relationship", "division_recipe", "extended_division_recipe",
    "division_and_remainder", "writing_the_quotient", "writing_quotient_and_remainder",
    "choosing_dividend_and_divisor"
)

private val multiplicationTableSectionIds = listOf(
    "what_is_it", "the_same_result", "equal_sides", "double_values", "triple_values",
    "multiplying_with_groups", "first_square_number", "matching_tables_2_4",
    "my_body_multiplication_table", "multiplying_with_flowers", "matching_tables",
    "weeks_of_life", "matching_tables_6_7", "multiplying_with_groups_level2", "my_first_cube",
    "matching_tables_2_4_8", "the_last", "matching_tables_3_9",
    "complete_the_multiplication_table", "practicing_multiplication_by_one_digit_numbers",
    "practicing_multiplication_with_typed_values", "practicing_multiplication_with_chosen_numbers"
)

// Hubs flagged as "new" (sun badge in the top-right corner until first accessed).
// When a new, fully functional hub button is added to this screen, insert its id
// here so isNewHub flags it; the badge hides once the user taps it (persisted via
// UserPreferences.markNewHubSeen).
private val newHubIds = setOf("who_am_i", "another_way_to_count", "around_the_world", "measuring", "around_the_world_addition", "long_division", "multiplication_table")

private fun isNewHub(hubId: String, seenNewHubs: Set<String>): Boolean =
    hubId in newHubIds && hubId !in seenNewHubs

@Composable
private fun BoxScope.NewHubSunBadge() {
    Icon(
        Icons.Filled.WbSunny,
        contentDescription = null,
        modifier = Modifier
            .align(Alignment.TopEnd)
            // Narrower than the button's 24 dp end padding, so it never covers the label.
            .padding(top = 2.dp)
            .size(22.dp),
        tint = Color(0xFFFFA000)
    )
}

@Composable
fun IndexScreen(
    scrollState: ScrollState = rememberScrollState(),
    onNavigateBack: () -> Unit = {},
    onNavigateToWhoAmI: () -> Unit = {},
    onNavigateToFirstSteps: () -> Unit = {},
    onNavigateToIAmNotLikeYou: () -> Unit = {},
    onNavigateToWorkout: () -> Unit = {},
    onNavigateToAbacus: () -> Unit = {},
    onNavigateToYupana: () -> Unit = {},
    onNavigateToRoadToSomewhere: () -> Unit = {},
    onNavigateToAroundTheWorldAddition: () -> Unit = {},
    onNavigateToRunningAndGrowing: () -> Unit = {},
    onNavigateToMultiplicationTable: () -> Unit = {},
    onNavigateToWhereAreWeFrom: () -> Unit = {},
    onNavigateToAnotherWayToCount: () -> Unit = {},
    onNavigateToAroundTheWorld: () -> Unit = {},
    onNavigateToMeasuring: () -> Unit = {},
    onNavigateToReturning: () -> Unit = {},
    onNavigateToLongDivision: () -> Unit = {}
) {
    val s = LocalUiStrings.current
    val hts = hubTitleStringsForLanguage(LocalAppLanguage.current)
    val ms = miscStringsForLanguage(LocalAppLanguage.current)
    val ys = yupanaSharedStringsForLanguage(LocalAppLanguage.current)
    val ss = subjectsScreenStringsForLanguage(LocalAppLanguage.current)

    val context = LocalContext.current
    val preferences = remember { UserPreferences(context) }
    val completedFirstSteps by preferences.completedFirstStepsSections.collectAsState(initial = emptySet())
    val completedWhoAmI by preferences.completedWhoAmISections.collectAsState(initial = emptySet())
    val completedIAmNotLikeYou by preferences.completedIAmNotLikeYouSections.collectAsState(initial = emptySet())
    val completedWorkout by preferences.completedWorkoutSections.collectAsState(initial = emptySet())
    val completedAbacus by preferences.completedAbacusSections.collectAsState(initial = emptySet())
    val completedYupana by preferences.completedYupanaSections.collectAsState(initial = emptySet())
    val completedRoadToSomewhere by preferences.completedRoadToSomewhereSections.collectAsState(initial = emptySet())
    val completedWhereAreWeFrom by preferences.completedWhereAreWeFromSections.collectAsState(initial = emptySet())
    val completedRunningAndGrowing by preferences.completedRunningAndGrowingSections.collectAsState(initial = emptySet())
    val completedAnotherWayToCount by preferences.completedAnotherWayToCountSections.collectAsState(initial = emptySet())
    val completedAroundTheWorld by preferences.completedAroundTheWorldSections.collectAsState(initial = emptySet())
    val completedAroundTheWorldAddition by preferences.completedAroundTheWorldAdditionSections.collectAsState(initial = emptySet())
    val completedReturning by preferences.completedReturningSections.collectAsState(initial = emptySet())
    val completedMeasuring by preferences.completedMeasuringSections.collectAsState(initial = emptySet())
    val completedLongDivision by preferences.completedLongDivisionSections.collectAsState(initial = emptySet())
    val completedMultiplicationTable by preferences.completedMultiplicationTableSections.collectAsState(initial = emptySet())
    val seenNewHubs by preferences.seenNewHubs.collectAsState(initial = emptySet())
    val scope = rememberCoroutineScope()

    val firstStepsDone = firstStepsSectionIds.all { it in completedFirstSteps }
    val whoAmIDone = whoAmISectionIds.all { it in completedWhoAmI }
    val iAmNotLikeYouDone = iAmNotLikeYouSectionIds.all { it in completedIAmNotLikeYou }
    val workoutDone = workoutSectionIds.all { it in completedWorkout }
    val abacusDone = abacusSectionIds.all { it in completedAbacus }
    val yupanaDone = yupanaSectionIds.all { it in completedYupana }
    val roadToSomewhereDone = roadToSomewhereSectionIds.all { it in completedRoadToSomewhere }
    val whereAreWeFromDone = whereAreWeFromSectionIds.all { it in completedWhereAreWeFrom }
    val runningAndGrowingDone = runningAndGrowingSectionIds.all { it in completedRunningAndGrowing }
    val anotherWayToCountDone = anotherWayToCountSectionIds.all { it in completedAnotherWayToCount }
    val aroundTheWorldDone = aroundTheWorldSectionIds.all { it in completedAroundTheWorld }
    val aroundTheWorldAdditionDone = aroundTheWorldAdditionSectionIds.all { it in completedAroundTheWorldAddition }
    val returningDone = returningSectionIds.all { it in completedReturning }
    val measuringDone = measuringSectionIds.all { it in completedMeasuring }
    val longDivisionDone = longDivisionSectionIds.all { it in completedLongDivision }
    val multiplicationTableDone = multiplicationTableSectionIds.all { it in completedMultiplicationTable }

    val whoAmINew = isNewHub("who_am_i", seenNewHubs)
    val firstStepsNew = isNewHub("first_steps", seenNewHubs)
    val iAmNotLikeYouNew = isNewHub("i_am_not_like_you", seenNewHubs)
    val workoutNew = isNewHub("workout", seenNewHubs)
    val yupanaNew = isNewHub("yupana", seenNewHubs)
    val abacusNew = isNewHub("abacus", seenNewHubs)
    val anotherWayToCountNew = isNewHub("another_way_to_count", seenNewHubs)
    val aroundTheWorldNew = isNewHub("around_the_world", seenNewHubs)
    val aroundTheWorldAdditionNew = isNewHub("around_the_world_addition", seenNewHubs)
    val measuringNew = isNewHub("measuring", seenNewHubs)
    val longDivisionNew = isNewHub("long_division", seenNewHubs)
    val multiplicationTableNew = isNewHub("multiplication_table", seenNewHubs)

    var showResetMenu by remember { mutableStateOf(false) }
    var showResetDialog by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 64.dp)
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(modifier = Modifier.padding(horizontal = 32.dp)) {
                FilledTonalButton(
                    onClick = {
                        if (whoAmINew) scope.launch { preferences.markNewHubSeen("who_am_i") }
                        onNavigateToWhoAmI()
                    },
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = if (whoAmINew) ButtonYellow else if (whoAmIDone) ButtonYellowDark else ButtonYellow,
                        contentColor = OnButtonYellow
                    )
                ) {
                    Text(
                        text = "\uD83E\uDD14",
                        fontSize = 28.sp
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = hts.whoAmI,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                if (whoAmINew) NewHubSunBadge()
            }

            Spacer(Modifier.height(16.dp))

            Box(modifier = Modifier.padding(horizontal = 32.dp)) {
                FilledTonalButton(
                    onClick = {
                        if (firstStepsNew) scope.launch { preferences.markNewHubSeen("first_steps") }
                        onNavigateToFirstSteps()
                    },
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = if (firstStepsNew) ButtonYellow else if (firstStepsDone) ButtonYellowDark else ButtonYellow,
                        contentColor = OnButtonYellow
                    )
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.DirectionsWalk,
                        contentDescription = null,
                        modifier = Modifier.size(32.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = hts.firstSteps,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                if (firstStepsNew) NewHubSunBadge()
            }

            Spacer(Modifier.height(16.dp))

            Box(modifier = Modifier.padding(horizontal = 32.dp)) {
                FilledTonalButton(
                    onClick = {
                        if (anotherWayToCountNew) scope.launch { preferences.markNewHubSeen("another_way_to_count") }
                        onNavigateToAnotherWayToCount()
                    },
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = if (anotherWayToCountNew) ButtonYellow else if (anotherWayToCountDone) ButtonYellowDark else ButtonYellow,
                        contentColor = OnButtonYellow
                    )
                ) {
                    Icon(
                        painterResource(R.drawable.ic_maya_thirteen),
                        contentDescription = null,
                        modifier = Modifier.size(32.dp),
                        tint = Color.Unspecified
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = hts.anotherWayToCount,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                if (anotherWayToCountNew) NewHubSunBadge()
            }

            Spacer(Modifier.height(16.dp))

            Box(modifier = Modifier.padding(horizontal = 32.dp)) {
                FilledTonalButton(
                    onClick = {
                        if (iAmNotLikeYouNew) scope.launch { preferences.markNewHubSeen("i_am_not_like_you") }
                        onNavigateToIAmNotLikeYou()
                    },
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = if (iAmNotLikeYouNew) ButtonYellow else if (iAmNotLikeYouDone) ButtonYellowDark else ButtonYellow,
                        contentColor = OnButtonYellow
                    )
                ) {
                    Icon(
                        painterResource(R.drawable.ic_square_circle),
                        contentDescription = null,
                        modifier = Modifier.size(32.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = hts.iAmNotLikeYou,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                if (iAmNotLikeYouNew) NewHubSunBadge()
            }

            Spacer(Modifier.height(16.dp))

            Box(modifier = Modifier.padding(horizontal = 32.dp)) {
                FilledTonalButton(
                    onClick = {
                        if (aroundTheWorldNew) scope.launch { preferences.markNewHubSeen("around_the_world") }
                        onNavigateToAroundTheWorld()
                    },
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = if (aroundTheWorldNew) ButtonYellow else if (aroundTheWorldDone) ButtonYellowDark else ButtonYellow,
                        contentColor = OnButtonYellow
                    )
                ) {
                    Icon(
                        painterResource(R.drawable.ic_world),
                        contentDescription = null,
                        modifier = Modifier.size(32.dp),
                        tint = Color.Unspecified
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = hts.aroundTheWorld,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                if (aroundTheWorldNew) NewHubSunBadge()
            }

            Spacer(Modifier.height(16.dp))

            Box(modifier = Modifier.padding(horizontal = 32.dp)) {
                FilledTonalButton(
                    onClick = {
                        if (measuringNew) scope.launch { preferences.markNewHubSeen("measuring") }
                        onNavigateToMeasuring()
                    },
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = if (measuringNew) ButtonYellow else if (measuringDone) ButtonYellowDark else ButtonYellow,
                        contentColor = OnButtonYellow
                    )
                ) {
                    Icon(
                        painterResource(R.drawable.ic_ruler),
                        contentDescription = null,
                        modifier = Modifier.size(32.dp),
                        tint = Color.Unspecified
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = hts.measuring,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                if (measuringNew) NewHubSunBadge()
            }

            Spacer(Modifier.height(16.dp))

            FilledTonalButton(
                onClick = { onNavigateToRoadToSomewhere() },
                modifier = Modifier.padding(horizontal = 32.dp),
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = if (roadToSomewhereDone) ButtonYellowDark else ButtonYellow,
                    contentColor = OnButtonYellow
                )
            ) {
                Icon(
                    painterResource(R.drawable.ic_road),
                    contentDescription = null,
                    modifier = Modifier.size(32.dp),
                    tint = Color.Unspecified
                )
                Spacer(Modifier.width(12.dp))
                Text(
                    text = hts.aRoadToSomewhere,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(16.dp))

            Box(modifier = Modifier.padding(horizontal = 32.dp)) {
                FilledTonalButton(
                    onClick = {
                        if (aroundTheWorldAdditionNew) scope.launch { preferences.markNewHubSeen("around_the_world_addition") }
                        onNavigateToAroundTheWorldAddition()
                    },
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = if (aroundTheWorldAdditionNew) ButtonYellow else if (aroundTheWorldAdditionDone) ButtonYellowDark else ButtonYellow,
                        contentColor = OnButtonYellow
                    )
                ) {
                    Icon(
                        painterResource(R.drawable.ic_world),
                        contentDescription = null,
                        modifier = Modifier.size(32.dp),
                        tint = Color.Unspecified
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = hts.aroundTheWorldAddition,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                if (aroundTheWorldAdditionNew) NewHubSunBadge()
            }

            Spacer(Modifier.height(16.dp))

            FilledTonalButton(
                onClick = { onNavigateToRunningAndGrowing() },
                modifier = Modifier.padding(horizontal = 32.dp),
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = if (runningAndGrowingDone) ButtonYellowDark else ButtonYellow,
                    contentColor = OnButtonYellow
                )
            ) {
                Icon(
                    painterResource(R.drawable.ic_rabbit),
                    contentDescription = null,
                    modifier = Modifier.size(32.dp),
                    tint = Color.Unspecified
                )
                Spacer(Modifier.width(12.dp))
                Text(
                    text = hts.runningAndGrowing,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(16.dp))

            Box(modifier = Modifier.padding(horizontal = 32.dp)) {
                FilledTonalButton(
                    onClick = {
                        if (multiplicationTableNew) scope.launch { preferences.markNewHubSeen("multiplication_table") }
                        onNavigateToMultiplicationTable()
                    },
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = if (multiplicationTableNew) ButtonYellow else if (multiplicationTableDone) ButtonYellowDark else ButtonYellow,
                        contentColor = OnButtonYellow
                    )
                ) {
                    Text(
                        text = "\u00D7",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = ms.multiplicationTable,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                if (multiplicationTableNew) NewHubSunBadge()
            }

            Spacer(Modifier.height(16.dp))

            FilledTonalButton(
                onClick = { onNavigateToWhereAreWeFrom() },
                modifier = Modifier.padding(horizontal = 32.dp),
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = if (whereAreWeFromDone) ButtonYellowDark else ButtonYellow,
                    contentColor = OnButtonYellow
                )
            ) {
                Icon(
                    painterResource(R.drawable.ic_galaxy),
                    contentDescription = null,
                    modifier = Modifier.size(32.dp),
                    tint = Color.Unspecified
                )
                Spacer(Modifier.width(12.dp))
                Text(
                    text = hts.whereAreWeFrom,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(16.dp))

            FilledTonalButton(
                onClick = { onNavigateToReturning() },
                modifier = Modifier.padding(horizontal = 32.dp),
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = if (returningDone) ButtonYellowDark else ButtonYellow,
                    contentColor = OnButtonYellow
                )
            ) {
                Icon(
                    painterResource(R.drawable.ic_turn_left),
                    contentDescription = null,
                    modifier = Modifier.size(32.dp),
                    tint = Color.Unspecified
                )
                Spacer(Modifier.width(12.dp))
                Text(
                    text = hts.returning,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(16.dp))

            Box(modifier = Modifier.padding(horizontal = 32.dp)) {
                FilledTonalButton(
                    onClick = {
                        if (longDivisionNew) scope.launch { preferences.markNewHubSeen("long_division") }
                        onNavigateToLongDivision()
                    },
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = if (longDivisionNew) ButtonYellow else if (longDivisionDone) ButtonYellowDark else ButtonYellow,
                        contentColor = OnButtonYellow
                    )
                ) {
                    Text(
                        text = "\u00F7",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "\u2212",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "+",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = hts.longDivision,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                if (longDivisionNew) NewHubSunBadge()
            }

            Spacer(Modifier.height(16.dp))

            Box(modifier = Modifier.padding(horizontal = 32.dp)) {
                FilledTonalButton(
                    onClick = {
                        if (workoutNew) scope.launch { preferences.markNewHubSeen("workout") }
                        onNavigateToWorkout()
                    },
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = if (workoutNew) ButtonYellow else if (workoutDone) ButtonYellowDark else ButtonYellow,
                        contentColor = OnButtonYellow
                    )
                ) {
                    Icon(
                        Icons.Default.FitnessCenter,
                        contentDescription = null,
                        modifier = Modifier.size(32.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = hts.workout,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                if (workoutNew) NewHubSunBadge()
            }

            Spacer(Modifier.height(16.dp))

            Box(modifier = Modifier.padding(horizontal = 32.dp)) {
                FilledTonalButton(
                    onClick = {
                        if (yupanaNew) scope.launch { preferences.markNewHubSeen("yupana") }
                        onNavigateToYupana()
                    },
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = if (yupanaNew) ButtonYellow else if (yupanaDone) ButtonYellowDark else ButtonYellow,
                        contentColor = OnButtonYellow
                    )
                ) {
                    Icon(
                        painterResource(R.drawable.ic_yupana),
                        contentDescription = null,
                        modifier = Modifier.size(32.dp),
                        tint = Color.Unspecified
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = ys.yupana,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                if (yupanaNew) NewHubSunBadge()
            }

            Spacer(Modifier.height(16.dp))

            Box(modifier = Modifier.padding(horizontal = 32.dp)) {
                FilledTonalButton(
                    onClick = {
                        if (abacusNew) scope.launch { preferences.markNewHubSeen("abacus") }
                        onNavigateToAbacus()
                    },
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = if (abacusNew) ButtonYellow else if (abacusDone) ButtonYellowDark else ButtonYellow,
                        contentColor = OnButtonYellow
                    )
                ) {
                    Icon(
                        Icons.Default.Calculate,
                        contentDescription = null,
                        modifier = Modifier.size(32.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = hts.abacus,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                if (abacusNew) NewHubSunBadge()
            }

            Spacer(Modifier.height(32.dp))

            // Returns to the parent screen, up to the Knowledge (subject home) screen.
            HubPreviousButton(onClick = onNavigateBack)
        }

        Surface(
            tonalElevation = 3.dp,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ScreenBackButton(onClick = onNavigateBack)
                AutoSizeTitleText(
                    text = ss.fundamentalsTagline,
                    modifier = Modifier.padding(start = 8.dp).weight(1f)
                )
                Box {
                    IconButton(
                        onClick = { showResetMenu = true },
                        modifier = Modifier.size(topBarIconButtonSize())
                    ) {
                        Icon(
                            Icons.Default.MoreVert,
                            contentDescription = s.common.menu,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    DropdownMenu(
                        expanded = showResetMenu,
                        onDismissRequest = { showResetMenu = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text(s.common.resetClasses) },
                            onClick = {
                                showResetMenu = false
                                showResetDialog = true
                            }
                        )
                    }
                }
            }
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text(s.common.resetClasses) },
            text = { Text(s.common.resetClassesMessage) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showResetDialog = false
                        scope.launch { preferences.resetAllClasses() }
                    }
                ) {
                    Text(s.common.ok)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text(s.common.cancel)
                }
            }
        )
    }
}
