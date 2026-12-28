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
import androidx.compose.ui.unit.sp
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.R
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.AutoSizeTitleText
import com.historytracers.app.ui.components.HubPreviousButton
import com.historytracers.app.ui.features.carryingInAdditionScreenStringsForLanguage
import com.historytracers.app.ui.features.countingWithBonesScreenStringsForLanguage
import com.historytracers.app.ui.features.expandingScreenStringsForLanguage
import com.historytracers.app.ui.features.latestAdditionScreenStringsForLanguage
import com.historytracers.app.ui.features.matterAndEnergyScreenStringsForLanguage
import com.historytracers.app.ui.features.runningAmongNumbersScreenStringsForLanguage
import com.historytracers.app.ui.features.sharedOriginScreenStringsForLanguage
import com.historytracers.app.ui.features.sharingWithWhomScreenStringsForLanguage
import com.historytracers.app.ui.features.universeExpansionScreenStringsForLanguage
import com.historytracers.app.ui.features.ourSurnameScreenStringsForLanguage
import com.historytracers.app.ui.features.reviewingScreenStringsForLanguage
import com.historytracers.app.ui.features.middleEastArchaeologyScreenStringsForLanguage
import com.historytracers.app.ui.features.mesoamericanArchaeologyScreenStringsForLanguage
import com.historytracers.app.ui.features.areYouMyFatherScreenStringsForLanguage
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
    onNavigateToReviewing: () -> Unit = {}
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
    val oss = ourSurnameScreenStringsForLanguage(LocalAppLanguage.current)
    val rvs = reviewingScreenStringsForLanguage(LocalAppLanguage.current)
    val meas = middleEastArchaeologyScreenStringsForLanguage(LocalAppLanguage.current)
    val mesos = mesoamericanArchaeologyScreenStringsForLanguage(LocalAppLanguage.current)
    val ayfs = areYouMyFatherScreenStringsForLanguage(LocalAppLanguage.current)
    val context = LocalContext.current
    val preferences = remember { UserPreferences(context) }
    val completedAbacus by preferences.completedAbacusSections.collectAsState(initial = emptySet())
    val completedReturning by preferences.completedReturningSections.collectAsState(initial = emptySet())
    val completedLongDivision by preferences.completedLongDivisionSections.collectAsState(initial = emptySet())
    val completedLiteratureAndFacts by preferences.completedLiteratureAndFactsSections.collectAsState(initial = emptySet())
    val completedScientificMethod by preferences.completedScientificMethodSections.collectAsState(initial = emptySet())

    val entries = listOf(
        LatestAdditionEntry(
            sectionId = REVIEWING_SECTION_ID,
            label = rvs.title,
            icon = {
                Text(
                    text = "\uD83E\uDD14",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            },
            isCompleted = { REVIEWING_SECTION_ID in completedLiteratureAndFacts },
            onNavigate = onNavigateToReviewing
        ),
        LatestAdditionEntry(
            sectionId = OUR_SURNAME_SECTION_ID,
            label = oss.title,
            icon = {
                Image(
                    painter = painterResource(R.drawable.ic_family),
                    contentDescription = null,
                    modifier = Modifier.size(32.dp)
                )
            },
            isCompleted = { OUR_SURNAME_SECTION_ID in completedLiteratureAndFacts },
            onNavigate = onNavigateToOurSurname
        ),
        LatestAdditionEntry(
            sectionId = ARE_YOU_MY_FATHER_SECTION_ID,
            label = ayfs.title,
            icon = {
                Image(
                    painter = painterResource(R.drawable.ic_king_crown),
                    contentDescription = null,
                    modifier = Modifier.size(32.dp)
                )
            },
            isCompleted = { ARE_YOU_MY_FATHER_SECTION_ID in completedLiteratureAndFacts },
            onNavigate = onNavigateToAreYouMyFather
        ),
        LatestAdditionEntry(
            sectionId = MESOAMERICAN_ARCHAEOLOGY_SECTION_ID,
            label = mesos.title,
            icon = {
                Image(
                    painter = painterResource(R.drawable.ic_mesoamerican_vase),
                    contentDescription = null,
                    modifier = Modifier.size(32.dp)
                )
            },
            isCompleted = { MESOAMERICAN_ARCHAEOLOGY_SECTION_ID in completedLiteratureAndFacts },
            onNavigate = onNavigateToMesoamericanArchaeology
        ),
        LatestAdditionEntry(
            sectionId = MIDDLE_EAST_ARCHAEOLOGY_SECTION_ID,
            label = meas.title,
            icon = {
                Image(
                    painter = painterResource(R.drawable.ic_cuneiform),
                    contentDescription = null,
                    modifier = Modifier.size(32.dp)
                )
            },
            isCompleted = { MIDDLE_EAST_ARCHAEOLOGY_SECTION_ID in completedLiteratureAndFacts },
            onNavigate = onNavigateToMiddleEastArchaeology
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
