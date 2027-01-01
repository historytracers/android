// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import com.historytracers.app.ui.components.ScreenBackButton
import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.R
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.AutoSizeTitleText
import com.historytracers.app.ui.components.HubPreviousButton
import com.historytracers.app.ui.components.HubSymbol
import com.historytracers.app.ui.features.carryingInAdditionScreenStringsForLanguage
import com.historytracers.app.ui.features.countingWithBonesScreenStringsForLanguage
import com.historytracers.app.ui.features.expandingScreenStringsForLanguage
import com.historytracers.app.ui.features.latestAdditionScreenStringsForLanguage
import com.historytracers.app.ui.features.matterAndEnergyScreenStringsForLanguage
import com.historytracers.app.ui.features.runningAmongNumbersScreenStringsForLanguage
import com.historytracers.app.ui.features.sharedOriginScreenStringsForLanguage
import com.historytracers.app.ui.features.sharingWithWhomScreenStringsForLanguage
import com.historytracers.app.ui.features.universeExpansionScreenStringsForLanguage
import com.historytracers.app.ui.features.newFrontiersScreenStringsForLanguage
import com.historytracers.app.ui.features.fillingSpacesScreenStringsForLanguage
import com.historytracers.app.ui.features.greaterOrSmallerRealScreenStringsForLanguage
import com.historytracers.app.ui.features.myNameIsScreenStringsForLanguage
import com.historytracers.app.ui.features.myNicknameIsScreenStringsForLanguage
import com.historytracers.app.ui.features.sequenceGameDecimalOrderScreenStringsForLanguage
import com.historytracers.app.ui.theme.ButtonYellow
import com.historytracers.app.ui.theme.ButtonYellowDark
import com.historytracers.app.ui.theme.OnButtonYellow

private data class LatestAdditionEntry(
    val sectionId: String,
    val label: String,
    val icon: @Composable () -> Unit,
    val isCompleted: () -> Boolean,
    val onNavigate: () -> Unit
)

@Composable
fun LatestAdditionScreen(
    scrollState: ScrollState = rememberScrollState(),
    onNavigateBack: () -> Unit = {},
    onNavigateToWhatIsIt: () -> Unit = {},
    onNavigateToMultiplicationTableZero: () -> Unit = {},
    onNavigateToDivisionAndRemainder: () -> Unit = {},
    onNavigateToWritingTheQuotient: () -> Unit = {},
    onNavigateToPlayingWithAxioms: () -> Unit = {},
    onNavigateToCarryingInAdditionIntro: () -> Unit = {},
    onNavigateToLargeNumbersIntro: () -> Unit = {},
    onNavigateToQuipuOnTheYupana: () -> Unit = {},
    onNavigateToMesoamericanSymbols: () -> Unit = {},
    onNavigateToOvercomingLimits: () -> Unit = {},
    onNavigateToBuildingLikeAMesoamerican: () -> Unit = {},
    onNavigateToMesoamericanOrders: () -> Unit = {},
    onNavigateToRunningAmongNumbersIntro: () -> Unit = {},
    onNavigateToSharedOriginIntro: () -> Unit = {},
    onNavigateToMatterAndEnergyIntro: () -> Unit = {},
    onNavigateToCountingWithBonesIntro: () -> Unit = {},
    onNavigateToEverythingWasTogether: () -> Unit = {},
    onNavigateToSharingWithWhomIntro: () -> Unit = {},
    onNavigateToQuipusIntro: () -> Unit = {},
    onNavigateToPracticingWithQuipus: () -> Unit = {},
    onNavigateToEqualityIntro: () -> Unit = {},
    onNavigateToHistoricalEqualityIntro: () -> Unit = {},
    onNavigateToHistoricalEqualityPyramidsIntro: () -> Unit = {},
    onNavigateToTextOrNumber: () -> Unit = {},
    onNavigateToTheMissingNumbers: () -> Unit = {},
    onNavigateToIPreferThis: () -> Unit = {},
    onNavigateToBuildingLikeEtruscanRomans: () -> Unit = {},
    onNavigateToEtruscanRomanTens: () -> Unit = {},
    onNavigateToHundredsAndThousands: () -> Unit = {},
    onNavigateToCalculi: () -> Unit = {},
    onNavigateToAbacusHistory: () -> Unit = {},
    onNavigateToTheSameResult: () -> Unit = {},
    onNavigateToHalfPiece: () -> Unit = {},
    onNavigateToBiggerOrSmaller: () -> Unit = {},
    onNavigateToGreaterOrSmallerGame: () -> Unit = {},
    onNavigateToMeasuringOneDirection: () -> Unit = {},
    onNavigateToWalkingBackwards: () -> Unit = {},
    onNavigateToComplementAndSubtraction: () -> Unit = {},
    onNavigateToPracticingSubtraction: () -> Unit = {},
    onNavigateToPracticingSubtractionTyped: () -> Unit = {},
    onNavigateToPracticingSubtractionChosen: () -> Unit = {},
    onNavigateToSunTzuSubtraction: () -> Unit = {},
    onNavigateToAroundTheWorld: () -> Unit = {},
    onNavigateToAroundTheWorldAddition: () -> Unit = {},
    onNavigateToCarryOrNotCarry: () -> Unit = {},
    onNavigateToAdvancingAndComplementing: () -> Unit = {},
    onNavigateToOddOrEven: () -> Unit = {},
    onNavigateToOddOrEvenClass: () -> Unit = {},
    onNavigateToExpanding: () -> Unit = {},
    onNavigateToGroupingThrees: () -> Unit = {},
    onNavigateToPracticingAdditionChosen: () -> Unit = {},
    onNavigateToSunTzuLearning: () -> Unit = {},
    onNavigateToWritingQuotientAndRemainder: () -> Unit = {},
    onNavigateToChoosingDividendAndDivisor: () -> Unit = {},
    onNavigateToMultiplicationDivisionRelationship: () -> Unit = {},
    onNavigateToDivisionRecipe: () -> Unit = {},
    onNavigateToExtendedDivisionRecipe: () -> Unit = {},
    onNavigateToMultiplicationTableEqualSides: () -> Unit = {},
    onNavigateToMultiplicationTableDoubleValues: () -> Unit = {},
    onNavigateToMultiplicationTableTripleValues: () -> Unit = {},
    onNavigateToMultiplicationTableFirstSquareNumber: () -> Unit = {},
    onNavigateToMultiplicationTableMyBody: () -> Unit = {},
    onNavigateToMultiplyingWithFlowers: () -> Unit = {},
    onNavigateToWeeksOfLife: () -> Unit = {},
    onNavigateToMultiplyingWithGroupsLevel2: () -> Unit = {},
    onNavigateToMultiplyingWithGroups: () -> Unit = {},
    onNavigateToMatchingTables: () -> Unit = {},
    onNavigateToMatchingTables67: () -> Unit = {},
    onNavigateToMatchingTables24: () -> Unit = {},
    onNavigateToMatchingTables248: () -> Unit = {},
    onNavigateToTheLast: () -> Unit = {},
    onNavigateToMatchingTables39: () -> Unit = {},
    onNavigateToCompleteTheMultiplicationTable: () -> Unit = {},
    onNavigateToPracticingMultiplicationByOneDigitNumbers: () -> Unit = {},
    onNavigateToTypedValues: () -> Unit = {},
    onNavigateToChosenNumbers: () -> Unit = {},
    onNavigateToMyFirstCube: () -> Unit = {},
    onNavigateToReturningWithAbacus: () -> Unit = {},
    onNavigateToWhichMethod: () -> Unit = {},
    onNavigateToIbnAlHaytham: () -> Unit = {},
    onNavigateToTheMethod: () -> Unit = {},
    onNavigateToPracticingMethod: () -> Unit = {},
    onNavigateToNothingIsForever: () -> Unit = {},
    onNavigateToWhichSource: () -> Unit = {},
    onNavigateToFirstHumans: () -> Unit = {},
    onNavigateToMiddleEastArchaeology: () -> Unit = {},
    onNavigateToMesoamericanArchaeology: () -> Unit = {},
    onNavigateToAreYouMyFather: () -> Unit = {},
    onNavigateToOurSurname: () -> Unit = {},
    onNavigateToReviewing: () -> Unit = {},
    onNavigateToContinuity: () -> Unit = {},
    onNavigateToCopyingNature: () -> Unit = {},
    onNavigateToNewFrontiers: () -> Unit = {},
    onNavigateToGreaterOrSmallerReal: () -> Unit = {},
    onNavigateToMyNameIs: () -> Unit = {},
    onNavigateToMyNicknameIs: () -> Unit = {},
    onNavigateToSequenceGameDecimalOrder: () -> Unit = {}
) {
    val s = LocalUiStrings.current
    val xs = latestAdditionScreenStringsForLanguage(LocalAppLanguage.current)
    val cas = carryingInAdditionScreenStringsForLanguage(LocalAppLanguage.current)
    val maes = matterAndEnergyScreenStringsForLanguage(LocalAppLanguage.current)
    val cwbs = countingWithBonesScreenStringsForLanguage(LocalAppLanguage.current)
    val rnas = runningAmongNumbersScreenStringsForLanguage(LocalAppLanguage.current)
    val sos = sharedOriginScreenStringsForLanguage(LocalAppLanguage.current)
    val swws = sharingWithWhomScreenStringsForLanguage(LocalAppLanguage.current)
    val ues = universeExpansionScreenStringsForLanguage(LocalAppLanguage.current)
    val exs = expandingScreenStringsForLanguage(LocalAppLanguage.current)
    val fss = fillingSpacesScreenStringsForLanguage(LocalAppLanguage.current)
    val sgd = sequenceGameDecimalOrderScreenStringsForLanguage(LocalAppLanguage.current)
    val mks = myNicknameIsScreenStringsForLanguage(LocalAppLanguage.current)
    val mns = myNameIsScreenStringsForLanguage(LocalAppLanguage.current)
    val gsr = greaterOrSmallerRealScreenStringsForLanguage(LocalAppLanguage.current)
    val nfs = newFrontiersScreenStringsForLanguage(LocalAppLanguage.current)
    val context = LocalContext.current
    val preferences = remember { UserPreferences(context) }
    val completedAbacus by preferences.completedAbacusSections.collectAsState(initial = emptySet())
    val completedReturning by preferences.completedReturningSections.collectAsState(initial = emptySet())
    val completedLongDivision by preferences.completedLongDivisionSections.collectAsState(initial = emptySet())
    val completedFillingSpaces by preferences.completedFillingSpacesSections.collectAsState(initial = emptySet())
    val completedScientificMethod by preferences.completedScientificMethodSections.collectAsState(initial = emptySet())

    val entries = listOf(
        LatestAdditionEntry(
            sectionId = SEQUENCE_GAME_DECIMAL_ORDER_SECTION_ID,
            label = sgd.title,
            icon = {
                HubSymbol {
                    Text(
                        text = fss.sequenceGameDecimalOrderSymbol,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            isCompleted = { SEQUENCE_GAME_DECIMAL_ORDER_SECTION_ID in completedFillingSpaces },
            onNavigate = onNavigateToSequenceGameDecimalOrder
        ),
        LatestAdditionEntry(
            sectionId = MY_NICKNAME_IS_SECTION_ID,
            label = mks.title,
            icon = {
                HubSymbol {
                    Text(
                        text = MY_NICKNAME_IS_SYMBOL,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            isCompleted = { MY_NICKNAME_IS_SECTION_ID in completedFillingSpaces },
            onNavigate = onNavigateToMyNicknameIs
        ),
        LatestAdditionEntry(
            sectionId = MY_NAME_IS_SECTION_ID,
            label = mns.title,
            icon = {
                HubSymbol {
                    Text(
                        text = MY_NAME_IS_SYMBOL,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            isCompleted = { MY_NAME_IS_SECTION_ID in completedFillingSpaces },
            onNavigate = onNavigateToMyNameIs
        ),
        LatestAdditionEntry(
            sectionId = GREATER_OR_SMALLER_REAL_SECTION_ID,
            label = gsr.title,
            icon = {
                HubSymbol {
                    Text(
                        text = fss.greaterOrSmallerRealSymbol,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            isCompleted = { GREATER_OR_SMALLER_REAL_SECTION_ID in completedFillingSpaces },
            onNavigate = onNavigateToGreaterOrSmallerReal
        ),
        LatestAdditionEntry(
            sectionId = NEW_FRONTIERS_SECTION_ID,
            label = nfs.title,
            icon = {
                Image(
                    painter = painterResource(R.drawable.ic_ruler),
                    contentDescription = null,
                    modifier = Modifier.size(32.dp)
                )
            },
            isCompleted = { NEW_FRONTIERS_SECTION_ID in completedFillingSpaces },
            onNavigate = onNavigateToNewFrontiers
        ),
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Surface(
            tonalElevation = 3.dp,
            modifier = Modifier.fillMaxWidth()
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
                    text = xs.title,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            entries.forEach { entry ->
                FilledIconButton(
                    onClick = { entry.onNavigate() },
                    modifier = Modifier
                        .size(96.dp)
                        .semantics { contentDescription = entry.label },
                    shape = CircleShape,
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = if (entry.isCompleted()) ButtonYellowDark else ButtonYellow,
                        contentColor = OnButtonYellow
                    )
                ) {
                    entry.icon()
                }

                Spacer(Modifier.height(24.dp))

                Text(
                    text = entry.label,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Normal,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 32.dp)
                )

                Spacer(Modifier.height(48.dp))
            }

            HubPreviousButton(onClick = onNavigateBack)

            Spacer(Modifier.height(32.dp))
        }
    }
}
