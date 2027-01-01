// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.navigation

import android.annotation.SuppressLint
import com.historytracers.app.ui.components.rememberHubScrollStates
import com.historytracers.app.ui.components.CompactAppBarHeight
import com.historytracers.app.ui.components.isLandscapeWindow
import androidx.compose.ui.Alignment
import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.NewReleases
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.historytracers.app.ui.components.GameWithReturnButton
import com.historytracers.app.ui.components.ReturnHub
import com.historytracers.app.data.DriveSyncError
import com.historytracers.app.data.DriveSyncManager
import com.historytracers.app.data.DriveSyncResult
import com.historytracers.app.data.DriveSyncWorker
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import com.historytracers.app.data.HubScroll
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalAppCalendar
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.features.hubTitleStringsForLanguage
import com.historytracers.app.ui.features.latestAdditionScreenStringsForLanguage
import com.historytracers.app.ui.features.settingsScreenStringsForLanguage
import com.historytracers.app.ui.uiStringsForLanguage
import com.historytracers.app.ui.screens.AboutScreen
import com.historytracers.app.ui.screens.BuildingGameScreen
import com.historytracers.app.ui.screens.EqualityConclusionScreen
import com.historytracers.app.ui.screens.EqualSameGroupDifferentIntroScreen
import com.historytracers.app.ui.screens.EqualSameGroupDifferentScreen
import com.historytracers.app.ui.screens.EqualityEqualScreen
import com.historytracers.app.ui.screens.EqualityExpandingScreen
import com.historytracers.app.ui.screens.EqualityInGeneralScreen
import com.historytracers.app.ui.screens.EqualityIntroScreen
import com.historytracers.app.ui.screens.EqualityQuestionScreen
import com.historytracers.app.ui.screens.TotallyEqualConclusionScreen
import com.historytracers.app.ui.screens.TotallyEqualExerciseScreen
import com.historytracers.app.ui.screens.TotallyEqualIntroScreen
import com.historytracers.app.ui.screens.TotallyEqualQuestionScreen
import com.historytracers.app.ui.screens.TotallyEqualSignScreen
import com.historytracers.app.ui.screens.FirstStepsScreen
import com.historytracers.app.ui.screens.HistoricalEqualityConclusionScreen
import com.historytracers.app.ui.screens.HistoricalEqualityEvidenceScreen
import com.historytracers.app.ui.screens.HistoricalEqualityIntroScreen
import com.historytracers.app.ui.screens.HistoricalEqualityMappingScreen
import com.historytracers.app.ui.screens.HistoricalEqualityObjectsScreen
import com.historytracers.app.ui.screens.HistoricalEqualityPyramidsConclusionScreen
import com.historytracers.app.ui.screens.HistoricalEqualityPyramidsDefinitionScreen
import com.historytracers.app.ui.screens.HistoricalEqualityPyramidsIntroScreen
import com.historytracers.app.ui.screens.HistoricalEqualityPyramidsLookAlikeScreen
import com.historytracers.app.ui.screens.HistoricalEqualityPyramidsMesoamericaScreen
import com.historytracers.app.ui.screens.HistoricalEqualityPyramidsPrecisionScreen
import com.historytracers.app.ui.screens.HistoricalEqualityPyramidsQuestionScreen
import com.historytracers.app.ui.screens.HistoricalEqualityQuestionScreen
import com.historytracers.app.ui.screens.IndexScreen
import com.historytracers.app.ui.screens.SubjectsScreen
import com.historytracers.app.ui.screens.FirstHumansIntroScreen
import com.historytracers.app.ui.screens.FirstHumansLayersScreen
import com.historytracers.app.ui.screens.FirstHumansDiggingScreen
import com.historytracers.app.ui.screens.FirstHumansSapiensScreen
import com.historytracers.app.ui.screens.FirstHumansNeanderthalsScreen
import com.historytracers.app.ui.screens.FirstHumansDenisovansScreen
import com.historytracers.app.ui.screens.FirstHumansFloresiensisScreen
import com.historytracers.app.ui.screens.FirstHumansThinkingScreen
import com.historytracers.app.ui.screens.FirstHumansErectusScreen
import com.historytracers.app.ui.screens.FirstHumansHabilisScreen
import com.historytracers.app.ui.screens.FirstHumansRudolfensisScreen
import com.historytracers.app.ui.screens.FirstHumansConclusionScreen
import com.historytracers.app.ui.screens.LanguageIsContinuousScreen
import com.historytracers.app.ui.screens.FillingSpacesScreen
import com.historytracers.app.ui.screens.ContinuityBetweenScreen
import com.historytracers.app.ui.screens.ContinuityConclusionScreen
import com.historytracers.app.ui.screens.ContinuityFillingScreen
import com.historytracers.app.ui.screens.ContinuityFirstStepScreen
import com.historytracers.app.ui.screens.ContinuityFractionatingScreen
import com.historytracers.app.ui.screens.ContinuityIntroScreen
import com.historytracers.app.ui.screens.ContinuitySplittingScreen
import com.historytracers.app.ui.screens.ContinuityThinkingScreen
import com.historytracers.app.ui.screens.ContinuityTryingScreen
import com.historytracers.app.ui.screens.CopyingNatureAthensScreen
import com.historytracers.app.ui.screens.CopyingNatureComparingScreen
import com.historytracers.app.ui.screens.CopyingNatureConclusionScreen
import com.historytracers.app.ui.screens.CopyingNatureIntroScreen
import com.historytracers.app.ui.screens.CopyingNaturePiecesScreen
import com.historytracers.app.ui.screens.CopyingNatureSmallScreen
import com.historytracers.app.ui.screens.CopyingNatureThinkingScreen
import com.historytracers.app.ui.screens.CopyingNatureTulaScreen
import com.historytracers.app.ui.screens.NewFrontiersCloserScreen
import com.historytracers.app.ui.screens.NewFrontiersComparingScreen
import com.historytracers.app.ui.screens.NewFrontiersConclusionScreen
import com.historytracers.app.ui.screens.NewFrontiersFirstStepScreen
import com.historytracers.app.ui.screens.NewFrontiersIntroScreen
import com.historytracers.app.ui.screens.NewFrontiersNextIntervalScreen
import com.historytracers.app.ui.screens.NewFrontiersNotationScreen
import com.historytracers.app.ui.screens.NewFrontiersThinkingScreen
import com.historytracers.app.ui.screens.GreaterOrSmallerRealGameScreen
import com.historytracers.app.ui.screens.GreaterOrSmallerRealRulesScreen
import com.historytracers.app.ui.screens.MyNameIsConclusionScreen
import com.historytracers.app.ui.screens.MyNameIsHundredthScreen
import com.historytracers.app.ui.screens.MyNameIsIntroScreen
import com.historytracers.app.ui.screens.MyNameIsKnownScreen
import com.historytracers.app.ui.screens.MyNameIsNewNamesScreen
import com.historytracers.app.ui.screens.MyNameIsTenthScreen
import com.historytracers.app.ui.screens.MyNameIsThinkingScreen
import com.historytracers.app.ui.screens.MyNameIsWhyScreen
import com.historytracers.app.ui.screens.MyNicknameIsAloneScreen
import com.historytracers.app.ui.screens.MyNicknameIsConclusionScreen
import com.historytracers.app.ui.screens.MyNicknameIsIntroScreen
import com.historytracers.app.ui.screens.MyNicknameIsKitchenScreen
import com.historytracers.app.ui.screens.MyNicknameIsLargeScreen
import com.historytracers.app.ui.screens.MyNicknameIsRulerScreen
import com.historytracers.app.ui.screens.MyNicknameIsSmallScreen
import com.historytracers.app.ui.screens.MyNicknameIsThinkingScreen
import com.historytracers.app.ui.screens.MyNicknameIsTogetherScreen
import com.historytracers.app.ui.screens.SequenceGameDecimalOrderFamiliesScreen
import com.historytracers.app.ui.screens.SequenceGameDecimalOrderGameScreen
import com.historytracers.app.ui.screens.SequenceGameDecimalOrderRulesScreen
import com.historytracers.app.ui.screens.SequenceGameDecimalOrderTipScreen
import com.historytracers.app.ui.screens.HumanHistoryScreen
import com.historytracers.app.ui.screens.MiddleEastArchaeologyKingListScreen
import com.historytracers.app.ui.screens.MiddleEastArchaeologyRulesScreen
import com.historytracers.app.ui.screens.MiddleEastArchaeologyGameScreen
import com.historytracers.app.ui.screens.MesoamericanArchaeologyAltarQScreen
import com.historytracers.app.ui.screens.MesoamericanArchaeologyRulesScreen
import com.historytracers.app.ui.screens.MesoamericanArchaeologyGameScreen
import com.historytracers.app.ui.screens.AreYouMyFatherParentsScreen
import com.historytracers.app.ui.screens.AreYouMyFatherAncestorsScreen
import com.historytracers.app.ui.screens.AreYouMyFatherNamesScreen
import com.historytracers.app.ui.screens.AreYouMyFatherRulesScreen
import com.historytracers.app.ui.screens.AreYouMyFatherGameScreen
import com.historytracers.app.ui.screens.OurSurnameRelativesScreen
import com.historytracers.app.ui.screens.OurSurnameDifferentScreen
import com.historytracers.app.ui.screens.OurSurnameMovingScreen
import com.historytracers.app.ui.screens.OurSurnameWomenScreen
import com.historytracers.app.ui.screens.OurSurnameWordsScreen
import com.historytracers.app.ui.screens.OurSurnameRulesScreen
import com.historytracers.app.ui.screens.OurSurnameGameScreen
import com.historytracers.app.ui.screens.ReviewingIntroScreen
import com.historytracers.app.ui.screens.ReviewingAuthorsScreen
import com.historytracers.app.ui.screens.ReviewingDetectivesScreen
import com.historytracers.app.ui.screens.ReviewingPeopleScreen
import com.historytracers.app.ui.screens.ReviewingQuestionScreen
import com.historytracers.app.ui.screens.ReviewingScienceScreen
import com.historytracers.app.ui.screens.ReviewingStoryScreen
import com.historytracers.app.ui.screens.ReviewingConclusionScreen
import com.historytracers.app.ui.screens.LiteratureAndFactsScreen
import com.historytracers.app.ui.screens.WhichSourceIntroScreen
import com.historytracers.app.ui.screens.WhichSourcePrimaryScreen
import com.historytracers.app.ui.screens.WhichSourceAltarScreen
import com.historytracers.app.ui.screens.WhichSourceDnaScreen
import com.historytracers.app.ui.screens.WhichSourceThinkingScreen
import com.historytracers.app.ui.screens.WhichSourceCompareScreen
import com.historytracers.app.ui.screens.WhichSourceReferencesScreen
import com.historytracers.app.ui.screens.WhichSourceIdeasScreen
import com.historytracers.app.ui.screens.WhichSourcePracticingScreen
import com.historytracers.app.ui.screens.WhichSourceConclusionScreen
import com.historytracers.app.ui.screens.PhysicsScreen
import com.historytracers.app.ui.screens.ScientificMethodScreen
import com.historytracers.app.ui.screens.WhichMethodConclusionScreen
import com.historytracers.app.ui.screens.WhichMethodAnyoneCanCheckScreen
import com.historytracers.app.ui.screens.WhichMethodIntroScreen
import com.historytracers.app.ui.screens.WhichMethodRecipeScreen
import com.historytracers.app.ui.screens.WhichMethodThinkingScreen
import com.historytracers.app.ui.screens.WhichMethodWrittenScreen
import com.historytracers.app.ui.screens.IbnAlHaythamConclusionScreen
import com.historytracers.app.ui.screens.IbnAlHaythamDarkRoomScreen
import com.historytracers.app.ui.screens.IbnAlHaythamEveryStepScreen
import com.historytracers.app.ui.screens.IbnAlHaythamHowWeSeeScreen
import com.historytracers.app.ui.screens.IbnAlHaythamIntroScreen
import com.historytracers.app.ui.screens.IbnAlHaythamMeasureScreen
import com.historytracers.app.ui.screens.IbnAlHaythamThinkingScreen
import com.historytracers.app.ui.screens.TheMethodIntroScreen
import com.historytracers.app.ui.screens.TheMethodThreeStepsScreen
import com.historytracers.app.ui.screens.TheMethodDescribeScreen
import com.historytracers.app.ui.screens.TheMethodPredictScreen
import com.historytracers.app.ui.screens.TheMethodOrganizeScreen
import com.historytracers.app.ui.screens.TheMethodKeepOrRejectScreen
import com.historytracers.app.ui.screens.TheMethodLightRoomScreen
import com.historytracers.app.ui.screens.TheMethodRoomKeepScreen
import com.historytracers.app.ui.screens.TheMethodThinkingScreen
import com.historytracers.app.ui.screens.TheMethodConclusionScreen
import com.historytracers.app.ui.screens.PracticingMethodIntroScreen
import com.historytracers.app.ui.screens.PracticingMethodDescribeScreen
import com.historytracers.app.ui.screens.PracticingMethodCheckScreen
import com.historytracers.app.ui.screens.PracticingMethodOrganizeScreen
import com.historytracers.app.ui.screens.PracticingMethodReadTableScreen
import com.historytracers.app.ui.screens.PracticingMethodKeepOrRejectScreen
import com.historytracers.app.ui.screens.PracticingMethodRelatedScreen
import com.historytracers.app.ui.screens.PracticingMethodConclusionScreen
import com.historytracers.app.ui.screens.NothingIsForeverIntroScreen
import com.historytracers.app.ui.screens.NothingIsForeverRememberScreen
import com.historytracers.app.ui.screens.NothingIsForeverNewWayScreen
import com.historytracers.app.ui.screens.NothingIsForeverTransformScreen
import com.historytracers.app.ui.screens.NothingIsForeverHomeomorphismScreen
import com.historytracers.app.ui.screens.NothingIsForeverThinkingScreen
import com.historytracers.app.ui.screens.NothingIsForeverBothAreRightScreen
import com.historytracers.app.ui.screens.NothingIsForeverConclusionScreen
import com.historytracers.app.ui.screens.ChemistryScreen
import com.historytracers.app.ui.screens.IAmNotLikeYouScreen
import com.historytracers.app.ui.screens.IsItFreeScreen
import com.historytracers.app.ui.screens.LearningInLayersConclusionScreen
import com.historytracers.app.ui.screens.LearningInLayersIntroScreen
import com.historytracers.app.ui.screens.LearningInLayersPlayingScreen
import com.historytracers.app.ui.screens.LearningInLayersQuestionScreen
import com.historytracers.app.ui.screens.LearningInLayersStagesScreen
import com.historytracers.app.ui.screens.LearningInLayersToyScreen
import com.historytracers.app.ui.screens.LatestAdditionScreen
import com.historytracers.app.ui.screens.WhoAmIScreen
import com.historytracers.app.ui.screens.SettingsScreen
import com.historytracers.app.ui.screens.SequenceGameScreen
import com.historytracers.app.ui.screens.SequenceGameFamiliesScreen
import com.historytracers.app.ui.screens.WelcomeScreen
import com.historytracers.app.ui.screens.SequenceGameOrdersScreen
import com.historytracers.app.ui.screens.WorkoutScreen
import com.historytracers.app.ui.screens.AbacusScreen
import com.historytracers.app.ui.screens.ClapScreen
import com.historytracers.app.ui.screens.CongratulationScreen
import com.historytracers.app.ui.screens.ExercisingAdditionScreen
import com.historytracers.app.ui.screens.FeetAndHandsScreen
import com.historytracers.app.ui.screens.HowDoILearnChartScreen
import com.historytracers.app.ui.screens.HowDoILearnChartUnderstandingScreen
import com.historytracers.app.ui.screens.HowDoILearnComparisonsScreen
import com.historytracers.app.ui.screens.HowDoILearnDecisionScreen
import com.historytracers.app.ui.screens.HowDoILearnHorizonScreen
import com.historytracers.app.ui.screens.HowDoILearnIntroScreen
import com.historytracers.app.ui.screens.HowDoILearnQuestionScreen
import com.historytracers.app.ui.screens.MyHandsConclusionScreen
import com.historytracers.app.ui.screens.MyBodyConclusionScreen
import com.historytracers.app.ui.screens.MyBodyEverythingQuestionScreen
import com.historytracers.app.ui.screens.MyBodyFeetQuestionScreen
import com.historytracers.app.ui.screens.MyBodyFeetScreen
import com.historytracers.app.ui.screens.MyBodyImprovementScreen
import com.historytracers.app.ui.screens.MyBodyIntroScreen
import com.historytracers.app.ui.screens.FirstHandsIntroScreen
import com.historytracers.app.ui.screens.FirstHandsQuestionScreen
import com.historytracers.app.ui.screens.FirstHandsKnowledgeScreen
import com.historytracers.app.ui.screens.FirstHandsHabilisScreen
import com.historytracers.app.ui.screens.FirstHandsReflectionScreen
import com.historytracers.app.ui.screens.FirstHandsCountingScreen
import com.historytracers.app.ui.screens.FirstHandsConclusionScreen
import com.historytracers.app.ui.screens.FirstVoiceIntroScreen
import com.historytracers.app.ui.screens.FirstVoiceVoiceScreen
import com.historytracers.app.ui.screens.FirstVoiceReflectionScreen
import com.historytracers.app.ui.screens.FirstVoiceDifferenceScreen
import com.historytracers.app.ui.screens.FirstVoiceConclusionScreen
import com.historytracers.app.ui.screens.DrawingAndCoutingIntroScreen
import com.historytracers.app.ui.screens.DrawingAndCoutingCirclesScreen
import com.historytracers.app.ui.screens.DrawingAndCoutingRectanglesScreen
import com.historytracers.app.ui.screens.DrawingAndCoutingMesoamericansScreen
import com.historytracers.app.ui.screens.DrawingAndCoutingQuestionScreen
import com.historytracers.app.ui.screens.DrawingAndCoutingExamplesScreen
import com.historytracers.app.ui.screens.DrawingAndCoutingConclusionScreen
import com.historytracers.app.ui.screens.NumbersIntroScreen
import com.historytracers.app.ui.screens.NumbersOriginScreen
import com.historytracers.app.ui.screens.NumbersQuestionScreen
import com.historytracers.app.ui.screens.NumbersEqualScreen
import com.historytracers.app.ui.screens.NumbersVisualizingScreen
import com.historytracers.app.ui.screens.NumbersConclusionScreen
import com.historytracers.app.ui.screens.FamilyPart1IntroScreen
import com.historytracers.app.ui.screens.FamilyPart1OrdersScreen
import com.historytracers.app.ui.screens.FamilyPart1OrderScreen
import com.historytracers.app.ui.screens.FamilyPart1AltarScreen
import com.historytracers.app.ui.screens.FamilyPart1ContinuityScreen
import com.historytracers.app.ui.screens.FamilyPart1StagesScreen
import com.historytracers.app.ui.screens.FamilyPart1RuleScreen
import com.historytracers.app.ui.screens.FamilyPart1ConclusionScreen
import com.historytracers.app.ui.screens.NaturalFamiliesPart2IntroScreen
import com.historytracers.app.ui.screens.NaturalFamiliesPart2QuestionScreen
import com.historytracers.app.ui.screens.NaturalFamiliesPart2LogicScreen
import com.historytracers.app.ui.screens.NaturalFamiliesPart2OrdersQuestionScreen
import com.historytracers.app.ui.screens.NaturalFamiliesPart2CopanScreen
import com.historytracers.app.ui.screens.NaturalFamiliesPart2NamingScreen
import com.historytracers.app.ui.screens.NaturalFamiliesPart2BillionQuestionScreen
import com.historytracers.app.ui.screens.NaturalFamiliesPart2ConclusionScreen
import com.historytracers.app.ui.screens.TheZeroIntroScreen
import com.historytracers.app.ui.screens.TheZeroWhatIsScreen
import com.historytracers.app.ui.screens.TheZeroIntuitiveScreen
import com.historytracers.app.ui.screens.TheZeroNumberScreen
import com.historytracers.app.ui.screens.TheZeroQuestionScreen
import com.historytracers.app.ui.screens.TheZeroConclusionScreen
import com.historytracers.app.ui.screens.TowardInfinityMaximumScreen
import com.historytracers.app.ui.screens.TowardInfinityLawScreen
import com.historytracers.app.ui.screens.TowardInfinityWithoutLimitsScreen
import com.historytracers.app.ui.screens.TowardInfinitySymbolScreen
import com.historytracers.app.ui.screens.TowardInfinityDirectionScreen
import com.historytracers.app.ui.screens.TowardInfinityConclusionScreen
import com.historytracers.app.ui.screens.LimitsMinMaxBetweenBothScreen
import com.historytracers.app.ui.screens.LimitsMinMaxQuestionScreen
import com.historytracers.app.ui.screens.LimitsMinMaxTendingScreen
import com.historytracers.app.ui.screens.LimitsMinMaxHandsScreen
import com.historytracers.app.ui.screens.LimitsMinMaxConclusionScreen
import com.historytracers.app.ui.screens.WhereAreTheyIntroScreen
import com.historytracers.app.ui.screens.WhereAreTheyInUsScreen
import com.historytracers.app.ui.screens.WhereAreTheyInTextsScreen
import com.historytracers.app.ui.screens.WhereAreTheyAgesScreen
import com.historytracers.app.ui.screens.WhereAreTheyQuestionScreen
import com.historytracers.app.ui.screens.WhereAreTheyWrongButRightScreen
import com.historytracers.app.ui.screens.WhereAreTheySpeciesScreen
import com.historytracers.app.ui.screens.WhereAreTheyUniverseScreen
import com.historytracers.app.ui.screens.WhereAreTheyConclusionScreen
import com.historytracers.app.ui.screens.WhereAreWeFromScreen
import com.historytracers.app.ui.screens.OddOrEvenScreen
import com.historytracers.app.ui.screens.OddOrEvenClassIntroductionScreen
import com.historytracers.app.ui.screens.OddOrEvenClassPerfectDivisionScreen
import com.historytracers.app.ui.screens.OddOrEvenClassRemainingScreen
import com.historytracers.app.ui.screens.OddOrEvenClassDivisionByTwoScreen
import com.historytracers.app.ui.screens.OddOrEvenClassThinkingScreen
import com.historytracers.app.ui.screens.OddOrEvenClassOddEvenScreen
import com.historytracers.app.ui.screens.OddOrEvenClassConclusionScreen
import com.historytracers.app.ui.screens.AnotherWayToCountScreen
import com.historytracers.app.ui.screens.ReturningScreen
import com.historytracers.app.ui.screens.LongDivisionScreen
import com.historytracers.app.ui.screens.MultiplicationDivisionRelationshipConclusionScreen
import com.historytracers.app.ui.screens.MultiplicationDivisionRelationshipGroupingScreen
import com.historytracers.app.ui.screens.MultiplicationDivisionRelationshipIntroScreen
import com.historytracers.app.ui.screens.MultiplicationDivisionRelationshipSharingScreen
import com.historytracers.app.ui.screens.MultiplicationDivisionRelationshipSixChildrenScreen
import com.historytracers.app.ui.screens.MultiplicationDivisionRelationshipThinkingScreen
import com.historytracers.app.ui.screens.MultiplicationDivisionRelationshipTwoChildrenScreen
import com.historytracers.app.ui.screens.MultiplicationDivisionRelationshipVisualizingScreen
import com.historytracers.app.ui.screens.DivisionRecipeConclusionScreen
import com.historytracers.app.ui.screens.DivisionRecipeConnectionScreen
import com.historytracers.app.ui.screens.DivisionRecipeHiddenElementScreen
import com.historytracers.app.ui.screens.DivisionRecipeIntroScreen
import com.historytracers.app.ui.screens.DivisionRecipeProductScreen
import com.historytracers.app.ui.screens.DivisionRecipeRepresentationsScreen
import com.historytracers.app.ui.screens.DivisionRecipeSlightDifferenceScreen
import com.historytracers.app.ui.screens.DivisionRecipeThinkingScreen
import com.historytracers.app.ui.screens.ExtendedDivisionRecipeConclusionScreen
import com.historytracers.app.ui.screens.ExtendedDivisionRecipeExplanationScreen
import com.historytracers.app.ui.screens.ExtendedDivisionRecipeIntroScreen
import com.historytracers.app.ui.screens.ExtendedDivisionRecipeStepByStepScreen
import com.historytracers.app.ui.screens.ExtendedDivisionRecipeTableScreen
import com.historytracers.app.ui.screens.ExtendedDivisionRecipeThinkingScreen
import com.historytracers.app.ui.screens.DivisionAndRemainderScreen
import com.historytracers.app.ui.screens.DivisionAndRemainderIntroScreen
import com.historytracers.app.ui.screens.WritingTheQuotientScreen
import com.historytracers.app.ui.screens.WritingTheQuotientIntroScreen
import com.historytracers.app.ui.screens.WritingQuotientAndRemainderScreen
import com.historytracers.app.ui.screens.WritingQuotientAndRemainderIntroScreen
import com.historytracers.app.ui.screens.ChoosingDividendAndDivisorScreen
import com.historytracers.app.ui.screens.ChoosingDividendAndDivisorIntroScreen
import com.historytracers.app.ui.screens.ComplementAndSubtractionIntroScreen
import com.historytracers.app.ui.screens.ComplementAndSubtractionComplementScreen
import com.historytracers.app.ui.screens.ComplementAndSubtractionOrdersScreen
import com.historytracers.app.ui.screens.ComplementAndSubtractionTogetherScreen
import com.historytracers.app.ui.screens.ComplementAndSubtractionUnitsScreen
import com.historytracers.app.ui.screens.ComplementAndSubtractionResultScreen
import com.historytracers.app.ui.screens.ComplementAndSubtractionQuestionScreen
import com.historytracers.app.ui.screens.ComplementAndSubtractionBorrowScreen
import com.historytracers.app.ui.screens.ComplementAndSubtractionConclusionScreen
import com.historytracers.app.ui.screens.PracticingSubtractionScreen
import com.historytracers.app.ui.screens.PracticingSubtractionTypedScreen
import com.historytracers.app.ui.screens.PracticingSubtractionChosenScreen
import com.historytracers.app.ui.screens.SunTzuSubtractionIntroScreen
import com.historytracers.app.ui.screens.SunTzuSubtractionMoraleScreen
import com.historytracers.app.ui.screens.SunTzuSubtractionHeavenScreen
import com.historytracers.app.ui.screens.SunTzuSubtractionTerrainScreen
import com.historytracers.app.ui.screens.SunTzuSubtractionCommanderScreen
import com.historytracers.app.ui.screens.SunTzuSubtractionMethodScreen
import com.historytracers.app.ui.screens.SunTzuSubtractionPracticeScreen
import com.historytracers.app.ui.screens.MeasuringScreen
import com.historytracers.app.ui.screens.BiggerOrSmallerIntroScreen
import com.historytracers.app.ui.screens.BiggerOrSmallerRulerScreen
import com.historytracers.app.ui.screens.BiggerOrSmallerAfterScreen
import com.historytracers.app.ui.screens.BiggerOrSmallerBeforeScreen
import com.historytracers.app.ui.screens.BiggerOrSmallerThinkingScreen
import com.historytracers.app.ui.screens.BiggerOrSmallerSameLogicScreen
import com.historytracers.app.ui.screens.BiggerOrSmallerConclusionScreen
import com.historytracers.app.ui.screens.GreaterOrSmallerGameScreen
import com.historytracers.app.ui.screens.MeasuringOneDirectionIntroScreen
import com.historytracers.app.ui.screens.MeasuringOneDirectionStepByStepScreen
import com.historytracers.app.ui.screens.MeasuringOneDirectionExampleScreen
import com.historytracers.app.ui.screens.MeasuringOneDirectionThinkingScreen
import com.historytracers.app.ui.screens.MeasuringOneDirectionComparingScreen
import com.historytracers.app.ui.screens.MeasuringOneDirectionConclusionScreen
import com.historytracers.app.ui.screens.MeasuringTwoDirectionsIntroScreen
import com.historytracers.app.ui.screens.MeasuringTwoDirectionsStepByStepScreen
import com.historytracers.app.ui.screens.MeasuringTwoDirectionsExampleScreen
import com.historytracers.app.ui.screens.MeasuringTwoDirectionsThinkingScreen
import com.historytracers.app.ui.screens.MeasuringTwoDirectionsComparingScreen
import com.historytracers.app.ui.screens.MeasuringTwoDirectionsPracticeScreen
import com.historytracers.app.ui.screens.MeasuringTwoDirectionsConclusionScreen
import com.historytracers.app.ui.screens.WalkingBackwardsIntroScreen
import com.historytracers.app.ui.screens.WalkingBackwardsRememberingScreen
import com.historytracers.app.ui.screens.WalkingBackwardsFiveStepsScreen
import com.historytracers.app.ui.screens.WalkingBackwardsNewOperationScreen
import com.historytracers.app.ui.screens.WalkingBackwardsBackToOriginScreen
import com.historytracers.app.ui.screens.WalkingBackwardsFromAnotherBeginningScreen
import com.historytracers.app.ui.screens.WalkingBackwardsThinkingScreen
import com.historytracers.app.ui.screens.WalkingBackwardsSignalScreen
import com.historytracers.app.ui.screens.WalkingBackwardsConclusionScreen
import com.historytracers.app.ui.screens.BuildingLikeAMesoamericanIntroScreen
import com.historytracers.app.ui.screens.BuildingLikeAMesoamericanScreen
import com.historytracers.app.ui.screens.BuildingLikeEtruscanRomansIntroScreen
import com.historytracers.app.ui.screens.BuildingLikeEtruscanRomansScreen
import com.historytracers.app.ui.screens.HundredsAndThousandsAppendScreen
import com.historytracers.app.ui.screens.HundredsAndThousandsConclusionScreen
import com.historytracers.app.ui.screens.HundredsAndThousandsContinueScreen
import com.historytracers.app.ui.screens.HundredsAndThousandsIntroScreen
import com.historytracers.app.ui.screens.HundredsAndThousandsModifyScreen
import com.historytracers.app.ui.screens.HundredsAndThousandsNewOldLogicScreen
import com.historytracers.app.ui.screens.HundredsAndThousandsNewOrdersScreen
import com.historytracers.app.ui.screens.HundredsAndThousandsThinkingScreen
import com.historytracers.app.ui.screens.RepresentYouScreen
import com.historytracers.app.ui.screens.EtruscanRomanTensAndNowScreen
import com.historytracers.app.ui.screens.EtruscanRomanTensBetweenScreen
import com.historytracers.app.ui.screens.EtruscanRomanTensConclusionScreen
import com.historytracers.app.ui.screens.EtruscanRomanTensIntroScreen
import com.historytracers.app.ui.screens.EtruscanRomanTensLikeBeforeScreen
import com.historytracers.app.ui.screens.EtruscanRomanTensNothingChangesScreen
import com.historytracers.app.ui.screens.EtruscanRomanTensTenNotOneScreen
import com.historytracers.app.ui.screens.EtruscanRomanTensThinkingScreen
import com.historytracers.app.ui.screens.MesoamericanOrdersAncientCalendarScreen
import com.historytracers.app.ui.screens.MesoamericanOrdersConclusionScreen
import com.historytracers.app.ui.screens.MesoamericanOrdersDifferentIsNotWrongScreen
import com.historytracers.app.ui.screens.MesoamericanOrdersFirstValueScreen
import com.historytracers.app.ui.screens.MesoamericanOrdersIntroScreen
import com.historytracers.app.ui.screens.MesoamericanOrdersItIsNotLikeThisScreen
import com.historytracers.app.ui.screens.MesoamericanOrdersLastValueScreen
import com.historytracers.app.ui.screens.MesoamericanOrdersNextOrdersScreen
import com.historytracers.app.ui.screens.MesoamericanOrdersThinkingScreen
import com.historytracers.app.ui.screens.QuipusIntroScreen
import com.historytracers.app.ui.screens.QuipusOneOfTheFirstScreen
import com.historytracers.app.ui.screens.QuipusHowItWorksScreen
import com.historytracers.app.ui.screens.QuipusSmallNumbersScreen
import com.historytracers.app.ui.screens.QuipusLargeNumbersScreen
import com.historytracers.app.ui.screens.QuipusQuestionScreen
import com.historytracers.app.ui.screens.QuipusConclusionScreen
import com.historytracers.app.ui.screens.PracticingWithQuipusIntroScreen
import com.historytracers.app.ui.screens.PracticingWithQuipusScreen
import com.historytracers.app.ui.screens.SharedOriginIntroScreen
import com.historytracers.app.ui.screens.SharedOriginExpandingScreen
import com.historytracers.app.ui.screens.SharedOriginThinkScreen
import com.historytracers.app.ui.screens.SharedOriginHistoryScreen
import com.historytracers.app.ui.screens.SharedOriginCmbScreen
import com.historytracers.app.ui.screens.SharedOriginContractScreen
import com.historytracers.app.ui.screens.SharedOriginConclusionScreen
import com.historytracers.app.ui.screens.MatterAndEnergyIntroScreen
import com.historytracers.app.ui.screens.MatterAndEnergyTransformationScreen
import com.historytracers.app.ui.screens.MatterAndEnergyLawScreen
import com.historytracers.app.ui.screens.MatterAndEnergyQuestionScreen
import com.historytracers.app.ui.screens.MatterAndEnergyEnergyScreen
import com.historytracers.app.ui.screens.MatterAndEnergyTogetherScreen
import com.historytracers.app.ui.screens.MatterAndEnergyConclusionScreen
import com.historytracers.app.ui.screens.SharingWithWhomIntroScreen
import com.historytracers.app.ui.screens.SharingWithWhomNobodyScreen
import com.historytracers.app.ui.screens.SharingWithWhomThinkScreen
import com.historytracers.app.ui.screens.SharingWithWhomScenarioScreen
import com.historytracers.app.ui.screens.SharingWithWhomEmptyRegionScreen
import com.historytracers.app.ui.screens.SharingWithWhomConclusionScreen
import com.historytracers.app.ui.screens.TheSameResultIntroScreen
import com.historytracers.app.ui.screens.TheSameResultOurBodyScreen
import com.historytracers.app.ui.screens.TheSameResultTheyWereTogetherScreen
import com.historytracers.app.ui.screens.TheSameResultSplittingAgainScreen
import com.historytracers.app.ui.screens.TheSameResultThinkingScreen
import com.historytracers.app.ui.screens.TheSameResultConclusionScreen
import com.historytracers.app.ui.screens.HalfPieceIntroScreen
import com.historytracers.app.ui.screens.HalfPieceOurselvesScreen
import com.historytracers.app.ui.screens.HalfPiecePaperScreen
import com.historytracers.app.ui.screens.HalfPieceRepresentationScreen
import com.historytracers.app.ui.screens.HalfPieceTogetherScreen
import com.historytracers.app.ui.screens.HalfPieceSplitScreen
import com.historytracers.app.ui.screens.HalfPieceThinkingScreen
import com.historytracers.app.ui.screens.HalfPieceSidesScreen
import com.historytracers.app.ui.screens.HalfPieceAnotherScreen
import com.historytracers.app.ui.screens.HalfPieceConclusionScreen
import com.historytracers.app.ui.screens.ExpandingIntroScreen
import com.historytracers.app.ui.screens.ExpandingHandsScreen
import com.historytracers.app.ui.screens.ExpandingSomethingMoreScreen
import com.historytracers.app.ui.screens.ExpandingPlaneScreen
import com.historytracers.app.ui.screens.ExpandingThinkingScreen
import com.historytracers.app.ui.screens.ExpandingDimensionsScreen
import com.historytracers.app.ui.screens.ExpandingConclusionScreen
import com.historytracers.app.ui.screens.GroupingThreesScreen
import com.historytracers.app.ui.screens.UniverseExpansionScreen
import com.historytracers.app.ui.screens.CountingWithBonesIntroScreen
import com.historytracers.app.ui.screens.CountingWithBonesGameScreen
import com.historytracers.app.ui.screens.CountingWithBonesPracticeScreen
import com.historytracers.app.ui.screens.MyHandsCountingScreen
import com.historytracers.app.ui.screens.MyHandsFingersScreen
import com.historytracers.app.ui.screens.MyHandsIntroScreen
import com.historytracers.app.ui.screens.MyHandsQuestionScreen
import com.historytracers.app.ui.screens.SocratesConclusionScreen
import com.historytracers.app.ui.screens.SocratesMotivationScreen
import com.historytracers.app.ui.screens.SocratesPhilosophyScreen
import com.historytracers.app.ui.screens.SocratesQuestionScreen
import com.historytracers.app.ui.screens.SunTzuLearningIntroScreen
import com.historytracers.app.ui.screens.SunTzuLearningWhoWasScreen
import com.historytracers.app.ui.screens.SunTzuLearningMoraleScreen
import com.historytracers.app.ui.screens.SunTzuLearningHeavenScreen
import com.historytracers.app.ui.screens.SunTzuLearningTerrainScreen
import com.historytracers.app.ui.screens.SunTzuLearningCommanderScreen
import com.historytracers.app.ui.screens.SunTzuLearningMethodScreen
import com.historytracers.app.ui.screens.SunTzuLearningThinkingScreen
import com.historytracers.app.ui.screens.SunTzuLearningConclusionScreen
import com.historytracers.app.ui.screens.StreakScreen
import com.historytracers.app.ui.screens.SorobanWritingScreen
import com.historytracers.app.ui.screens.SuanpanWritingScreen
import com.historytracers.app.ui.screens.SchyotyWritingScreen
import com.historytracers.app.ui.screens.LargeNumbersWritingIntroScreen
import com.historytracers.app.ui.screens.LargeNumbersWritingScreen
import com.historytracers.app.ui.screens.AbacusHistoryCalculiScreen
import com.historytracers.app.ui.screens.AbacusHistoryConclusionScreen
import com.historytracers.app.ui.screens.AbacusHistoryIntroScreen
import com.historytracers.app.ui.screens.AbacusHistorySchyotyScreen
import com.historytracers.app.ui.screens.AbacusHistorySimilaritiesScreen
import com.historytracers.app.ui.screens.AbacusHistorySorobanScreen
import com.historytracers.app.ui.screens.AbacusHistorySuanpanScreen
import com.historytracers.app.ui.screens.CalculiScreen
import com.historytracers.app.ui.screens.AroundTheWorldIntroScreen
import com.historytracers.app.ui.screens.AroundTheWorldMathEvolutionScreen
import com.historytracers.app.ui.screens.AroundTheWorldBonesScreen
import com.historytracers.app.ui.screens.AroundTheWorldPracticeBonesScreen
import com.historytracers.app.ui.screens.AroundTheWorldQuipusScreen
import com.historytracers.app.ui.screens.AroundTheWorldPracticeQuipuScreen
import com.historytracers.app.ui.screens.AroundTheWorldMesoamericanScreen
import com.historytracers.app.ui.screens.AroundTheWorldPracticeMesoamericanScreen
import com.historytracers.app.ui.screens.AroundTheWorldCalculiScreen
import com.historytracers.app.ui.screens.AroundTheWorldPracticeCalculiScreen
import com.historytracers.app.ui.screens.AroundTheWorldIndiaScreen
import com.historytracers.app.ui.screens.AroundTheWorldPracticeIndiaScreen
import com.historytracers.app.ui.screens.AroundTheWorldChinaScreen
import com.historytracers.app.ui.screens.AroundTheWorldPracticeSuanpanScreen
import com.historytracers.app.ui.screens.AroundTheWorldYupanaScreen
import com.historytracers.app.ui.screens.AroundTheWorldPracticeYupanaScreen
import com.historytracers.app.ui.screens.AroundTheWorldJapanScreen
import com.historytracers.app.ui.screens.AroundTheWorldPracticeSorobanScreen
import com.historytracers.app.ui.screens.AroundTheWorldRussiaScreen
import com.historytracers.app.ui.screens.AroundTheWorldPracticeSchyotyScreen
import com.historytracers.app.ui.screens.AroundTheWorldConclusionScreen
import com.historytracers.app.ui.screens.AroundTheWorldAdditionIntroScreen
import com.historytracers.app.ui.screens.AroundTheWorldAdditionComplementScreen
import com.historytracers.app.ui.screens.AroundTheWorldAdditionAfricaScreen
import com.historytracers.app.ui.screens.AroundTheWorldAdditionAfricaGameScreen
import com.historytracers.app.ui.screens.AroundTheWorldAdditionQuipuScreen
import com.historytracers.app.ui.screens.AroundTheWorldAdditionQuipuGameScreen
import com.historytracers.app.ui.screens.AroundTheWorldAdditionMesoamericaScreen
import com.historytracers.app.ui.screens.AroundTheWorldAdditionMesoamericaGameScreen
import com.historytracers.app.ui.screens.AroundTheWorldAdditionEuropeScreen
import com.historytracers.app.ui.screens.AroundTheWorldAdditionEuropeGameScreen
import com.historytracers.app.ui.screens.AroundTheWorldAdditionIndiaScreen
import com.historytracers.app.ui.screens.AroundTheWorldAdditionIndiaGameScreen
import com.historytracers.app.ui.screens.AroundTheWorldAdditionChinaScreen
import com.historytracers.app.ui.screens.AroundTheWorldAdditionChinaGameScreen
import com.historytracers.app.ui.screens.AroundTheWorldAdditionYupanaScreen
import com.historytracers.app.ui.screens.AroundTheWorldAdditionYupanaGameScreen
import com.historytracers.app.ui.screens.AroundTheWorldAdditionJapanScreen
import com.historytracers.app.ui.screens.AroundTheWorldAdditionJapanGameScreen
import com.historytracers.app.ui.screens.AroundTheWorldAdditionRussiaScreen
import com.historytracers.app.ui.screens.AroundTheWorldAdditionRussiaGameScreen
import com.historytracers.app.ui.screens.AroundTheWorldAdditionConclusionScreen
import com.historytracers.app.ui.screens.AbacusHistoryThinkingScreen
import com.historytracers.app.ui.screens.PracticingAdditionScreen
import com.historytracers.app.ui.screens.PracticingAdditionIntroScreen
import com.historytracers.app.ui.screens.MultiplicationTableWithAbacusScreen
import com.historytracers.app.ui.screens.MultiplicationTableWithAbacusIntroScreen
import com.historytracers.app.ui.screens.MultiplicationTableHubScreen
import com.historytracers.app.ui.screens.MultiplicationTableEqualSidesIntroductionScreen
import com.historytracers.app.ui.screens.MultiplicationTableEqualSidesLikeYouScreen
import com.historytracers.app.ui.screens.MultiplicationTableEqualSidesThinkingScreen
import com.historytracers.app.ui.screens.MultiplicationTableEqualSidesVisualizingScreen
import com.historytracers.app.ui.screens.MultiplicationTableEqualSidesRuleScreen
import com.historytracers.app.ui.screens.MultiplicationTableEqualSidesReadingRuleScreen
import com.historytracers.app.ui.screens.MultiplicationTableEqualSidesConclusionScreen
import com.historytracers.app.ui.screens.MultiplicationTableDoubleValuesIntroductionScreen
import com.historytracers.app.ui.screens.MultiplicationTableDoubleValuesLikeYouScreen
import com.historytracers.app.ui.screens.MultiplicationTableDoubleValuesThinkingScreen
import com.historytracers.app.ui.screens.MultiplicationTableDoubleValuesVisualizingScreen
import com.historytracers.app.ui.screens.MultiplicationTableDoubleValuesRuleScreen
import com.historytracers.app.ui.screens.MultiplicationTableDoubleValuesReadingRuleScreen
import com.historytracers.app.ui.screens.MultiplicationTableDoubleValuesConclusionScreen
import com.historytracers.app.ui.screens.MultiplicationTableTripleValuesIntroductionScreen
import com.historytracers.app.ui.screens.MultiplicationTableTripleValuesLikeYouScreen
import com.historytracers.app.ui.screens.MultiplicationTableTripleValuesThinkingScreen
import com.historytracers.app.ui.screens.MultiplicationTableTripleValuesCommonScreen
import com.historytracers.app.ui.screens.MultiplicationTableTripleValuesVisualizingScreen
import com.historytracers.app.ui.screens.MultiplicationTableTripleValuesRuleScreen
import com.historytracers.app.ui.screens.MultiplicationTableTripleValuesReadingRuleScreen
import com.historytracers.app.ui.screens.MultiplicationTableTripleValuesConclusionScreen
import com.historytracers.app.ui.screens.MultiplicationTableFirstSquareNumberIntroductionScreen
import com.historytracers.app.ui.screens.MultiplicationTableFirstSquareNumberSquaresScreen
import com.historytracers.app.ui.screens.MultiplicationTableFirstSquareNumberThinkingScreen
import com.historytracers.app.ui.screens.MultiplicationTableFirstSquareNumberTimesTwoScreen
import com.historytracers.app.ui.screens.MultiplicationTableFirstSquareNumberVisualizingScreen
import com.historytracers.app.ui.screens.MultiplicationTableFirstSquareNumberRuleScreen
import com.historytracers.app.ui.screens.MultiplicationTableFirstSquareNumberReadingRuleScreen
import com.historytracers.app.ui.screens.MultiplicationTableFirstSquareNumberConclusionScreen
import com.historytracers.app.ui.screens.MultiplicationTableMyBodyIntroductionScreen
import com.historytracers.app.ui.screens.MultiplicationTableMyBodyScreen
import com.historytracers.app.ui.screens.MultiplicationTableMyBodyThinkingScreen
import com.historytracers.app.ui.screens.MultiplicationTableMyBodyTimesFiveScreen
import com.historytracers.app.ui.screens.MultiplicationTableMyBodyVisualizingScreen
import com.historytracers.app.ui.screens.MultiplicationTableMyBodyRuleScreen
import com.historytracers.app.ui.screens.MultiplicationTableMyBodyReadingRuleScreen
import com.historytracers.app.ui.screens.MultiplicationTableMyBodyConclusionScreen
import com.historytracers.app.ui.screens.MultiplicationTableMultiplyingWithFlowersIntroductionScreen
import com.historytracers.app.ui.screens.MultiplicationTableMultiplyingWithFlowersFlowersScreen
import com.historytracers.app.ui.screens.MultiplicationTableMultiplyingWithFlowersThinkingScreen
import com.historytracers.app.ui.screens.MultiplicationTableMultiplyingWithFlowersTimesTwoScreen
import com.historytracers.app.ui.screens.MultiplicationTableMultiplyingWithFlowersTimesThreeScreen
import com.historytracers.app.ui.screens.MultiplicationTableMultiplyingWithFlowersVisualizingScreen
import com.historytracers.app.ui.screens.MultiplicationTableMultiplyingWithFlowersRuleScreen
import com.historytracers.app.ui.screens.MultiplicationTableMultiplyingWithFlowersReadingRuleScreen
import com.historytracers.app.ui.screens.MultiplicationTableMultiplyingWithFlowersConclusionScreen
import com.historytracers.app.ui.screens.MatchingTablesRulesScreen
import com.historytracers.app.ui.screens.MatchingTablesGameScreen
import com.historytracers.app.ui.screens.MatchingTables67RulesScreen
import com.historytracers.app.ui.screens.MatchingTables67GameScreen
import com.historytracers.app.ui.screens.MatchingTables24RulesScreen
import com.historytracers.app.ui.screens.MatchingTables24GameScreen
import com.historytracers.app.ui.screens.MultiplicationTableWeeksOfLifeIntroductionScreen
import com.historytracers.app.ui.screens.MultiplicationTableWeeksOfLifeWeeksScreen
import com.historytracers.app.ui.screens.MultiplicationTableWeeksOfLifeVisualizingScreen
import com.historytracers.app.ui.screens.MultiplicationTableWeeksOfLifeRuleScreen
import com.historytracers.app.ui.screens.MultiplicationTableWeeksOfLifeFromSixScreen
import com.historytracers.app.ui.screens.MultiplicationTableWeeksOfLifeReadingRuleScreen
import com.historytracers.app.ui.screens.MultiplicationTableWeeksOfLifeConclusionScreen
import com.historytracers.app.ui.screens.MatchingTables248GameScreen
import com.historytracers.app.ui.screens.MatchingTables248RulesScreen
import com.historytracers.app.ui.screens.MatchingTables39GameScreen
import com.historytracers.app.ui.screens.MatchingTables39RulesScreen
import com.historytracers.app.ui.screens.CompleteTheMultiplicationTableGameScreen
import com.historytracers.app.ui.screens.CompleteTheMultiplicationTableRulesScreen
import com.historytracers.app.ui.screens.PracticingMultiplicationByOneDigitNumbersGameScreen
import com.historytracers.app.ui.screens.PracticingMultiplicationByOneDigitNumbersRulesScreen
import com.historytracers.app.ui.screens.PracticingMultiplicationWithTypedValuesGameScreen
import com.historytracers.app.ui.screens.PracticingMultiplicationWithTypedValuesRulesScreen
import com.historytracers.app.ui.screens.PracticingMultiplicationWithChosenNumbersGameScreen
import com.historytracers.app.ui.screens.PracticingMultiplicationWithChosenNumbersRulesScreen
import com.historytracers.app.ui.screens.TheLastConclusionScreen
import com.historytracers.app.ui.screens.TheLastFromThreeScreen
import com.historytracers.app.ui.screens.TheLastIntroductionScreen
import com.historytracers.app.ui.screens.TheLastNonagonScreen
import com.historytracers.app.ui.screens.TheLastReadingRuleScreen
import com.historytracers.app.ui.screens.TheLastRuleScreen
import com.historytracers.app.ui.screens.TheLastVisualizingScreen
import com.historytracers.app.ui.screens.MyFirstCubeConclusionScreen
import com.historytracers.app.ui.screens.MyFirstCubeFromFourScreen
import com.historytracers.app.ui.screens.MyFirstCubeFromTwoScreen
import com.historytracers.app.ui.screens.MyFirstCubeIntroductionScreen
import com.historytracers.app.ui.screens.MyFirstCubeOctagonScreen
import com.historytracers.app.ui.screens.MyFirstCubePolygonScreen
import com.historytracers.app.ui.screens.MyFirstCubeReadingRuleScreen
import com.historytracers.app.ui.screens.MyFirstCubeRuleScreen
import com.historytracers.app.ui.screens.MyFirstCubeVisualizingScreen
import com.historytracers.app.ui.screens.MultiplyingWithGroupsRulesScreen
import com.historytracers.app.ui.screens.MultiplyingWithGroupsGameScreen
import com.historytracers.app.ui.screens.MultiplyingWithGroupsLevel2RulesScreen
import com.historytracers.app.ui.screens.MultiplyingWithGroupsLevel2GameScreen
import com.historytracers.app.ui.screens.MultiplicationTableZeroIntroductionScreen
import com.historytracers.app.ui.screens.MultiplicationTableZeroWhereIsMyFoodScreen
import com.historytracers.app.ui.screens.MultiplicationTableZeroThinkingScreen
import com.historytracers.app.ui.screens.MultiplicationTableZeroVisualizingScreen
import com.historytracers.app.ui.screens.MultiplicationTableZeroRuleScreen
import com.historytracers.app.ui.screens.MultiplicationTableZeroReadingRuleScreen
import com.historytracers.app.ui.screens.MultiplicationTableZeroConclusionScreen
import com.historytracers.app.ui.screens.WhatIsItIntroductionScreen
import com.historytracers.app.ui.screens.WhatIsItTableOf5Screen
import com.historytracers.app.ui.screens.WhatIsItThinkingScreen
import com.historytracers.app.ui.screens.WhatIsItStepByStepScreen
import com.historytracers.app.ui.screens.WhatIsItStep1Screen
import com.historytracers.app.ui.screens.WhatIsItStep2Screen
import com.historytracers.app.ui.screens.WhatIsItConclusionScreen
import com.historytracers.app.ui.screens.MultiplyingWithAbacusScreen
import com.historytracers.app.ui.screens.MultiplyingWithAbacusIntroScreen
import com.historytracers.app.ui.screens.MultiplyingWithAbacusLevel2Screen
import com.historytracers.app.ui.screens.MultiplyingWithAbacusLevel2IntroScreen
import com.historytracers.app.ui.screens.MultiplyingWithoutLimitsScreen
import com.historytracers.app.ui.screens.MultiplyingWithoutLimitsIntroScreen
import com.historytracers.app.ui.screens.SubtractingWithAbacusScreen
import com.historytracers.app.ui.screens.SubtractingWithAbacusIntroScreen
import com.historytracers.app.ui.screens.ReturningWithAbacusBorrowingScreen
import com.historytracers.app.ui.screens.ReturningWithAbacusConclusionScreen
import com.historytracers.app.ui.screens.ReturningWithAbacusIntroScreen
import com.historytracers.app.ui.screens.ReturningWithAbacusOnAbacusScreen
import com.historytracers.app.ui.screens.ReturningWithAbacusPlayScreen
import com.historytracers.app.ui.screens.ReturningWithAbacusThinkingScreen
import com.historytracers.app.ui.screens.ReturningWithAbacusVisualizingScreen
import com.historytracers.app.ui.screens.AddingWithAbacusScreen
import com.historytracers.app.ui.screens.AddingWithAbacusIntroScreen
import com.historytracers.app.ui.screens.ComplementToTenScreen
import com.historytracers.app.ui.screens.ComplementToTenIntroScreen
import com.historytracers.app.ui.screens.AddingLargeNumbersScreen
import com.historytracers.app.ui.screens.AddingLargeNumbersIntroScreen
import com.historytracers.app.ui.screens.CarryingScreen
import com.historytracers.app.ui.screens.CarryingIntroScreen
import com.historytracers.app.ui.screens.CarryOrNotCarryIntroScreen
import com.historytracers.app.ui.screens.CarryOrNotCarryScreen
import com.historytracers.app.ui.screens.AdvancingAndComplementingComplementScreen
import com.historytracers.app.ui.screens.AdvancingAndComplementingConclusionScreen
import com.historytracers.app.ui.screens.AdvancingAndComplementingExercisingScreen
import com.historytracers.app.ui.screens.AdvancingAndComplementingIntroScreen
import com.historytracers.app.ui.screens.AdvancingAndComplementingLimitScreen
import com.historytracers.app.ui.screens.AdvancingAndComplementingOurselvesScreen
import com.historytracers.app.ui.screens.AdvancingAndComplementingThinkingScreen
import com.historytracers.app.ui.screens.RelationshipScreen
import com.historytracers.app.ui.screens.ExercisingMultiplicationL2Screen
import com.historytracers.app.ui.screens.YupanaScreen
import com.historytracers.app.ui.screens.PracticingAdditionYupanaScreen
import com.historytracers.app.ui.screens.PracticingMultiplicationYupanaScreen
import com.historytracers.app.ui.screens.PracticingSubtractionYupanaScreen
import com.historytracers.app.ui.screens.HandsOnYupanaScreen
import com.historytracers.app.ui.screens.DrawingToCountScreen
import com.historytracers.app.ui.screens.IskayMovementScreen
import com.historytracers.app.ui.screens.KimsaMovementScreen
import com.historytracers.app.ui.screens.PisqaMovementScreen
import com.historytracers.app.ui.screens.PichanaMovementScreen
import com.historytracers.app.ui.screens.CarryingInAdditionAddingScreen
import com.historytracers.app.ui.screens.CarryingInAdditionConclusionScreen
import com.historytracers.app.ui.screens.CarryingInAdditionHiddenZeroScreen
import com.historytracers.app.ui.screens.CarryingInAdditionIdentityScreen
import com.historytracers.app.ui.screens.CarryingInAdditionIntroScreen
import com.historytracers.app.ui.screens.CarryingInAdditionQuestionScreen
import com.historytracers.app.ui.screens.CarryingInAdditionZeroInHandsScreen
import com.historytracers.app.ui.screens.AddingSameNumbersIntroScreen
import com.historytracers.app.ui.screens.AddingSameNumbersBodyScreen
import com.historytracers.app.ui.screens.AddingSameNumbersThinkScreen
import com.historytracers.app.ui.screens.AddingSameNumbersCountOneScreen
import com.historytracers.app.ui.screens.AddingSameNumbersCountFiveScreen
import com.historytracers.app.ui.screens.AddingSameNumbersQuestionScreen
import com.historytracers.app.ui.screens.AddingSameNumbersNewSignScreen
import com.historytracers.app.ui.screens.AddingSameNumbersConclusionScreen
import com.historytracers.app.ui.screens.TheResultIsScreen
import com.historytracers.app.ui.screens.InversionIntroScreen
import com.historytracers.app.ui.screens.DrawingTheTableOfZeroIntroScreen
import com.historytracers.app.ui.screens.DrawingTheTableOfZeroRuleScreen
import com.historytracers.app.ui.screens.DrawingTheTableOfZeroTableScreen
import com.historytracers.app.ui.screens.DrawingTheTableOfZeroDrawingScreen
import com.historytracers.app.ui.screens.DrawingTheTableOfZeroQuestionScreen
import com.historytracers.app.ui.screens.DrawingTheTableOfZeroFlatLineScreen
import com.historytracers.app.ui.screens.DrawingTheTableOfZeroConclusionScreen
import com.historytracers.app.ui.screens.DrawingTheTableOfOneIntroScreen
import com.historytracers.app.ui.screens.DrawingTheTableOfOneRuleScreen
import com.historytracers.app.ui.screens.DrawingTheTableOfOneDrawingScreen
import com.historytracers.app.ui.screens.DrawingTheTableOfOneQuestionScreen
import com.historytracers.app.ui.screens.DrawingTheTableOfOneBoxesScreen
import com.historytracers.app.ui.screens.DrawingTheTableOfOneConnectScreen
import com.historytracers.app.ui.screens.DrawingTheTableOfOneConclusionScreen
import com.historytracers.app.ui.screens.InversionSquaresGoingUpScreen
import com.historytracers.app.ui.screens.InversionSquaresLyingDownScreen
import com.historytracers.app.ui.screens.InversionQuestionScreen
import com.historytracers.app.ui.screens.InversionOrderScreen
import com.historytracers.app.ui.screens.InversionConclusionScreen
import com.historytracers.app.ui.screens.KinkinMovementScreen
import com.historytracers.app.ui.screens.LargeNumbersAppScreen
import com.historytracers.app.ui.screens.LargeNumbersConclusionScreen
import com.historytracers.app.ui.screens.LargeNumbersGrowingScreen
import com.historytracers.app.ui.screens.LargeNumbersIntroScreen
import com.historytracers.app.ui.screens.LargeNumbersPatternScreen
import com.historytracers.app.ui.screens.LargeNumbersQuipuScreen
import com.historytracers.app.ui.screens.MultiplyingWithYupanaConclusionScreen
import com.historytracers.app.ui.screens.MultiplyingWithYupanaFirstValuesScreen
import com.historytracers.app.ui.screens.MultiplyingWithYupanaIntroScreen
import com.historytracers.app.ui.screens.MultiplyingWithYupanaNextStepScreen
import com.historytracers.app.ui.screens.MultiplyingWithYupanaOrganizingScreen
import com.historytracers.app.ui.screens.MultiplyingWithYupanaProcessScreen
import com.historytracers.app.ui.screens.MultiplyingWithYupanaThinkingScreen
import com.historytracers.app.ui.screens.ReverseMovementCancellationScreen
import com.historytracers.app.ui.screens.ReverseMovementConclusionScreen
import com.historytracers.app.ui.screens.ReverseMovementIntroScreen
import com.historytracers.app.ui.screens.ReverseMovementIskayScreen
import com.historytracers.app.ui.screens.ReverseMovementKimsaScreen
import com.historytracers.app.ui.screens.ReverseMovementPichanaScreen
import com.historytracers.app.ui.screens.ReverseMovementPisqaScreen
import com.historytracers.app.ui.screens.ReverseMovementQuestionScreen
import com.historytracers.app.ui.screens.OrderOfAdditionCommutativeScreen
import com.historytracers.app.ui.screens.OrderOfAdditionConclusionScreen
import com.historytracers.app.ui.screens.OrderOfAdditionIntroScreen
import com.historytracers.app.ui.screens.OrderOfAdditionQuestionScreen
import com.historytracers.app.ui.screens.OrderOfAdditionWhereScreen
import com.historytracers.app.ui.screens.PracticingAdditionPracticeScreen
import com.historytracers.app.ui.screens.PracticingAdditionRoadScreen
import com.historytracers.app.ui.screens.PracticingAdditionTypedGameScreen
import com.historytracers.app.ui.screens.PracticingAdditionTypedIntroScreen
import com.historytracers.app.ui.screens.PracticingAdditionChosenGameScreen
import com.historytracers.app.ui.screens.SunTzuAdditionCommanderScreen
import com.historytracers.app.ui.screens.SunTzuAdditionConclusionScreen
import com.historytracers.app.ui.screens.SunTzuAdditionHeavenScreen
import com.historytracers.app.ui.screens.SunTzuAdditionIntroScreen
import com.historytracers.app.ui.screens.SunTzuAdditionMethodScreen
import com.historytracers.app.ui.screens.SunTzuAdditionMoraleScreen
import com.historytracers.app.ui.screens.SunTzuAdditionTerrainScreen
import com.historytracers.app.ui.screens.PlayingWithAxiomsGameScreen
import com.historytracers.app.ui.screens.MesoamericanSymbolsConclusionScreen
import com.historytracers.app.ui.screens.MesoamericanSymbolsIntroScreen
import com.historytracers.app.ui.screens.MesoamericanSymbolsSystemScreen
import com.historytracers.app.ui.screens.MesoamericanSymbolsThinkingScreen
import com.historytracers.app.ui.screens.MesoamericanSymbolsThreeScreen
import com.historytracers.app.ui.screens.MesoamericanSymbolsVerticalScreen
import com.historytracers.app.ui.screens.MesoamericanSymbolsWriteScreen
import com.historytracers.app.ui.screens.MesoamericanSymbolsZeroScreen
import com.historytracers.app.ui.screens.OvercomingLimitsConclusionScreen
import com.historytracers.app.ui.screens.OvercomingLimitsIntroScreen
import com.historytracers.app.ui.screens.OvercomingLimitsLastFootScreen
import com.historytracers.app.ui.screens.OvercomingLimitsLogicScreen
import com.historytracers.app.ui.screens.OvercomingLimitsNextFiveScreen
import com.historytracers.app.ui.screens.OvercomingLimitsPreviousNumbersScreen
import com.historytracers.app.ui.screens.QuipuOnTheYupanaIntroScreen
import com.historytracers.app.ui.screens.QuipuOnTheYupanaScreen
import com.historytracers.app.ui.screens.RoadToSomewhereScreen
import com.historytracers.app.ui.screens.RunningAmongNumbersAddingScreen
import com.historytracers.app.ui.screens.RunningAmongNumbersConclusionScreen
import com.historytracers.app.ui.screens.RunningAmongNumbersIntroScreen
import com.historytracers.app.ui.screens.RunningAmongNumbersQuestionScreen
import com.historytracers.app.ui.screens.RunningAmongNumbersReconstructionScreen
import com.historytracers.app.ui.screens.RunningAmongNumbersTempleScreen
import com.historytracers.app.ui.screens.RunningAndGrowingScreen
import com.historytracers.app.ui.screens.WalkAmongNumbersAxesScreen
import com.historytracers.app.ui.screens.WalkAmongNumbersConclusionScreen
import com.historytracers.app.ui.screens.WalkAmongNumbersHandsScreen
import com.historytracers.app.ui.screens.WalkAmongNumbersIncaRoadsScreen
import com.historytracers.app.ui.screens.WalkAmongNumbersIntroScreen
import com.historytracers.app.ui.screens.WalkAmongNumbersQuestionScreen
import com.historytracers.app.ui.screens.WalkAmongNumbersRoadsScreen
import com.historytracers.app.ui.screens.TextOrNumberBorrowingScreen
import com.historytracers.app.ui.screens.TextOrNumberConclusionScreen
import com.historytracers.app.ui.screens.TextOrNumberIntroScreen
import com.historytracers.app.ui.screens.TextOrNumberMemoryScreen
import com.historytracers.app.ui.screens.TextOrNumberOriginScreen
import com.historytracers.app.ui.screens.TextOrNumberThinkingScreen
import com.historytracers.app.ui.screens.TextOrNumberTodayScreen
import com.historytracers.app.ui.screens.TextOrNumberWhatWeSeeScreen
import com.historytracers.app.ui.screens.MissingNumbersConclusionScreen
import com.historytracers.app.ui.screens.MissingNumbersDifferentSymbolsScreen
import com.historytracers.app.ui.screens.MissingNumbersIntroScreen
import com.historytracers.app.ui.screens.MissingNumbersLackOfEvidenceScreen
import com.historytracers.app.ui.screens.MissingNumbersNextNumbersScreen
import com.historytracers.app.ui.screens.MissingNumbersNumberTenScreen
import com.historytracers.app.ui.screens.MissingNumbersOneByOneScreen
import com.historytracers.app.ui.screens.MissingNumbersThinkingScreen
import com.historytracers.app.ui.screens.IPreferThisConclusionScreen
import com.historytracers.app.ui.screens.IPreferThisIntroScreen
import com.historytracers.app.ui.screens.IPreferThisNumberBeforeScreen
import com.historytracers.app.ui.screens.IPreferThisNumberFourScreen
import com.historytracers.app.ui.screens.IPreferThisNumberNineScreen
import com.historytracers.app.ui.screens.IPreferThisOrientationScreen
import com.historytracers.app.ui.screens.IPreferThisThinkingScreen
import com.historytracers.app.notification.NotificationHelper
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation() {
    val context = LocalContext.current
    val preferences = remember { UserPreferences(context) }
    val language by preferences.language.collectAsState(initial = "en-US")
    val breakTime by preferences.breakTime.collectAsState(initial = 15)
    val skinColor by preferences.skinColor.collectAsState(initial = "#A5672C")
    val calendar by preferences.calendar.collectAsState(initial = "gregorian")
    val scope = rememberCoroutineScope()
    val simpleRoutes = setOf("subjects", "language_is_continuous", "filling_spaces", "continuity_intro", "continuity_first_step", "continuity_fractionating", "continuity_splitting", "continuity_filling", "continuity_trying", "continuity_thinking", "continuity_between", "continuity_conclusion", "copying_nature_intro", "copying_nature_small", "copying_nature_pieces", "copying_nature_tula", "copying_nature_athens", "copying_nature_thinking", "copying_nature_comparing", "copying_nature_conclusion", "new_frontiers_intro", "new_frontiers_first_step", "new_frontiers_notation", "new_frontiers_comparing", "new_frontiers_thinking", "new_frontiers_closer", "new_frontiers_next_interval", "new_frontiers_conclusion", "greater_or_smaller_real_rules", "greater_or_smaller_real_game", "my_name_is_intro", "my_name_is_why", "my_name_is_known", "my_name_is_new_names", "my_name_is_tenth", "my_name_is_thinking", "my_name_is_hundredth", "my_name_is_conclusion", "my_nickname_is_intro", "my_nickname_is_together", "my_nickname_is_large", "my_nickname_is_small", "my_nickname_is_ruler", "my_nickname_is_thinking", "my_nickname_is_kitchen", "my_nickname_is_alone", "my_nickname_is_conclusion", "sequence_game_decimal_order_rules", "sequence_game_decimal_order_tip", "sequence_game_decimal_order_families", "sequence_game_decimal_order_game", "physics", "human_history", "literature_and_facts", "which_source_intro", "which_source_primary", "which_source_altar", "which_source_dna", "which_source_thinking", "which_source_compare", "which_source_references", "which_source_ideas", "which_source_practicing", "which_source_conclusion", "first_humans_intro", "first_humans_layers", "first_humans_digging", "first_humans_sapiens", "first_humans_neanderthals", "first_humans_denisovans", "first_humans_floresiensis", "first_humans_thinking", "first_humans_erectus", "first_humans_habilis", "first_humans_rudolfensis", "first_humans_conclusion", "middle_east_archaeology_king_list", "middle_east_archaeology_rules", "middle_east_archaeology_game", "mesoamerican_archaeology_altar_q", "mesoamerican_archaeology_rules", "mesoamerican_archaeology_game", "are_you_my_father_parents", "are_you_my_father_ancestors", "are_you_my_father_names", "are_you_my_father_rules", "are_you_my_father_game", "our_surname_relatives", "our_surname_different", "our_surname_moving", "our_surname_women", "our_surname_words", "our_surname_rules", "our_surname_game", "reviewing_intro", "reviewing_authors", "reviewing_detectives", "reviewing_people", "reviewing_question", "reviewing_science", "reviewing_story", "reviewing_conclusion", "scientific_method", "which_method_intro", "which_method_written", "which_method_thinking", "which_method_recipe", "which_method_anyone_can_check", "which_method_conclusion", "ibn_al_haytham_intro", "ibn_al_haytham_how_we_see", "ibn_al_haytham_every_step", "ibn_al_haytham_dark_room", "ibn_al_haytham_thinking", "ibn_al_haytham_measure", "ibn_al_haytham_conclusion", "the_method_intro", "the_method_three_steps", "the_method_describe", "the_method_predict", "the_method_organize", "the_method_keep_or_reject", "the_method_light_room", "the_method_room_keep", "the_method_thinking", "the_method_conclusion", "practicing_method_intro", "practicing_method_describe", "practicing_method_check", "practicing_method_organize", "practicing_method_read_table", "practicing_method_keep_or_reject", "practicing_method_related", "practicing_method_conclusion", "nothing_is_forever_intro", "nothing_is_forever_remember", "nothing_is_forever_new_way", "nothing_is_forever_transform", "nothing_is_forever_homeomorphism", "nothing_is_forever_thinking", "nothing_is_forever_both_are_right", "nothing_is_forever_conclusion", "chemistry", "index", "multiplication_table_hub", "multiplication_table_with_abacus_intro", "multiplication_table_with_abacus", "multiplication_table_zero_introduction", "multiplication_table_zero_where_is_my_food", "multiplication_table_zero_thinking", "multiplication_table_zero_visualizing", "multiplication_table_zero_rule", "multiplication_table_zero_reading_rule", "multiplication_table_zero_conclusion", "multiplication_table_equal_sides_introduction", "multiplication_table_equal_sides_like_you", "multiplication_table_equal_sides_thinking", "multiplication_table_equal_sides_visualizing", "multiplication_table_equal_sides_rule", "multiplication_table_equal_sides_reading_rule", "multiplication_table_equal_sides_conclusion", "multiplication_table_double_values_introduction", "multiplication_table_double_values_like_you", "multiplication_table_double_values_thinking", "multiplication_table_double_values_visualizing", "multiplication_table_double_values_rule", "multiplication_table_double_values_reading_rule", "multiplication_table_double_values_conclusion", "multiplication_table_triple_values_introduction", "multiplication_table_triple_values_like_you", "multiplication_table_triple_values_thinking", "multiplication_table_triple_values_common", "multiplication_table_triple_values_visualizing", "multiplication_table_triple_values_rule", "multiplication_table_triple_values_reading_rule", "multiplication_table_triple_values_conclusion", "multiplication_table_first_square_number_introduction", "multiplication_table_first_square_number_squares", "multiplication_table_first_square_number_thinking", "multiplication_table_first_square_number_times_two", "multiplication_table_first_square_number_visualizing", "multiplication_table_first_square_number_rule", "multiplication_table_first_square_number_reading_rule", "multiplication_table_first_square_number_conclusion", "multiplication_table_my_body_introduction", "multiplication_table_my_body", "multiplication_table_my_body_thinking", "multiplication_table_my_body_times_five", "multiplication_table_my_body_visualizing", "multiplication_table_my_body_rule", "multiplication_table_my_body_reading_rule", "multiplication_table_my_body_conclusion", "multiplication_table_multiplying_with_flowers_introduction", "multiplication_table_multiplying_with_flowers_flowers", "multiplication_table_multiplying_with_flowers_thinking", "multiplication_table_multiplying_with_flowers_times_two", "multiplication_table_multiplying_with_flowers_times_three", "multiplication_table_multiplying_with_flowers_visualizing", "multiplication_table_multiplying_with_flowers_rule", "multiplication_table_multiplying_with_flowers_reading_rule", "multiplication_table_multiplying_with_flowers_conclusion", "multiplication_table_matching_tables_rules", "multiplication_table_matching_tables_game", "multiplication_table_matching_tables_67_rules", "multiplication_table_matching_tables_67_game", "multiplication_table_matching_tables_24_rules", "multiplication_table_matching_tables_24_game", "multiplication_table_matching_tables_248_rules", "multiplication_table_matching_tables_248_game", "multiplication_table_matching_tables_39_rules", "multiplication_table_matching_tables_39_game", "multiplication_table_complete_rules", "multiplication_table_complete_game", "multiplication_table_practicing_one_digit_rules", "multiplication_table_practicing_one_digit_game", "multiplication_table_typed_values_rules", "multiplication_table_typed_values_game", "multiplication_table_chosen_numbers_rules", "multiplication_table_chosen_numbers_game", "the_last_introduction", "the_last_nonagon", "the_last_visualizing", "the_last_rule", "the_last_from_three", "the_last_reading_rule", "the_last_conclusion", "multiplication_table_weeks_of_life_introduction", "multiplication_table_weeks_of_life_weeks", "multiplication_table_weeks_of_life_visualizing", "multiplication_table_weeks_of_life_rule", "multiplication_table_weeks_of_life_from_six", "multiplication_table_weeks_of_life_reading_rule", "multiplication_table_weeks_of_life_conclusion", "my_first_cube_introduction", "my_first_cube_polygon", "my_first_cube_octagon", "my_first_cube_visualizing", "my_first_cube_rule", "my_first_cube_from_two", "my_first_cube_from_four", "my_first_cube_reading_rule", "my_first_cube_conclusion", "multiplying_with_groups_rules", "multiplying_with_groups_game", "multiplying_with_groups_level2_rules", "multiplying_with_groups_level2_game", "what_is_it_introduction","what_is_it_table_of_5", "what_is_it_thinking", "what_is_it_step_by_step", "what_is_it_step_1", "what_is_it_step_2", "what_is_it_conclusion", "who_am_i", "running_and_growing", "i_am_not_like_you", "equality_intro", "equality_question", "equality_equal", "equality_expanding", "equality_in_general", "equality_conclusion", "totally_equal_intro", "totally_equal_question", "totally_equal_sign", "totally_equal_exercise", "totally_equal_conclusion", "historical_equality_intro", "historical_equality_mapping", "historical_equality_objects", "historical_equality_question", "historical_equality_evidence", "historical_equality_conclusion", "historical_equality_pyramids_intro", "historical_equality_pyramids_definition", "historical_equality_pyramids_mesoamerica", "historical_equality_pyramids_question", "historical_equality_pyramids_look_alike", "historical_equality_pyramids_precision", "historical_equality_pyramids_conclusion", "equal_same_group_different_intro", "equal_same_group_different", "first_steps", "sequence_game", "sequence_game_orders", "sequence_game_families", "building_game", "socrates", "socrates_question", "socrates_motivation", "socrates_conclusion", "sun_tzu_learning_intro", "sun_tzu_learning_who_was", "sun_tzu_learning_morale", "sun_tzu_learning_heaven", "sun_tzu_learning_terrain", "sun_tzu_learning_commander", "sun_tzu_learning_method", "sun_tzu_learning_thinking", "sun_tzu_learning_conclusion", "learning_in_layers_intro", "learning_in_layers_toy", "learning_in_layers_stages", "learning_in_layers_question", "learning_in_layers_playing", "learning_in_layers_conclusion", "how_do_i_learn_intro", "how_do_i_learn_comparisons", "how_do_i_learn_question", "how_do_i_learn_horizon", "how_do_i_learn_chart", "how_do_i_learn_chart_understanding", "how_do_i_learn_decision", "my_hands", "my_hands_question", "my_hands_counting", "my_hands_fingers", "my_hands_conclusion", "my_body", "my_body_feet_question", "my_body_feet", "my_body_everything_question", "my_body_improvement", "my_body_conclusion", "first_hands", "first_hands_question", "first_hands_knowledge", "first_hands_habilis", "first_hands_reflection", "first_hands_counting", "first_hands_conclusion", "first_voice", "first_voice_voice", "first_voice_reflection", "first_voice_difference", "first_voice_conclusion", "drawing_and_couting_intro", "drawing_and_couting_circles", "drawing_and_couting_rectangles", "drawing_and_couting_mesoamericans", "drawing_and_couting_question", "drawing_and_couting_examples", "drawing_and_couting_conclusion", "numbers_intro", "numbers_origin", "numbers_question", "numbers_equal", "numbers_visualizing", "numbers_conclusion", "family_part1_intro", "family_part1_orders", "family_part1_order", "family_part1_altar", "family_part1_continuity", "family_part1_stages", "family_part1_rule", "family_part1_conclusion", "natural_families_part2_intro", "natural_families_part2_question", "natural_families_part2_logic", "natural_families_part2_orders_question", "natural_families_part2_copan", "natural_families_part2_naming", "natural_families_part2_billion_question", "natural_families_part2_conclusion", "the_zero_intro", "the_zero_what_is", "the_zero_intuitive", "the_zero_number", "the_zero_question", "the_zero_conclusion", "workout", "road_to_somewhere", "walk_among_numbers_intro", "walk_among_numbers_roads", "walk_among_numbers_inca_roads", "walk_among_numbers_axes", "walk_among_numbers_hands", "walk_among_numbers_question", "walk_among_numbers_conclusion", "carrying_in_addition_intro", "carrying_in_addition_adding", "carrying_in_addition_hidden_zero", "carrying_in_addition_question", "carrying_in_addition_identity", "carrying_in_addition_zero_in_hands", "carrying_in_addition_conclusion", "adding_same_numbers_intro", "adding_same_numbers_body", "adding_same_numbers_think", "adding_same_numbers_count_one", "adding_same_numbers_count_five", "adding_same_numbers_question", "adding_same_numbers_new_sign", "adding_same_numbers_conclusion", "the_result_is", "inversion_intro", "inversion_squares_going_up", "inversion_squares_lying_down", "inversion_question", "inversion_order", "inversion_conclusion", "order_of_addition_intro", "order_of_addition_where", "order_of_addition_commutative", "order_of_addition_question", "order_of_addition_conclusion", "playing_with_axioms_game", "running_among_numbers_intro", "running_among_numbers_temple", "running_among_numbers_reconstruction", "running_among_numbers_adding", "running_among_numbers_question", "running_among_numbers_conclusion", "abacus", "yupana", "settings", "about", "is_it_free", "streak", "clap", "feet_and_hands", "congratulation", "exercising_addition", "soroban_writing", "suanpan_writing", Screen.SchyotyWriting.route, "large_numbers_writing_intro", "large_numbers_writing", "abacus_history_intro", "abacus_history_suanpan", "abacus_history_soroban", "abacus_history_thinking", "abacus_history_similarities", "abacus_history_schyoty", "abacus_history_calculi", "abacus_history_conclusion", "practicing_addition_intro", "practicing_addition", "practicing_addition_road", "carry_or_not_carry_intro", "carry_or_not_carry_game", "advancing_and_complementing_intro", "advancing_and_complementing_complement", "advancing_and_complementing_ourselves", "advancing_and_complementing_limit", "advancing_and_complementing_exercising", "advancing_and_complementing_thinking", "advancing_and_complementing_conclusion", "multiplying_with_abacus_intro", "multiplying_with_abacus", "multiplying_with_abacus_level2_intro", "multiplying_with_abacus_level2", "multiplying_without_limits_intro", "multiplying_without_limits", "carrying_intro", "carrying", "subtracting_with_abacus_intro", "subtracting_with_abacus", "returning_with_abacus_intro", "returning_with_abacus_visualizing", "returning_with_abacus_thinking", "returning_with_abacus_borrowing", "returning_with_abacus_on_abacus", "returning_with_abacus_play", "returning_with_abacus_conclusion", "adding_with_abacus_intro", "adding_with_abacus", "complement_to_ten_intro", "complement_to_ten", "adding_large_numbers_intro", "adding_large_numbers", "relationship", "exercising_multiplication_l2", "practicing_addition_yupana", "practicing_multiplication_yupana", "hands_on_yupana", "drawing_to_count", "iskay_movement", "kimsa_movement", "pisqa_movement", "pichana_movement", "kinkin_movement", "toward_infinity_maximum", "toward_infinity_law", "toward_infinity_without_limits", "toward_infinity_symbol", "toward_infinity_direction", "toward_infinity_conclusion", "limits_min_max_between_both", "limits_min_max_question", "limits_min_max_tending", "limits_min_max_hands", "limits_min_max_conclusion", "where_are_they_intro", "where_are_they_in_us", "where_are_they_in_texts", "where_are_they_ages", "where_are_they_question", "where_are_they_wrong", "where_are_they_species", "where_are_they_universe", "where_are_they_conclusion", "where_are_we_from", "odd_or_even_game", "odd_or_even_class_intro", "odd_or_even_class_perfect_division", "odd_or_even_class_remaining", "odd_or_even_class_division", "odd_or_even_class_thinking", "odd_or_even_class_odd_even", "odd_or_even_class_conclusion", "shared_origin_intro", "shared_origin_expanding", "shared_origin_think", "shared_origin_history", "shared_origin_cmb",            "shared_origin_contract", "shared_origin_conclusion", "matter_and_energy_intro",
           "matter_and_energy_transformation", "matter_and_energy_law", "matter_and_energy_question",
           "matter_and_energy_energy", "matter_and_energy_together", "matter_and_energy_conclusion",
           "sharing_with_whom_intro", "sharing_with_whom_nobody", "sharing_with_whom_think",
           "sharing_with_whom_scenario", "sharing_with_whom_empty_region", "sharing_with_whom_conclusion",
           "the_same_result_intro", "the_same_result_our_body", "the_same_result_they_were_together",
           "the_same_result_splitting_again", "the_same_result_thinking", "the_same_result_conclusion",
           "half_piece_intro", "half_piece_ourselves", "half_piece_paper", "half_piece_representation",
           "half_piece_together", "half_piece_split", "half_piece_thinking", "half_piece_sides",
           "half_piece_another", "half_piece_conclusion",
            "expanding_intro", "expanding_hands", "expanding_something_more",
            "expanding_plane", "expanding_thinking", "expanding_dimensions",
            "expanding_conclusion",
            "grouping_threes",
           "quipus_intro", "quipus_one_of_the_first", "quipus_how_it_works", "quipus_small_numbers",
           "quipus_large_numbers", "quipus_question", "quipus_conclusion",
           "practicing_with_quipus_intro",
           "practicing_with_quipus",
           "quipu_on_the_yupana_intro",
           "quipu_on_the_yupana",
           "mesoamerican_symbols_intro", "mesoamerican_symbols_system", "mesoamerican_symbols_three",
           "mesoamerican_symbols_zero", "mesoamerican_symbols_write", "mesoamerican_symbols_thinking",
           "mesoamerican_symbols_vertical", "mesoamerican_symbols_conclusion",
           "overcoming_limits_intro", "overcoming_limits_previous", "overcoming_limits_next_five",
           "overcoming_limits_logic", "overcoming_limits_last_foot", "overcoming_limits_conclusion",
           "large_numbers_intro", "large_numbers_quipu", "large_numbers_growing",
           "large_numbers_pattern", "large_numbers_app", "large_numbers_conclusion",
           "counting_with_bones_intro", "counting_with_bones_game", "counting_with_bones_practice", "universe_expansion", "another_way_to_count", "returning", "long_division", "division_and_remainder_intro", "division_and_remainder", "writing_the_quotient_intro", "writing_the_quotient", "writing_quotient_and_remainder_intro", "writing_quotient_and_remainder", "choosing_dividend_and_divisor_intro", "choosing_dividend_and_divisor", "division_recipe_intro", "division_recipe_product", "division_recipe_representations", "division_recipe_thinking", "division_recipe_connection", "division_recipe_hidden_element", "division_recipe_slight_difference", "division_recipe_conclusion", "extended_division_recipe_intro", "extended_division_recipe_table", "extended_division_recipe_thinking", "extended_division_recipe_step_by_step", "extended_division_recipe_explanation", "extended_division_recipe_conclusion", "measuring",
           "multiplication_and_division_relationship_intro",
           "multiplication_and_division_relationship_grouping",
           "multiplication_and_division_relationship_visualizing",
           "multiplication_and_division_relationship_thinking",
           "multiplication_and_division_relationship_two_children",
           "multiplication_and_division_relationship_six_children",
           "multiplication_and_division_relationship_sharing",
           "multiplication_and_division_relationship_conclusion",
           "bigger_or_smaller_intro", "bigger_or_smaller_ruler", "bigger_or_smaller_after",
           "bigger_or_smaller_before", "bigger_or_smaller_thinking", "bigger_or_smaller_same_logic",
           "bigger_or_smaller_conclusion", "greater_or_smaller_game",
           "measuring_one_direction_intro", "measuring_one_direction_steps",
           "measuring_one_direction_example", "measuring_one_direction_thinking",
           "measuring_one_direction_comparing", "measuring_one_direction_conclusion",
            "measuring_two_directions_intro", "measuring_two_directions_steps",
            "measuring_two_directions_example", "measuring_two_directions_thinking",
            "measuring_two_directions_comparing", "measuring_two_directions_practice",
            "measuring_two_directions_conclusion",
           "walking_backwards_intro", "walking_backwards_remembering", "walking_backwards_five_steps",
           "walking_backwards_new_operation", "walking_backwards_back_to_origin",
           "walking_backwards_from_another_beginning", "walking_backwards_thinking",
           "walking_backwards_signal", "walking_backwards_conclusion",
           Screen.ComplementAndSubtractionIntro.route,
           Screen.ComplementAndSubtractionComplement.route,
           Screen.ComplementAndSubtractionOrders.route,
           Screen.ComplementAndSubtractionTogether.route,
           Screen.ComplementAndSubtractionUnits.route,
           Screen.ComplementAndSubtractionResult.route,
           Screen.ComplementAndSubtractionQuestion.route,
           Screen.ComplementAndSubtractionBorrow.route,
           Screen.ComplementAndSubtractionConclusion.route,
           Screen.PracticingSubtraction.route,
           Screen.PracticingSubtractionTyped.route,
           Screen.PracticingSubtractionChosen.route,
           Screen.SunTzuSubtractionIntro.route,
           Screen.SunTzuSubtractionMorale.route,
           Screen.SunTzuSubtractionHeaven.route,
           Screen.SunTzuSubtractionTerrain.route,
           Screen.SunTzuSubtractionCommander.route,
           Screen.SunTzuSubtractionMethod.route,
           Screen.SunTzuSubtractionPractice.route,
           Screen.BuildingLikeAMesoamericanIntro.route, Screen.BuildingLikeAMesoamerican.route,
           Screen.BuildingLikeEtruscanRomansIntro.route, Screen.BuildingLikeEtruscanRomans.route,
           Screen.MesoamericanOrdersIntro.route, Screen.MesoamericanOrdersFirstValue.route,
           Screen.MesoamericanOrdersLastValue.route, Screen.MesoamericanOrdersAncientCalendar.route,
           Screen.MesoamericanOrdersDifferent.route, Screen.MesoamericanOrdersNextOrders.route,
           Screen.MesoamericanOrdersThinking.route, Screen.MesoamericanOrdersNotLikeThis.route,
           Screen.MesoamericanOrdersConclusion.route,
           Screen.TextOrNumberIntro.route, Screen.TextOrNumberMemory.route,
           Screen.TextOrNumberToday.route, Screen.TextOrNumberOrigin.route,
           Screen.TextOrNumberWhatWeSee.route, Screen.TextOrNumberThinking.route,
           Screen.TextOrNumberBorrowing.route, Screen.TextOrNumberConclusion.route,
           Screen.MissingNumbersIntro.route, Screen.MissingNumbersOneByOne.route,
           Screen.MissingNumbersDifferentSymbols.route, Screen.MissingNumbersNextNumbers.route,
           Screen.MissingNumbersThinking.route, Screen.MissingNumbersLackOfEvidence.route,
           Screen.MissingNumbersNumberTen.route, Screen.MissingNumbersConclusion.route,
           Screen.IPreferThisIntro.route, Screen.IPreferThisNumberBefore.route,
           Screen.IPreferThisNumberFour.route, Screen.IPreferThisNumberNine.route,
           Screen.IPreferThisThinking.route, Screen.IPreferThisOrientation.route,
           Screen.IPreferThisConclusion.route,
           Screen.EtruscanRomanTensIntro.route, Screen.EtruscanRomanTensLikeBefore.route,
           Screen.EtruscanRomanTensBetween.route, Screen.EtruscanRomanTensNothingChanges.route,
            Screen.EtruscanRomanTensThinking.route, Screen.EtruscanRomanTensTenNotOne.route,
            Screen.EtruscanRomanTensAndNow.route, Screen.EtruscanRomanTensConclusion.route,
            Screen.HundredsAndThousandsIntro.route, Screen.HundredsAndThousandsAppend.route,
            Screen.HundredsAndThousandsNewOrders.route, Screen.HundredsAndThousandsThinking.route,
            Screen.HundredsAndThousandsContinue.route, Screen.HundredsAndThousandsModify.route,
              Screen.HundredsAndThousandsNewOldLogic.route, Screen.HundredsAndThousandsConclusion.route,
               Screen.IRepresentYou.route,
               Screen.MultiplyingWithYupanaIntro.route, Screen.MultiplyingWithYupanaFirstValues.route,
               Screen.MultiplyingWithYupanaNextStep.route, Screen.MultiplyingWithYupanaOrganizing.route,
               Screen.MultiplyingWithYupanaThinking.route, Screen.MultiplyingWithYupanaProcess.route,
               Screen.MultiplyingWithYupanaConclusion.route,
               Screen.ReverseMovementIntro.route, Screen.ReverseMovementIskay.route,
               Screen.ReverseMovementKimsa.route, Screen.ReverseMovementPisqa.route,
               Screen.ReverseMovementPichana.route, Screen.ReverseMovementCancellation.route,
               Screen.ReverseMovementQuestion.route, Screen.ReverseMovementConclusion.route,
               Screen.PracticingSubtractionYupana.route,
               Screen.Calculi.route,
               Screen.AroundTheWorldIntro.route, Screen.AroundTheWorldMathEvolution.route,
               Screen.AroundTheWorldBones.route, Screen.AroundTheWorldPracticeBones.route,
               Screen.AroundTheWorldQuipus.route, Screen.AroundTheWorldPracticeQuipu.route,
               Screen.AroundTheWorldMesoamerican.route, Screen.AroundTheWorldPracticeMesoamerican.route,
               Screen.AroundTheWorldCalculi.route, Screen.AroundTheWorldPracticeCalculi.route,
               Screen.AroundTheWorldIndia.route, Screen.AroundTheWorldPracticeIndia.route,
               Screen.AroundTheWorldChina.route, Screen.AroundTheWorldPracticeSuanpan.route,
               Screen.AroundTheWorldYupana.route, Screen.AroundTheWorldPracticeYupana.route,
               Screen.AroundTheWorldJapan.route, Screen.AroundTheWorldPracticeSoroban.route,
               Screen.AroundTheWorldRussia.route, Screen.AroundTheWorldPracticeSchyoty.route,
               Screen.AroundTheWorldConclusion.route,
               Screen.AroundTheWorldAdditionIntro.route, Screen.AroundTheWorldAdditionComplement.route,
               Screen.AroundTheWorldAdditionAfrica.route, Screen.AroundTheWorldAdditionAfricaGame.route,
               Screen.AroundTheWorldAdditionQuipu.route, Screen.AroundTheWorldAdditionQuipuGame.route,
               Screen.AroundTheWorldAdditionMesoamerica.route, Screen.AroundTheWorldAdditionMesoamericaGame.route,
               Screen.AroundTheWorldAdditionEurope.route, Screen.AroundTheWorldAdditionEuropeGame.route,
               Screen.AroundTheWorldAdditionIndia.route, Screen.AroundTheWorldAdditionIndiaGame.route,
               Screen.AroundTheWorldAdditionChina.route, Screen.AroundTheWorldAdditionChinaGame.route,
               Screen.AroundTheWorldAdditionYupana.route, Screen.AroundTheWorldAdditionYupanaGame.route,
               Screen.AroundTheWorldAdditionJapan.route, Screen.AroundTheWorldAdditionJapanGame.route,
               Screen.AroundTheWorldAdditionRussia.route, Screen.AroundTheWorldAdditionRussiaGame.route,
               Screen.AroundTheWorldAdditionConclusion.route,
               Screen.SunTzuAdditionIntro.route, Screen.SunTzuAdditionMorale.route,
               Screen.SunTzuAdditionHeaven.route, Screen.SunTzuAdditionTerrain.route,
               Screen.SunTzuAdditionCommander.route, Screen.SunTzuAdditionMethod.route,
               Screen.SunTzuAdditionConclusion.route,
               Screen.PracticingAdditionPractice.route, Screen.PracticingAdditionRoad.route,
               Screen.PracticingAdditionTypedIntro.route, Screen.PracticingAdditionTypedGame.route,
                Screen.PracticingAdditionChosenGame.route,
               Screen.LatestAddition.route,
               Screen.DrawingTheTableOfZeroIntro.route, Screen.DrawingTheTableOfZeroRule.route,
               Screen.DrawingTheTableOfZeroTable.route, Screen.DrawingTheTableOfZeroDrawing.route,
               Screen.DrawingTheTableOfZeroQuestion.route, Screen.DrawingTheTableOfZeroFlatLine.route,
               Screen.DrawingTheTableOfZeroConclusion.route,
               Screen.DrawingTheTableOfOneIntro.route, Screen.DrawingTheTableOfOneRule.route,
               Screen.DrawingTheTableOfOneDrawing.route, Screen.DrawingTheTableOfOneQuestion.route,
               Screen.DrawingTheTableOfOneBoxes.route, Screen.DrawingTheTableOfOneConnect.route,
               Screen.DrawingTheTableOfOneConclusion.route)
    // Routes saved by older builds that were later renamed or removed.
    val legacyRoutes = mapOf("multiplication_table" to Screen.MultiplicationTableWithAbacus.route)
    val onboardingRoutes = setOf(Screen.Welcome.route, Screen.OnboardingConfig.route)
    var startDest by remember { mutableStateOf<String?>(null) }
    var savedScore by remember { mutableStateOf<Int?>(null) }

    LaunchedEffect(Unit) {
        preferences.migrateMovedYupanaLessonsToAnotherWayToCount()
        preferences.migrateMovedAbacusLessonsToAnotherWayToCount()
        preferences.migrateMovedSelfAwarenessLessonsToWhoAmI()
        preferences.migrateDriveLinkPreferences()
        val onboarded = preferences.onboardingCompleted.first()
        if (!onboarded) {
            preferences.initDefaultLanguage()
        }
        preferences.lastRoute.first().let { saved ->
            startDest = when {
                !onboarded -> Screen.Welcome.route
                saved == Screen.Index.route -> Screen.Subjects.route
                saved in legacyRoutes -> legacyRoutes.getValue(saved)
                saved in simpleRoutes -> saved
                else -> Screen.Subjects.route
            }
        }
        savedScore = preferences.score.first()
    }

    if (startDest == null || savedScore == null) return

    var counter by remember { mutableIntStateOf(savedScore!!) }

    LaunchedEffect(counter) {
        preferences.setScore(counter)
    }

    // Keep the displayed score aligned with any score restored/merged by Drive sync.
    LaunchedEffect(Unit) {
        preferences.score.collect { stored ->
            if (stored > counter) counter = stored
        }
    }

    // Revision last uploaded by the foreground sync below; null when unknown.
    val lastSyncedRevisionHolder = remember { mutableStateOf<Int?>(null) }
    var lastSyncedRevision by lastSyncedRevisionHolder

    // When the app goes to the background, upload any progress the debounced sync below
    // has not uploaded yet, so a lesson finished right before closing (or uninstalling)
    // the app is not lost. WorkManager keeps the upload alive after the process dies.
    val lifecycleOwner = LocalLifecycleOwner.current
    val backgroundSyncScope = rememberCoroutineScope()
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event != Lifecycle.Event.ON_STOP) return@LifecycleEventObserver
            backgroundSyncScope.launch {
                if (!preferences.driveSyncEnabled.first()) return@launch
                if (preferences.driveSyncAccount.first().isBlank()) return@launch
                if (preferences.syncRevision.first() == lastSyncedRevision) return@launch
                DriveSyncWorker.enqueue(context.applicationContext)
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    // Drive sync: merge once when it becomes enabled, then debounce changes to any
    // backed-up preference (not only the score) into another merge+upload.
    LaunchedEffect(Unit) {
        preferences.driveSyncEnabled.collectLatest { enabled ->
            if (!enabled) return@collectLatest
            lastSyncedRevision = null
            // Background syncs cannot show the reset dialog or the age screen; tell the
            // user once per session that the backup waits for them in Settings.
            var resetChoiceNoticeShown = false
            var ageCheckNoticeShown = false
            fun notifyIfSettingsActionNeeded(result: DriveSyncResult) {
                val strings = settingsScreenStringsForLanguage(language)
                val message = when {
                    result.error == DriveSyncError.RESET_CONFIRMATION_REQUIRED &&
                        !resetChoiceNoticeShown -> {
                        resetChoiceNoticeShown = true
                        strings.driveSyncResetChoiceNeeded
                    }
                    result.error == DriveSyncError.AGE_CHECK_REQUIRED &&
                        !ageCheckNoticeShown -> {
                        ageCheckNoticeShown = true
                        strings.driveSyncAgeCheckNeeded
                    }
                    else -> null
                }
                if (message != null) {
                    Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                }
            }
            if (preferences.driveSyncAccount.first().isNotBlank()) {
                val revision = preferences.syncRevision.first()
                val result = DriveSyncManager(context).syncNow(preferences)
                if (result.success) lastSyncedRevision = revision
                notifyIfSettingsActionNeeded(result)
            }
            preferences.syncRevision.collect { revision ->
                if (revision == lastSyncedRevision) return@collect
                delay(5_000)
                if (preferences.driveSyncAccount.first().isNotBlank()) {
                    val revisionBeforeSync = preferences.syncRevision.first()
                    val result = DriveSyncManager(context).syncNow(preferences)
                    if (result.success) lastSyncedRevision = revisionBeforeSync
                    notifyIfSettingsActionNeeded(result)
                }
            }
        }
    }

    var breakStartTime by remember { mutableLongStateOf(System.currentTimeMillis() / 1000L) }
    var showBreakDialog by remember { mutableStateOf(false) }

    LaunchedEffect(breakStartTime, breakTime) {
        if (breakStartTime == 0L) return@LaunchedEffect
        while (true) {
            delay(1000)
            if ((System.currentTimeMillis() / 1000L) - breakStartTime >= breakTime * 60L) {
                showBreakDialog = true
                break
            }
        }
    }

    val streakCount by preferences.streakCount.collectAsState(initial = 0)
    val completedDates by preferences.completedDates.collectAsState(initial = emptySet())
    val streakDays by preferences.streakDays.collectAsState(initial = emptySet())
    val reminderEnabled by preferences.reminderEnabled.collectAsState(initial = true)
    val reminderHour by preferences.reminderHour.collectAsState(initial = 18)
    val reminderMinute by preferences.reminderMinute.collectAsState(initial = 0)
    val onboardingCompleted by preferences.onboardingCompleted.collectAsState(initial = false)

    // Android 13+ silently drops the daily reminder until POST_NOTIFICATIONS is granted.
    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { }
    fun requestNotificationPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
            != PackageManager.PERMISSION_GRANTED
        ) {
            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }
    // Ask once after onboarding; this also reaches users who onboarded before the request
    // existed. Later requests only happen when the user turns the reminder on.
    LaunchedEffect(onboardingCompleted) {
        if (onboardingCompleted &&
            preferences.reminderEnabled.first() &&
            !preferences.notificationPermissionRequested.first()
        ) {
            preferences.setNotificationPermissionRequested()
            requestNotificationPermissionIfNeeded()
        }
    }

    val uiStrings = uiStringsForLanguage(language)
    val hts = hubTitleStringsForLanguage(language)
    val latestAdditionStrings = latestAdditionScreenStringsForLanguage(language)

    val startDestination = startDest!!

    val navController = rememberNavController()
    val drawerState = rememberDrawerState(DrawerValue.Closed)

    val navigateFromDrawer: (String) -> Unit = { route ->
        navController.navigate(route) { launchSingleTop = true }
    }

    val navigateBackToExisting: (String) -> Unit = { route ->
        if (!navController.popBackStack(route, false)) {
            navController.navigate(route) { launchSingleTop = true }
        }
    }

    val firstStepsScrollState = remember { ScrollState(0) }
    val workoutScrollState = remember { ScrollState(0) }
    val abacusScrollState = remember { ScrollState(0) }
    val yupanaScrollState = remember { ScrollState(0) }
    val anotherWayToCountScrollState = remember { ScrollState(0) }
    val roadToSomewhereScrollState = remember { ScrollState(0) }
    val whereAreWeFromScrollState = remember { ScrollState(0) }
    val multiplicationTableScrollState = remember { ScrollState(0) }
    val whoAmIScrollState = remember { ScrollState(0) }
    val hubScrollStates = rememberHubScrollStates(preferences)

    // For each hub, read the saved offset and apply it to the ScrollState before
    // starting the collector that persists later changes. Starting the collector
    // first would emit the initial 0 and overwrite the stored position.
    LaunchedEffect(Unit) {
        val saved = preferences.firstStepsScroll.first()
        if (saved > 0) firstStepsScrollState.scrollTo(saved)
        snapshotFlow { firstStepsScrollState.value }
            .collect { preferences.setFirstStepsScroll(it) }
    }
    LaunchedEffect(Unit) {
        val saved = preferences.workoutScroll.first()
        if (saved > 0) workoutScrollState.scrollTo(saved)
        snapshotFlow { workoutScrollState.value }
            .collect { preferences.setWorkoutScroll(it) }
    }
    LaunchedEffect(Unit) {
        val saved = preferences.abacusScroll.first()
        if (saved > 0) abacusScrollState.scrollTo(saved)
        snapshotFlow { abacusScrollState.value }
            .collect { preferences.setAbacusScroll(it) }
    }
    LaunchedEffect(Unit) {
        val saved = preferences.yupanaScroll.first()
        if (saved > 0) yupanaScrollState.scrollTo(saved)
        snapshotFlow { yupanaScrollState.value }
            .collect { preferences.setYupanaScroll(it) }
    }
    LaunchedEffect(Unit) {
        val saved = preferences.anotherWayToCountScroll.first()
        if (saved > 0) anotherWayToCountScrollState.scrollTo(saved)
        snapshotFlow { anotherWayToCountScrollState.value }
            .collect { preferences.setAnotherWayToCountScroll(it) }
    }
    LaunchedEffect(Unit) {
        val saved = preferences.roadToSomewhereScroll.first()
        if (saved > 0) roadToSomewhereScrollState.scrollTo(saved)
        snapshotFlow { roadToSomewhereScrollState.value }
            .collect { preferences.setRoadToSomewhereScroll(it) }
    }
    LaunchedEffect(Unit) {
        val saved = preferences.whereAreWeFromScroll.first()
        if (saved > 0) whereAreWeFromScrollState.scrollTo(saved)
        snapshotFlow { whereAreWeFromScrollState.value }
            .collect { preferences.setWhereAreWeFromScroll(it) }
    }
    LaunchedEffect(Unit) {
        val saved = preferences.multiplicationTableScroll.first()
        if (saved > 0) multiplicationTableScrollState.scrollTo(saved)
        snapshotFlow { multiplicationTableScrollState.value }
            .collect { preferences.setMultiplicationTableScroll(it) }
    }
    LaunchedEffect(Unit) {
        val saved = preferences.whoAmIScroll.first()
        if (saved > 0) whoAmIScrollState.scrollTo(saved)
        // Persist once scrolling pauses instead of on every pixel change. The
        // latest offset is still flushed when the hub is left (see below).
        snapshotFlow { whoAmIScrollState.value }
            .distinctUntilChanged()
            .collectLatest { offset ->
                delay(300)
                preferences.setWhoAmIScroll(offset)
            }
    }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Flush the latest WhoAmI hub offset when the screen leaves, so a scroll that
    // ended inside the debounce window above is still saved.
    var wasOnWhoAmI by remember { mutableStateOf(false) }
    LaunchedEffect(currentRoute) {
        val onWhoAmI = currentRoute == Screen.WhoAmI.route
        if (wasOnWhoAmI && !onWhoAmI) {
            preferences.setWhoAmIScroll(whoAmIScrollState.value)
        }
        wasOnWhoAmI = onWhoAmI
    }

    LaunchedEffect(currentRoute) {
        val route = currentRoute
        if (route != null && route in simpleRoutes) {
            preferences.setLastRoute(route)
        }
    }

    LaunchedEffect(reminderEnabled, reminderHour, reminderMinute, language) {
        NotificationHelper.scheduleAlarm(
            context, reminderEnabled, reminderHour, reminderMinute,
            uiStrings.common.reminderTitle, uiStrings.common.reminderMessage
        )
    }

    CompositionLocalProvider(
        LocalUiStrings provides uiStrings,
        LocalAppLanguage provides language,
        LocalAppCalendar provides calendar
    ) {
        ModalNavigationDrawer(
            drawerState = drawerState,
            gesturesEnabled = currentRoute !in onboardingRoutes,
            drawerContent = {
                ModalDrawerSheet {
                    // Scrolls so every item (About Us, Close) stays reachable in landscape.
                    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                        Spacer(Modifier.padding(top = 24.dp))
                        Text(
                            text = "History Tracers",
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier.padding(16.dp)
                        )
                        Divider()
                        NavigationDrawerItem(
                            icon = { Icon(Icons.Default.Home, contentDescription = null) },
                            label = { Text(uiStrings.common.home) },
                            selected = currentRoute == Screen.Subjects.route,
                            onClick = {
                                if (!navController.popBackStack(Screen.Subjects.route, false)) {
                                    navController.navigate(Screen.Subjects.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                                scope.launch { drawerState.close() }
                            }
                        )
                        NavigationDrawerItem(
                            icon = { Icon(Icons.Default.Settings, contentDescription = null) },
                            label = { Text(uiStrings.common.settings) },
                            selected = currentRoute == Screen.Settings.route,
                            onClick = {
                                navigateFromDrawer(Screen.Settings.route)
                                scope.launch { drawerState.close() }
                            }
                        )
                        NavigationDrawerItem(
                            icon = { Icon(Icons.Default.LocalFireDepartment, contentDescription = null) },
                            label = { Text(uiStrings.common.streak) },
                            selected = currentRoute == Screen.Streak.route,
                            onClick = {
                                navigateFromDrawer(Screen.Streak.route)
                                scope.launch { drawerState.close() }
                            }
                        )
                        NavigationDrawerItem(
                            icon = { Icon(Icons.Default.NewReleases, contentDescription = null) },
                            label = { Text(latestAdditionStrings.title) },
                            selected = currentRoute == Screen.LatestAddition.route,
                            onClick = {
                                navigateFromDrawer(Screen.LatestAddition.route)
                                scope.launch { drawerState.close() }
                            }
                        )
                        Divider()
                        NavigationDrawerItem(
                            icon = { Icon(Icons.Default.Star, contentDescription = null) },
                            label = { Text(hts.isItFree) },
                            selected = currentRoute == Screen.IsItFree.route,
                            onClick = {
                                navigateFromDrawer(Screen.IsItFree.route)
                                scope.launch { drawerState.close() }
                            }
                        )
                        NavigationDrawerItem(
                            icon = { Icon(Icons.Default.Info, contentDescription = null) },
                            label = { Text(hts.aboutUs) },
                            selected = currentRoute == Screen.About.route,
                            onClick = {
                                navigateFromDrawer(Screen.About.route)
                                scope.launch { drawerState.close() }
                            }
                        )
                        Divider()
                        NavigationDrawerItem(
                            icon = { Icon(Icons.Default.Close, contentDescription = null) },
                            label = { Text(uiStrings.common.close) },
                            selected = false,
                            onClick = {
                                (context as? android.app.Activity)?.finishAndRemoveTask()
                            }
                        )
                                    }
                }
            }
        ) {
            Scaffold(
                topBar = {
                    if (currentRoute !in onboardingRoutes) {
                        val appBarNavigationIcon: @Composable () -> Unit = {
                                IconButton(onClick = {
                                    scope.launch {
                                        if (drawerState.isOpen) drawerState.close()
                                        else drawerState.open()
                                    }
                                }) {
                                    Icon(Icons.Default.Menu, contentDescription = uiStrings.common.menu)
                                }
                        }
                        val appBarActions: @Composable RowScope.() -> Unit = {
                                Text(
                                    text = counter.toString(),
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Spacer(Modifier.padding(end = 4.dp))
                                Icon(
                                    Icons.Default.Psychology,
                                    contentDescription = null,
                                    modifier = Modifier.size(24.dp),
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Spacer(Modifier.padding(end = 8.dp))
                                Text(
                                    text = streakCount.toString(),
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Spacer(Modifier.padding(end = 4.dp))
                                Icon(
                                    Icons.Default.LocalFireDepartment,
                                    contentDescription = null,
                                    modifier = Modifier.size(24.dp),
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Spacer(Modifier.padding(end = 12.dp))
                        }
                        if (isLandscapeWindow()) {
                            // Landscape leaves little height: a slim bar instead of the 64 dp TopAppBar.
                            Surface(color = MaterialTheme.colorScheme.surface) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .windowInsetsPadding(TopAppBarDefaults.windowInsets)
                                        .height(CompactAppBarHeight)
                                        .padding(start = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    appBarNavigationIcon()
                                    Spacer(Modifier.weight(1f))
                                    appBarActions()
                                }
                            }
                        } else {
                            TopAppBar(
                                title = {},
                                navigationIcon = appBarNavigationIcon,
                                actions = appBarActions
                            )
                        }
                    }
                }
            ) { padding ->
                NavHost(
                    navController = navController,
                    startDestination = startDestination,
                    modifier = Modifier.padding(padding)
                ) {
                    composable(Screen.Welcome.route) {
                        WelcomeScreen(
                            onNavigateNext = { navController.navigate(Screen.OnboardingConfig.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.OnboardingConfig.route) {
                        SettingsScreen(
                            currentLanguage = language,
                            currentBreakTime = breakTime,
                            currentSkinColor = skinColor,
                            currentCalendar = calendar,
                            onLanguageChanged = { lang ->
                                scope.launch { preferences.setLanguage(lang) }
                            },
                            onBreakTimeChanged = { minutes ->
                                scope.launch { preferences.setBreakTime(minutes) }
                            },
                            onSkinColorChanged = { color ->
                                scope.launch { preferences.setSkinColor(color) }
                            },
                            onCalendarChanged = { cal ->
                                scope.launch { preferences.setCalendar(cal) }
                            },
                            onScoreSynced = { synced ->
                                if (synced > counter) counter = synced
                            },
                            onNavigateBack = { navController.popBackStack() },
                            onStartLearning = {
                                scope.launch {
                                    preferences.setOnboardingCompleted()
                                    navController.navigate(Screen.Subjects.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.Subjects.route) {
                        SubjectsScreen(
                            onNavigateToFundamentals = {
                                navController.navigate(Screen.Index.route) { launchSingleTop = true }
                            },
                            onNavigateToLanguageIsContinuous = {
                                navController.navigate(Screen.LanguageIsContinuous.route) { launchSingleTop = true }
                            },
                            onNavigateToPhysics = {
                                navController.navigate(Screen.Physics.route) { launchSingleTop = true }
                            },
                            onNavigateToChemistry = {
                                navController.navigate(Screen.Chemistry.route) { launchSingleTop = true }
                            },
                            onNavigateToHumanHistory = {
                                navController.navigate(Screen.HumanHistory.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.LanguageIsContinuous.route) {
                        LanguageIsContinuousScreen(
                            scrollState = hubScrollStates.getValue(HubScroll.LANGUAGE_IS_CONTINUOUS),
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Subjects.route, false)) {
                                    navController.navigate(Screen.Subjects.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToFillingSpaces = {
                                navController.navigate(Screen.FillingSpaces.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.FillingSpaces.route) {
                        FillingSpacesScreen(
                            scrollState = hubScrollStates.getValue(HubScroll.FILLING_SPACES),
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateToCongratulation = { navController.navigate(Screen.Congratulation.route) { launchSingleTop = true } },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.LanguageIsContinuous.route, false)) {
                                    navController.navigate(Screen.LanguageIsContinuous.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToContinuity = {
                                navController.navigate(Screen.ContinuityIntro.route) { launchSingleTop = true }
                            },
                            onNavigateToCopyingNature = {
                                navController.navigate(Screen.CopyingNatureIntro.route) { launchSingleTop = true }
                            },
                            onNavigateToNewFrontiers = {
                                navController.navigate(Screen.NewFrontiersIntro.route) { launchSingleTop = true }
                            },
                            onNavigateToGreaterOrSmallerReal = {
                                navController.navigate(Screen.GreaterOrSmallerRealRules.route) { launchSingleTop = true }
                            },
                            onNavigateToMyNameIs = {
                                navController.navigate(Screen.MyNameIsIntro.route) { launchSingleTop = true }
                            },
                            onNavigateToMyNicknameIs = {
                                navController.navigate(Screen.MyNicknameIsIntro.route) { launchSingleTop = true }
                            },
                            onNavigateToSequenceGameDecimalOrder = {
                                navController.navigate(Screen.SequenceGameDecimalOrderRules.route) { launchSingleTop = true }
                            }
                        )
                    }
                    // Classes of The Language Is Continuous > Filling Spaces.
                    val fillingSpacesClassBack: () -> Unit = {
                        navController.popBackToOrigin(
                            Screen.FillingSpaces.route,
                            fallback = Screen.FillingSpaces.route
                        )
                    }
                    composable(Screen.ContinuityIntro.route) {
                        ContinuityIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigateNext = { navController.navigate(Screen.ContinuityFirstStep.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ContinuityFirstStep.route) {
                        ContinuityFirstStepScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.ContinuityIntro.route) },
                            onNavigateNext = { navController.navigate(Screen.ContinuityFractionating.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ContinuityFractionating.route) {
                        ContinuityFractionatingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.ContinuityFirstStep.route) },
                            onNavigateNext = { navController.navigate(Screen.ContinuitySplitting.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ContinuitySplitting.route) {
                        ContinuitySplittingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.ContinuityFractionating.route) },
                            onNavigateNext = { navController.navigate(Screen.ContinuityFilling.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ContinuityFilling.route) {
                        ContinuityFillingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.ContinuitySplitting.route) },
                            onNavigateNext = { navController.navigate(Screen.ContinuityTrying.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ContinuityTrying.route) {
                        ContinuityTryingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.ContinuityFilling.route) },
                            onNavigateNext = { navController.navigate(Screen.ContinuityThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ContinuityThinking.route) {
                        ContinuityThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.ContinuityTrying.route) },
                            onNavigateNext = { navController.navigate(Screen.ContinuityBetween.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ContinuityBetween.route) {
                        ContinuityBetweenScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.ContinuityThinking.route) },
                            onNavigateNext = { navController.navigate(Screen.ContinuityConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ContinuityConclusion.route) {
                        ContinuityConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.ContinuityBetween.route) },
                            onNavigateToFillingSpaces = {
                                if (!navController.popBackStack(Screen.FillingSpaces.route, false)) {
                                    navController.navigate(Screen.FillingSpaces.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.CopyingNatureIntro.route) {
                        CopyingNatureIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigateNext = { navController.navigate(Screen.CopyingNatureSmall.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.CopyingNatureSmall.route) {
                        CopyingNatureSmallScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.CopyingNatureIntro.route) },
                            onNavigateNext = { navController.navigate(Screen.CopyingNaturePieces.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.CopyingNaturePieces.route) {
                        CopyingNaturePiecesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.CopyingNatureSmall.route) },
                            onNavigateNext = { navController.navigate(Screen.CopyingNatureTula.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.CopyingNatureTula.route) {
                        CopyingNatureTulaScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.CopyingNaturePieces.route) },
                            onNavigateNext = { navController.navigate(Screen.CopyingNatureAthens.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.CopyingNatureAthens.route) {
                        CopyingNatureAthensScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.CopyingNatureTula.route) },
                            onNavigateNext = { navController.navigate(Screen.CopyingNatureThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.CopyingNatureThinking.route) {
                        CopyingNatureThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.CopyingNatureAthens.route) },
                            onNavigateNext = { navController.navigate(Screen.CopyingNatureComparing.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.CopyingNatureComparing.route) {
                        CopyingNatureComparingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.CopyingNatureThinking.route) },
                            onNavigateNext = { navController.navigate(Screen.CopyingNatureConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.CopyingNatureConclusion.route) {
                        CopyingNatureConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.CopyingNatureComparing.route) },
                            onNavigateToFillingSpaces = {
                                if (!navController.popBackStack(Screen.FillingSpaces.route, false)) {
                                    navController.navigate(Screen.FillingSpaces.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.NewFrontiersIntro.route) {
                        NewFrontiersIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigateNext = { navController.navigate(Screen.NewFrontiersFirstStep.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.NewFrontiersFirstStep.route) {
                        NewFrontiersFirstStepScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.NewFrontiersIntro.route) },
                            onNavigateNext = { navController.navigate(Screen.NewFrontiersNotation.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.NewFrontiersNotation.route) {
                        NewFrontiersNotationScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.NewFrontiersFirstStep.route) },
                            onNavigateNext = { navController.navigate(Screen.NewFrontiersComparing.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.NewFrontiersComparing.route) {
                        NewFrontiersComparingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.NewFrontiersNotation.route) },
                            onNavigateNext = { navController.navigate(Screen.NewFrontiersThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.NewFrontiersThinking.route) {
                        NewFrontiersThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.NewFrontiersComparing.route) },
                            onNavigateNext = { navController.navigate(Screen.NewFrontiersCloser.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.NewFrontiersCloser.route) {
                        NewFrontiersCloserScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.NewFrontiersThinking.route) },
                            onNavigateNext = { navController.navigate(Screen.NewFrontiersNextInterval.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.NewFrontiersNextInterval.route) {
                        NewFrontiersNextIntervalScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.NewFrontiersCloser.route) },
                            onNavigateNext = { navController.navigate(Screen.NewFrontiersConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.NewFrontiersConclusion.route) {
                        NewFrontiersConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.NewFrontiersNextInterval.route) },
                            onNavigateToFillingSpaces = {
                                if (!navController.popBackStack(Screen.FillingSpaces.route, false)) {
                                    navController.navigate(Screen.FillingSpaces.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.GreaterOrSmallerRealRules.route) {
                        GreaterOrSmallerRealRulesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigateNext = { navController.navigate(Screen.GreaterOrSmallerRealGame.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.GreaterOrSmallerRealGame.route) {
                        GreaterOrSmallerRealGameScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.GreaterOrSmallerRealRules.route) },
                            onNavigateToFillingSpaces = {
                                if (!navController.popBackStack(Screen.FillingSpaces.route, false)) {
                                    navController.navigate(Screen.FillingSpaces.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.MyNameIsIntro.route) {
                        MyNameIsIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigateNext = { navController.navigate(Screen.MyNameIsWhy.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MyNameIsWhy.route) {
                        MyNameIsWhyScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.MyNameIsIntro.route) },
                            onNavigateNext = { navController.navigate(Screen.MyNameIsKnown.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MyNameIsKnown.route) {
                        MyNameIsKnownScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.MyNameIsWhy.route) },
                            onNavigateNext = { navController.navigate(Screen.MyNameIsNewNames.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MyNameIsNewNames.route) {
                        MyNameIsNewNamesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.MyNameIsKnown.route) },
                            onNavigateNext = { navController.navigate(Screen.MyNameIsTenth.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MyNameIsTenth.route) {
                        MyNameIsTenthScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.MyNameIsNewNames.route) },
                            onNavigateNext = { navController.navigate(Screen.MyNameIsThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MyNameIsThinking.route) {
                        MyNameIsThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.MyNameIsTenth.route) },
                            onNavigateNext = { navController.navigate(Screen.MyNameIsHundredth.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MyNameIsHundredth.route) {
                        MyNameIsHundredthScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.MyNameIsThinking.route) },
                            onNavigateNext = { navController.navigate(Screen.MyNameIsConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MyNameIsConclusion.route) {
                        MyNameIsConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.MyNameIsHundredth.route) },
                            onNavigateToFillingSpaces = {
                                if (!navController.popBackStack(Screen.FillingSpaces.route, false)) {
                                    navController.navigate(Screen.FillingSpaces.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.MyNicknameIsIntro.route) {
                        MyNicknameIsIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigateNext = { navController.navigate(Screen.MyNicknameIsTogether.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MyNicknameIsTogether.route) {
                        MyNicknameIsTogetherScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.MyNicknameIsIntro.route) },
                            onNavigateNext = { navController.navigate(Screen.MyNicknameIsLarge.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MyNicknameIsLarge.route) {
                        MyNicknameIsLargeScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.MyNicknameIsTogether.route) },
                            onNavigateNext = { navController.navigate(Screen.MyNicknameIsSmall.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MyNicknameIsSmall.route) {
                        MyNicknameIsSmallScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.MyNicknameIsLarge.route) },
                            onNavigateNext = { navController.navigate(Screen.MyNicknameIsRuler.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MyNicknameIsRuler.route) {
                        MyNicknameIsRulerScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.MyNicknameIsSmall.route) },
                            onNavigateNext = { navController.navigate(Screen.MyNicknameIsThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MyNicknameIsThinking.route) {
                        MyNicknameIsThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.MyNicknameIsRuler.route) },
                            onNavigateNext = { navController.navigate(Screen.MyNicknameIsKitchen.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MyNicknameIsKitchen.route) {
                        MyNicknameIsKitchenScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.MyNicknameIsThinking.route) },
                            onNavigateNext = { navController.navigate(Screen.MyNicknameIsAlone.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MyNicknameIsAlone.route) {
                        MyNicknameIsAloneScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.MyNicknameIsKitchen.route) },
                            onNavigateNext = { navController.navigate(Screen.MyNicknameIsConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MyNicknameIsConclusion.route) {
                        MyNicknameIsConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.MyNicknameIsAlone.route) },
                            onNavigateToFillingSpaces = {
                                if (!navController.popBackStack(Screen.FillingSpaces.route, false)) {
                                    navController.navigate(Screen.FillingSpaces.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.SequenceGameDecimalOrderRules.route) {
                        SequenceGameDecimalOrderRulesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigateNext = { navController.navigate(Screen.SequenceGameDecimalOrderTip.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SequenceGameDecimalOrderTip.route) {
                        SequenceGameDecimalOrderTipScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.SequenceGameDecimalOrderRules.route) },
                            onNavigateNext = { navController.navigate(Screen.SequenceGameDecimalOrderFamilies.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SequenceGameDecimalOrderFamilies.route) {
                        SequenceGameDecimalOrderFamiliesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.SequenceGameDecimalOrderTip.route) },
                            onNavigateNext = { navController.navigate(Screen.SequenceGameDecimalOrderGame.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SequenceGameDecimalOrderGame.route) {
                        SequenceGameDecimalOrderGameScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = fillingSpacesClassBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.SequenceGameDecimalOrderFamilies.route) },
                            onNavigateToFillingSpaces = {
                                if (!navController.popBackStack(Screen.FillingSpaces.route, false)) {
                                    navController.navigate(Screen.FillingSpaces.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.Physics.route) {
                        PhysicsScreen(
                            scrollState = hubScrollStates.getValue(HubScroll.PHYSICS),
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Subjects.route, false)) {
                                    navController.navigate(Screen.Subjects.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToScientificMethod = {
                                navController.navigate(Screen.ScientificMethod.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.HumanHistory.route) {
                        HumanHistoryScreen(
                            scrollState = hubScrollStates.getValue(HubScroll.HUMAN_HISTORY),
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Subjects.route, false)) {
                                    navController.navigate(Screen.Subjects.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToLiteratureAndFacts = {
                                navController.navigate(Screen.LiteratureAndFacts.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.LiteratureAndFacts.route) {
                        LiteratureAndFactsScreen(
                            scrollState = hubScrollStates.getValue(HubScroll.LITERATURE_AND_FACTS),
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateToCongratulation = { navController.navigate(Screen.Congratulation.route) { launchSingleTop = true } },
                            onNavigateToWhichSource = {
                                navController.navigate(Screen.WhichSourceIntro.route) { launchSingleTop = true }
                            },
                            onNavigateToFirstHumans = {
                                navController.navigate(Screen.FirstHumansIntro.route) { launchSingleTop = true }
                            },
                            onNavigateToMiddleEastArchaeology = {
                                navController.navigate(Screen.MiddleEastArchaeologyKingList.route) { launchSingleTop = true }
                            },
                            onNavigateToMesoamericanArchaeology = {
                                navController.navigate(Screen.MesoamericanArchaeologyAltarQ.route) { launchSingleTop = true }
                            },
                            onNavigateToAreYouMyFather = {
                                navController.navigate(Screen.AreYouMyFatherParents.route) { launchSingleTop = true }
                            },
                            onNavigateToOurSurname = {
                                navController.navigate(Screen.OurSurnameRelatives.route) { launchSingleTop = true }
                            },
                            onNavigateToReviewing = {
                                navController.navigate(Screen.ReviewingIntro.route) { launchSingleTop = true }
                            },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.HumanHistory.route, false)) {
                                    navController.navigate(Screen.HumanHistory.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    // Which Source Do I Use? class (Human History > Literature and Facts).
                    val whichSourceBack: () -> Unit = {
                        navController.popBackToOrigin(
                            Screen.LiteratureAndFacts.route,
                            fallback = Screen.LiteratureAndFacts.route
                        )
                    }
                    composable(Screen.WhichSourceIntro.route) {
                        WhichSourceIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigateNext = { navController.navigate(Screen.WhichSourcePrimary.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.WhichSourcePrimary.route) {
                        WhichSourcePrimaryScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.WhichSourceIntro.route) },
                            onNavigateNext = { navController.navigate(Screen.WhichSourceAltar.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.WhichSourceAltar.route) {
                        WhichSourceAltarScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.WhichSourcePrimary.route) },
                            onNavigateNext = { navController.navigate(Screen.WhichSourceDna.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.WhichSourceDna.route) {
                        WhichSourceDnaScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.WhichSourceAltar.route) },
                            onNavigateNext = { navController.navigate(Screen.WhichSourceThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.WhichSourceThinking.route) {
                        WhichSourceThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.WhichSourceDna.route) },
                            onNavigateNext = { navController.navigate(Screen.WhichSourceCompare.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.WhichSourceCompare.route) {
                        WhichSourceCompareScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.WhichSourceThinking.route) },
                            onNavigateNext = { navController.navigate(Screen.WhichSourceReferences.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.WhichSourceReferences.route) {
                        WhichSourceReferencesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.WhichSourceCompare.route) },
                            onNavigateNext = { navController.navigate(Screen.WhichSourceIdeas.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.WhichSourceIdeas.route) {
                        WhichSourceIdeasScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.WhichSourceReferences.route) },
                            onNavigateNext = { navController.navigate(Screen.WhichSourcePracticing.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.WhichSourcePracticing.route) {
                        WhichSourcePracticingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.WhichSourceIdeas.route) },
                            onNavigateNext = { navController.navigate(Screen.WhichSourceConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.WhichSourceConclusion.route) {
                        WhichSourceConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.WhichSourcePracticing.route) },
                            onNavigateToLiteratureAndFacts = {
                                if (!navController.popBackStack(Screen.LiteratureAndFacts.route, false)) {
                                    navController.navigate(Screen.LiteratureAndFacts.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    // Are We the First Humans? class (Human History > Literature and Facts).
                    composable(Screen.FirstHumansIntro.route) {
                        FirstHumansIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigateNext = { navController.navigate(Screen.FirstHumansLayers.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.FirstHumansLayers.route) {
                        FirstHumansLayersScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.FirstHumansIntro.route) },
                            onNavigateNext = { navController.navigate(Screen.FirstHumansDigging.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.FirstHumansDigging.route) {
                        FirstHumansDiggingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.FirstHumansLayers.route) },
                            onNavigateNext = { navController.navigate(Screen.FirstHumansSapiens.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.FirstHumansSapiens.route) {
                        FirstHumansSapiensScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.FirstHumansDigging.route) },
                            onNavigateNext = { navController.navigate(Screen.FirstHumansNeanderthals.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.FirstHumansNeanderthals.route) {
                        FirstHumansNeanderthalsScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.FirstHumansSapiens.route) },
                            onNavigateNext = { navController.navigate(Screen.FirstHumansDenisovans.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.FirstHumansDenisovans.route) {
                        FirstHumansDenisovansScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.FirstHumansNeanderthals.route) },
                            onNavigateNext = { navController.navigate(Screen.FirstHumansFloresiensis.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.FirstHumansFloresiensis.route) {
                        FirstHumansFloresiensisScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.FirstHumansDenisovans.route) },
                            onNavigateNext = { navController.navigate(Screen.FirstHumansThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.FirstHumansThinking.route) {
                        FirstHumansThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.FirstHumansFloresiensis.route) },
                            onNavigateNext = { navController.navigate(Screen.FirstHumansErectus.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.FirstHumansErectus.route) {
                        FirstHumansErectusScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.FirstHumansThinking.route) },
                            onNavigateNext = { navController.navigate(Screen.FirstHumansHabilis.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.FirstHumansHabilis.route) {
                        FirstHumansHabilisScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.FirstHumansErectus.route) },
                            onNavigateNext = { navController.navigate(Screen.FirstHumansRudolfensis.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.FirstHumansRudolfensis.route) {
                        FirstHumansRudolfensisScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.FirstHumansHabilis.route) },
                            onNavigateNext = { navController.navigate(Screen.FirstHumansConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.FirstHumansConclusion.route) {
                        FirstHumansConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.FirstHumansRudolfensis.route) },
                            onNavigateToLiteratureAndFacts = {
                                if (!navController.popBackStack(Screen.LiteratureAndFacts.route, false)) {
                                    navController.navigate(Screen.LiteratureAndFacts.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    // Middle-East Archaeology class (Human History > Literature and Facts).
                    composable(Screen.MiddleEastArchaeologyKingList.route) {
                        MiddleEastArchaeologyKingListScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigateNext = { navController.navigate(Screen.MiddleEastArchaeologyRules.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MiddleEastArchaeologyRules.route) {
                        MiddleEastArchaeologyRulesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.MiddleEastArchaeologyKingList.route) },
                            onNavigateNext = { navController.navigate(Screen.MiddleEastArchaeologyGame.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MiddleEastArchaeologyGame.route) {
                        MiddleEastArchaeologyGameScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.MiddleEastArchaeologyRules.route) },
                            onNavigateToLiteratureAndFacts = {
                                if (!navController.popBackStack(Screen.LiteratureAndFacts.route, false)) {
                                    navController.navigate(Screen.LiteratureAndFacts.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    // Mesoamerican Archaeology class (Human History > Literature and Facts).
                    composable(Screen.MesoamericanArchaeologyAltarQ.route) {
                        MesoamericanArchaeologyAltarQScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigateNext = { navController.navigate(Screen.MesoamericanArchaeologyRules.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MesoamericanArchaeologyRules.route) {
                        MesoamericanArchaeologyRulesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.MesoamericanArchaeologyAltarQ.route) },
                            onNavigateNext = { navController.navigate(Screen.MesoamericanArchaeologyGame.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MesoamericanArchaeologyGame.route) {
                        MesoamericanArchaeologyGameScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.MesoamericanArchaeologyRules.route) },
                            onNavigateToLiteratureAndFacts = {
                                if (!navController.popBackStack(Screen.LiteratureAndFacts.route, false)) {
                                    navController.navigate(Screen.LiteratureAndFacts.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    // Are You My Father? class (Human History > Literature and Facts).
                    composable(Screen.AreYouMyFatherParents.route) {
                        AreYouMyFatherParentsScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigateNext = { navController.navigate(Screen.AreYouMyFatherAncestors.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AreYouMyFatherAncestors.route) {
                        AreYouMyFatherAncestorsScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.AreYouMyFatherParents.route) },
                            onNavigateNext = { navController.navigate(Screen.AreYouMyFatherNames.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AreYouMyFatherNames.route) {
                        AreYouMyFatherNamesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.AreYouMyFatherAncestors.route) },
                            onNavigateNext = { navController.navigate(Screen.AreYouMyFatherRules.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AreYouMyFatherRules.route) {
                        AreYouMyFatherRulesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.AreYouMyFatherNames.route) },
                            onNavigateNext = { navController.navigate(Screen.AreYouMyFatherGame.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AreYouMyFatherGame.route) {
                        AreYouMyFatherGameScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.AreYouMyFatherRules.route) },
                            onNavigateToLiteratureAndFacts = {
                                if (!navController.popBackStack(Screen.LiteratureAndFacts.route, false)) {
                                    navController.navigate(Screen.LiteratureAndFacts.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    // Our Surname class (Human History > Literature and Facts).
                    composable(Screen.OurSurnameRelatives.route) {
                        OurSurnameRelativesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigateNext = { navController.navigate(Screen.OurSurnameDifferent.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.OurSurnameDifferent.route) {
                        OurSurnameDifferentScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.OurSurnameRelatives.route) },
                            onNavigateNext = { navController.navigate(Screen.OurSurnameMoving.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.OurSurnameMoving.route) {
                        OurSurnameMovingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.OurSurnameDifferent.route) },
                            onNavigateNext = { navController.navigate(Screen.OurSurnameWomen.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.OurSurnameWomen.route) {
                        OurSurnameWomenScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.OurSurnameMoving.route) },
                            onNavigateNext = { navController.navigate(Screen.OurSurnameWords.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.OurSurnameWords.route) {
                        OurSurnameWordsScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.OurSurnameWomen.route) },
                            onNavigateNext = { navController.navigate(Screen.OurSurnameRules.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.OurSurnameRules.route) {
                        OurSurnameRulesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.OurSurnameWords.route) },
                            onNavigateNext = { navController.navigate(Screen.OurSurnameGame.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.OurSurnameGame.route) {
                        OurSurnameGameScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.OurSurnameRules.route) },
                            onNavigateToLiteratureAndFacts = {
                                if (!navController.popBackStack(Screen.LiteratureAndFacts.route, false)) {
                                    navController.navigate(Screen.LiteratureAndFacts.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.ReviewingIntro.route) {
                        ReviewingIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigateNext = { navController.navigate(Screen.ReviewingAuthors.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ReviewingAuthors.route) {
                        ReviewingAuthorsScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.ReviewingIntro.route) },
                            onNavigateNext = { navController.navigate(Screen.ReviewingDetectives.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ReviewingDetectives.route) {
                        ReviewingDetectivesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.ReviewingAuthors.route) },
                            onNavigateNext = { navController.navigate(Screen.ReviewingPeople.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ReviewingPeople.route) {
                        ReviewingPeopleScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.ReviewingDetectives.route) },
                            onNavigateNext = { navController.navigate(Screen.ReviewingQuestion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ReviewingQuestion.route) {
                        ReviewingQuestionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.ReviewingPeople.route) },
                            onNavigateNext = { navController.navigate(Screen.ReviewingScience.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ReviewingScience.route) {
                        ReviewingScienceScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.ReviewingQuestion.route) },
                            onNavigateNext = { navController.navigate(Screen.ReviewingStory.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ReviewingStory.route) {
                        ReviewingStoryScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.ReviewingScience.route) },
                            onNavigateNext = { navController.navigate(Screen.ReviewingConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ReviewingConclusion.route) {
                        ReviewingConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichSourceBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.ReviewingStory.route) },
                            onNavigateToLiteratureAndFacts = {
                                if (!navController.popBackStack(Screen.LiteratureAndFacts.route, false)) {
                                    navController.navigate(Screen.LiteratureAndFacts.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.ScientificMethod.route) {
                        ScientificMethodScreen(
                            scrollState = hubScrollStates.getValue(HubScroll.SCIENTIFIC_METHOD),
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateToCongratulation = { navController.navigate(Screen.Congratulation.route) { launchSingleTop = true } },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Physics.route, false)) {
                                    navController.navigate(Screen.Physics.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToWhichMethod = {
                                navController.navigate(Screen.WhichMethodIntro.route) { launchSingleTop = true }
                            },
                            onNavigateToIbnAlHaytham = {
                                navController.navigate(Screen.IbnAlHaythamIntro.route) { launchSingleTop = true }
                            },
                            onNavigateToTheMethod = {
                                navController.navigate(Screen.TheMethodIntro.route) { launchSingleTop = true }
                            },
                            onNavigateToPracticingMethod = {
                                navController.navigate(Screen.PracticingMethodIntro.route) { launchSingleTop = true }
                            },
                            onNavigateToNothingIsForever = {
                                navController.navigate(Screen.NothingIsForeverIntro.route) { launchSingleTop = true }
                            }
                        )
                    }
                    // Which Method? class (Physics > Scientific Method).
                    val whichMethodBack: () -> Unit = {
                        navController.popBackToOrigin(
                            Screen.ScientificMethod.route,
                            fallback = Screen.ScientificMethod.route
                        )
                    }
                    val whichMethodGo: (Screen) -> Unit = { target ->
                        navController.navigate(target.route) { launchSingleTop = true }
                    }
                    composable(Screen.WhichMethodIntro.route) {
                        WhichMethodIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigateNext = { whichMethodGo(Screen.WhichMethodWritten) }
                        )
                    }
                    composable(Screen.WhichMethodWritten.route) {
                        WhichMethodWrittenScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.WhichMethodIntro.route) },
                            onNavigateNext = { whichMethodGo(Screen.WhichMethodThinking) }
                        )
                    }
                    composable(Screen.WhichMethodThinking.route) {
                        WhichMethodThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.WhichMethodWritten.route) },
                            onNavigateNext = { whichMethodGo(Screen.WhichMethodRecipe) }
                        )
                    }
                    composable(Screen.WhichMethodRecipe.route) {
                        WhichMethodRecipeScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.WhichMethodThinking.route) },
                            onNavigateNext = { whichMethodGo(Screen.WhichMethodAnyoneCanCheck) }
                        )
                    }
                    composable(Screen.WhichMethodAnyoneCanCheck.route) {
                        WhichMethodAnyoneCanCheckScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.WhichMethodRecipe.route) },
                            onNavigateNext = { whichMethodGo(Screen.WhichMethodConclusion) }
                        )
                    }
                    composable(Screen.WhichMethodConclusion.route) {
                        WhichMethodConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.WhichMethodAnyoneCanCheck.route) },
                            onNavigateToScientificMethod = {
                                if (!navController.popBackStack(Screen.ScientificMethod.route, false)) {
                                    navController.navigate(Screen.ScientificMethod.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    // The View of Ibn al-Haytham class (Physics > Scientific Method).
                    composable(Screen.IbnAlHaythamIntro.route) {
                        IbnAlHaythamIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigateNext = { whichMethodGo(Screen.IbnAlHaythamHowWeSee) }
                        )
                    }
                    composable(Screen.IbnAlHaythamHowWeSee.route) {
                        IbnAlHaythamHowWeSeeScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.IbnAlHaythamIntro.route) },
                            onNavigateNext = { whichMethodGo(Screen.IbnAlHaythamEveryStep) }
                        )
                    }
                    composable(Screen.IbnAlHaythamEveryStep.route) {
                        IbnAlHaythamEveryStepScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.IbnAlHaythamHowWeSee.route) },
                            onNavigateNext = { whichMethodGo(Screen.IbnAlHaythamDarkRoom) }
                        )
                    }
                    composable(Screen.IbnAlHaythamDarkRoom.route) {
                        IbnAlHaythamDarkRoomScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.IbnAlHaythamEveryStep.route) },
                            onNavigateNext = { whichMethodGo(Screen.IbnAlHaythamThinking) }
                        )
                    }
                    composable(Screen.IbnAlHaythamThinking.route) {
                        IbnAlHaythamThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.IbnAlHaythamDarkRoom.route) },
                            onNavigateNext = { whichMethodGo(Screen.IbnAlHaythamMeasure) }
                        )
                    }
                    composable(Screen.IbnAlHaythamMeasure.route) {
                        IbnAlHaythamMeasureScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.IbnAlHaythamThinking.route) },
                            onNavigateNext = { whichMethodGo(Screen.IbnAlHaythamConclusion) }
                        )
                    }
                    composable(Screen.IbnAlHaythamConclusion.route) {
                        IbnAlHaythamConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.IbnAlHaythamMeasure.route) },
                            onNavigateToScientificMethod = {
                                if (!navController.popBackStack(Screen.ScientificMethod.route, false)) {
                                    navController.navigate(Screen.ScientificMethod.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    // The Method class (Physics > Scientific Method).
                    composable(Screen.TheMethodIntro.route) {
                        TheMethodIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigateNext = { whichMethodGo(Screen.TheMethodThreeSteps) }
                        )
                    }
                    composable(Screen.TheMethodThreeSteps.route) {
                        TheMethodThreeStepsScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.TheMethodIntro.route) },
                            onNavigateNext = { whichMethodGo(Screen.TheMethodDescribe) }
                        )
                    }
                    composable(Screen.TheMethodDescribe.route) {
                        TheMethodDescribeScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.TheMethodThreeSteps.route) },
                            onNavigateNext = { whichMethodGo(Screen.TheMethodPredict) }
                        )
                    }
                    composable(Screen.TheMethodPredict.route) {
                        TheMethodPredictScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.TheMethodDescribe.route) },
                            onNavigateNext = { whichMethodGo(Screen.TheMethodOrganize) }
                        )
                    }
                    composable(Screen.TheMethodOrganize.route) {
                        TheMethodOrganizeScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.TheMethodPredict.route) },
                            onNavigateNext = { whichMethodGo(Screen.TheMethodKeepOrReject) }
                        )
                    }
                    composable(Screen.TheMethodKeepOrReject.route) {
                        TheMethodKeepOrRejectScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.TheMethodOrganize.route) },
                            onNavigateNext = { whichMethodGo(Screen.TheMethodLightRoom) }
                        )
                    }
                    composable(Screen.TheMethodLightRoom.route) {
                        TheMethodLightRoomScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.TheMethodKeepOrReject.route) },
                            onNavigateNext = { whichMethodGo(Screen.TheMethodRoomKeep) }
                        )
                    }
                    composable(Screen.TheMethodRoomKeep.route) {
                        TheMethodRoomKeepScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.TheMethodLightRoom.route) },
                            onNavigateNext = { whichMethodGo(Screen.TheMethodThinking) }
                        )
                    }
                    composable(Screen.TheMethodThinking.route) {
                        TheMethodThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.TheMethodRoomKeep.route) },
                            onNavigateNext = { whichMethodGo(Screen.TheMethodConclusion) }
                        )
                    }
                    composable(Screen.TheMethodConclusion.route) {
                        TheMethodConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.TheMethodThinking.route) },
                            onNavigateToScientificMethod = {
                                if (!navController.popBackStack(Screen.ScientificMethod.route, false)) {
                                    navController.navigate(Screen.ScientificMethod.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    // Practicing Method class (Physics > Scientific Method).
                    composable(Screen.PracticingMethodIntro.route) {
                        PracticingMethodIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigateNext = { whichMethodGo(Screen.PracticingMethodDescribe) }
                        )
                    }
                    composable(Screen.PracticingMethodDescribe.route) {
                        PracticingMethodDescribeScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.PracticingMethodIntro.route) },
                            onNavigateNext = { whichMethodGo(Screen.PracticingMethodCheck) }
                        )
                    }
                    composable(Screen.PracticingMethodCheck.route) {
                        PracticingMethodCheckScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.PracticingMethodDescribe.route) },
                            onNavigateNext = { whichMethodGo(Screen.PracticingMethodOrganize) }
                        )
                    }
                    composable(Screen.PracticingMethodOrganize.route) {
                        PracticingMethodOrganizeScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.PracticingMethodCheck.route) },
                            onNavigateNext = { whichMethodGo(Screen.PracticingMethodReadTable) }
                        )
                    }
                    composable(Screen.PracticingMethodReadTable.route) {
                        PracticingMethodReadTableScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.PracticingMethodOrganize.route) },
                            onNavigateNext = { whichMethodGo(Screen.PracticingMethodKeepOrReject) }
                        )
                    }
                    composable(Screen.PracticingMethodKeepOrReject.route) {
                        PracticingMethodKeepOrRejectScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.PracticingMethodReadTable.route) },
                            onNavigateNext = { whichMethodGo(Screen.PracticingMethodRelated) }
                        )
                    }
                    composable(Screen.PracticingMethodRelated.route) {
                        PracticingMethodRelatedScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.PracticingMethodKeepOrReject.route) },
                            onNavigateNext = { whichMethodGo(Screen.PracticingMethodConclusion) }
                        )
                    }
                    composable(Screen.PracticingMethodConclusion.route) {
                        PracticingMethodConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.PracticingMethodRelated.route) },
                            onNavigateToScientificMethod = {
                                if (!navController.popBackStack(Screen.ScientificMethod.route, false)) {
                                    navController.navigate(Screen.ScientificMethod.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    // Nothing Is Forever class (Physics > Scientific Method).
                    composable(Screen.NothingIsForeverIntro.route) {
                        NothingIsForeverIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigateNext = { whichMethodGo(Screen.NothingIsForeverRemember) }
                        )
                    }
                    composable(Screen.NothingIsForeverRemember.route) {
                        NothingIsForeverRememberScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.NothingIsForeverIntro.route) },
                            onNavigateNext = { whichMethodGo(Screen.NothingIsForeverNewWay) }
                        )
                    }
                    composable(Screen.NothingIsForeverNewWay.route) {
                        NothingIsForeverNewWayScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.NothingIsForeverRemember.route) },
                            onNavigateNext = { whichMethodGo(Screen.NothingIsForeverTransform) }
                        )
                    }
                    composable(Screen.NothingIsForeverTransform.route) {
                        NothingIsForeverTransformScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.NothingIsForeverNewWay.route) },
                            onNavigateNext = { whichMethodGo(Screen.NothingIsForeverHomeomorphism) }
                        )
                    }
                    composable(Screen.NothingIsForeverHomeomorphism.route) {
                        NothingIsForeverHomeomorphismScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.NothingIsForeverTransform.route) },
                            onNavigateNext = { whichMethodGo(Screen.NothingIsForeverThinking) }
                        )
                    }
                    composable(Screen.NothingIsForeverThinking.route) {
                        NothingIsForeverThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.NothingIsForeverHomeomorphism.route) },
                            onNavigateNext = { whichMethodGo(Screen.NothingIsForeverBothAreRight) }
                        )
                    }
                    composable(Screen.NothingIsForeverBothAreRight.route) {
                        NothingIsForeverBothAreRightScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.NothingIsForeverThinking.route) },
                            onNavigateNext = { whichMethodGo(Screen.NothingIsForeverConclusion) }
                        )
                    }
                    composable(Screen.NothingIsForeverConclusion.route) {
                        NothingIsForeverConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = whichMethodBack,
                            onNavigatePrev = { navigateBackToExisting(Screen.NothingIsForeverBothAreRight.route) },
                            onNavigateToScientificMethod = {
                                if (!navController.popBackStack(Screen.ScientificMethod.route, false)) {
                                    navController.navigate(Screen.ScientificMethod.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.Chemistry.route) {
                        ChemistryScreen(
                            scrollState = hubScrollStates.getValue(HubScroll.CHEMISTRY),
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Subjects.route, false)) {
                                    navController.navigate(Screen.Subjects.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.Index.route) {
                        IndexScreen(
                            scrollState = hubScrollStates.getValue(HubScroll.INDEX),
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Subjects.route, false)) {
                                    navController.navigate(Screen.Subjects.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToWhoAmI = { navController.navigate(Screen.WhoAmI.route) { launchSingleTop = true } },
                            onNavigateToFirstSteps = { navController.navigate(Screen.FirstSteps.route) { launchSingleTop = true } },
                            onNavigateToIAmNotLikeYou = { navController.navigate(Screen.IAmNotLikeYou.route) { launchSingleTop = true } },
                            onNavigateToWorkout = { navController.navigate(Screen.Workout.route) { launchSingleTop = true } },
                            onNavigateToAbacus = { navController.navigate(Screen.Abacus.route) { launchSingleTop = true } },
                            onNavigateToYupana = { navController.navigate(Screen.Yupana.route) { launchSingleTop = true } },
                            onNavigateToRoadToSomewhere = { navController.navigate(Screen.RoadToSomewhere.route) { launchSingleTop = true } },
                            onNavigateToRunningAndGrowing = { navController.navigate(Screen.RunningAndGrowing.route) { launchSingleTop = true } },
                            onNavigateToMultiplicationTable = { navController.navigate(Screen.MultiplicationTableHub.route) { launchSingleTop = true } },
                            onNavigateToWhereAreWeFrom = { navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true } },
                            onNavigateToAnotherWayToCount = { navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true } },
                            onNavigateToAroundTheWorld = { navController.navigate(Screen.AroundTheWorldIntro.route) { launchSingleTop = true } },
                            onNavigateToAroundTheWorldAddition = { navController.navigate(Screen.AroundTheWorldAdditionIntro.route) { launchSingleTop = true } },
                            onNavigateToMeasuring = { navController.navigate(Screen.Measuring.route) { launchSingleTop = true } },
                            onNavigateToReturning = { navController.navigate(Screen.Returning.route) { launchSingleTop = true } },
                            onNavigateToLongDivision = { navController.navigate(Screen.LongDivision.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.LongDivision.route) {
                        LongDivisionScreen(
                            scrollState = hubScrollStates.getValue(HubScroll.LONG_DIVISION),
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Index.route, false)) {
                                    navController.navigate(Screen.Index.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToDivisionRecipe = {
                                navController.navigate(Screen.DivisionRecipeIntro.route) { launchSingleTop = true }
                            },
                            onNavigateToExtendedDivisionRecipe = {
                                navController.navigate(Screen.ExtendedDivisionRecipeIntro.route) { launchSingleTop = true }
                            },
                            onNavigateToDivisionAndRemainder = {
                                navController.navigate(Screen.DivisionAndRemainderIntro.route) { launchSingleTop = true }
                            },
                            onNavigateToWritingTheQuotient = {
                                navController.navigate(Screen.WritingTheQuotientIntro.route) { launchSingleTop = true }
                            },
                            onNavigateToWritingQuotientAndRemainder = {
                                navController.navigate(Screen.WritingQuotientAndRemainderIntro.route) { launchSingleTop = true }
                            },
                            onNavigateToChoosingDividendAndDivisor = {
                                navController.navigate(Screen.ChoosingDividendAndDivisorIntro.route) { launchSingleTop = true }
                            },
                            onNavigateToMultiplicationAndDivisionRelationship = {
                                navController.navigate(Screen.MultiplicationDivisionRelationshipIntro.route) { launchSingleTop = true }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateToCongratulation = { navController.navigate(Screen.Congratulation.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.DivisionAndRemainderIntro.route) {
                        DivisionAndRemainderIntroScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.DivisionAndRemainder.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.DivisionAndRemainder.route) {
                        DivisionAndRemainderScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigateToLongDivision = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            }
                        )
                    }
                    composable(Screen.WritingTheQuotientIntro.route) {
                        WritingTheQuotientIntroScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.WritingTheQuotient.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.WritingQuotientAndRemainderIntro.route) {
                        WritingQuotientAndRemainderIntroScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.WritingQuotientAndRemainder.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.WritingQuotientAndRemainder.route) {
                        WritingQuotientAndRemainderScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigateToLongDivision = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            }
                        )
                    }
                    composable(Screen.ChoosingDividendAndDivisorIntro.route) {
                        ChoosingDividendAndDivisorIntroScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.ChoosingDividendAndDivisor.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.ChoosingDividendAndDivisor.route) {
                        ChoosingDividendAndDivisorScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigateToLongDivision = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            }
                        )
                    }
                    composable(Screen.MultiplicationDivisionRelationshipIntro.route) {
                        MultiplicationDivisionRelationshipIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.MultiplicationDivisionRelationshipGrouping.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.MultiplicationDivisionRelationshipGrouping.route) {
                        MultiplicationDivisionRelationshipGroupingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigatePrev = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationDivisionRelationshipIntro.route,
                                    fallback = Screen.MultiplicationDivisionRelationshipIntro.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.MultiplicationDivisionRelationshipVisualizing.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.MultiplicationDivisionRelationshipVisualizing.route) {
                        MultiplicationDivisionRelationshipVisualizingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigatePrev = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationDivisionRelationshipGrouping.route,
                                    fallback = Screen.MultiplicationDivisionRelationshipGrouping.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.MultiplicationDivisionRelationshipThinking.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.MultiplicationDivisionRelationshipThinking.route) {
                        MultiplicationDivisionRelationshipThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigatePrev = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationDivisionRelationshipVisualizing.route,
                                    fallback = Screen.MultiplicationDivisionRelationshipVisualizing.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.MultiplicationDivisionRelationshipTwoChildren.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.MultiplicationDivisionRelationshipTwoChildren.route) {
                        MultiplicationDivisionRelationshipTwoChildrenScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigatePrev = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationDivisionRelationshipThinking.route,
                                    fallback = Screen.MultiplicationDivisionRelationshipThinking.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.MultiplicationDivisionRelationshipSixChildren.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.MultiplicationDivisionRelationshipSixChildren.route) {
                        MultiplicationDivisionRelationshipSixChildrenScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigatePrev = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationDivisionRelationshipTwoChildren.route,
                                    fallback = Screen.MultiplicationDivisionRelationshipTwoChildren.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.MultiplicationDivisionRelationshipSharing.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.MultiplicationDivisionRelationshipSharing.route) {
                        MultiplicationDivisionRelationshipSharingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigatePrev = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationDivisionRelationshipSixChildren.route,
                                    fallback = Screen.MultiplicationDivisionRelationshipSixChildren.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.MultiplicationDivisionRelationshipConclusion.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.MultiplicationDivisionRelationshipConclusion.route) {
                        MultiplicationDivisionRelationshipConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigatePrev = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationDivisionRelationshipSharing.route,
                                    fallback = Screen.MultiplicationDivisionRelationshipSharing.route
                                )
                            },
                            onNavigateToLongDivision = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            }
                        )
                    }
                    composable(Screen.DivisionRecipeIntro.route) {
                        DivisionRecipeIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.DivisionRecipeProduct.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.DivisionRecipeProduct.route) {
                        DivisionRecipeProductScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigatePrev = {
                                navController.popBackToOrigin(
                                    Screen.DivisionRecipeIntro.route,
                                    fallback = Screen.DivisionRecipeIntro.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.DivisionRecipeRepresentations.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.DivisionRecipeRepresentations.route) {
                        DivisionRecipeRepresentationsScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigatePrev = {
                                navController.popBackToOrigin(
                                    Screen.DivisionRecipeProduct.route,
                                    fallback = Screen.DivisionRecipeProduct.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.DivisionRecipeThinking.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.DivisionRecipeThinking.route) {
                        DivisionRecipeThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigatePrev = {
                                navController.popBackToOrigin(
                                    Screen.DivisionRecipeRepresentations.route,
                                    fallback = Screen.DivisionRecipeRepresentations.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.DivisionRecipeConnection.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.DivisionRecipeConnection.route) {
                        DivisionRecipeConnectionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigatePrev = {
                                navController.popBackToOrigin(
                                    Screen.DivisionRecipeThinking.route,
                                    fallback = Screen.DivisionRecipeThinking.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.DivisionRecipeHiddenElement.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.DivisionRecipeHiddenElement.route) {
                        DivisionRecipeHiddenElementScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigatePrev = {
                                navController.popBackToOrigin(
                                    Screen.DivisionRecipeConnection.route,
                                    fallback = Screen.DivisionRecipeConnection.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.DivisionRecipeSlightDifference.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.DivisionRecipeSlightDifference.route) {
                        DivisionRecipeSlightDifferenceScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigatePrev = {
                                navController.popBackToOrigin(
                                    Screen.DivisionRecipeHiddenElement.route,
                                    fallback = Screen.DivisionRecipeHiddenElement.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.DivisionRecipeConclusion.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.DivisionRecipeConclusion.route) {
                        DivisionRecipeConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigatePrev = {
                                navController.popBackToOrigin(
                                    Screen.DivisionRecipeSlightDifference.route,
                                    fallback = Screen.DivisionRecipeSlightDifference.route
                                )
                            },
                            onNavigateToLongDivision = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            }
                        )
                    }
                    composable(Screen.ExtendedDivisionRecipeIntro.route) {
                        ExtendedDivisionRecipeIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.ExtendedDivisionRecipeTable.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.ExtendedDivisionRecipeTable.route) {
                        ExtendedDivisionRecipeTableScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigatePrev = {
                                navController.popBackToOrigin(
                                    Screen.ExtendedDivisionRecipeIntro.route,
                                    fallback = Screen.ExtendedDivisionRecipeIntro.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.ExtendedDivisionRecipeThinking.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.ExtendedDivisionRecipeThinking.route) {
                        ExtendedDivisionRecipeThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigatePrev = {
                                navController.popBackToOrigin(
                                    Screen.ExtendedDivisionRecipeTable.route,
                                    fallback = Screen.ExtendedDivisionRecipeTable.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.ExtendedDivisionRecipeStepByStep.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.ExtendedDivisionRecipeStepByStep.route) {
                        ExtendedDivisionRecipeStepByStepScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigatePrev = {
                                navController.popBackToOrigin(
                                    Screen.ExtendedDivisionRecipeThinking.route,
                                    fallback = Screen.ExtendedDivisionRecipeThinking.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.ExtendedDivisionRecipeExplanation.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.ExtendedDivisionRecipeExplanation.route) {
                        ExtendedDivisionRecipeExplanationScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigatePrev = {
                                navController.popBackToOrigin(
                                    Screen.ExtendedDivisionRecipeStepByStep.route,
                                    fallback = Screen.ExtendedDivisionRecipeStepByStep.route
                                )
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.ExtendedDivisionRecipeConclusion.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.ExtendedDivisionRecipeConclusion.route) {
                        ExtendedDivisionRecipeConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigatePrev = {
                                navController.popBackToOrigin(
                                    Screen.ExtendedDivisionRecipeExplanation.route,
                                    fallback = Screen.ExtendedDivisionRecipeExplanation.route
                                )
                            },
                            onNavigateToLongDivision = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            }
                        )
                    }
                    composable(Screen.WritingTheQuotient.route) {
                        WritingTheQuotientScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            },
                            onNavigateToLongDivision = {
                                navController.popBackToOrigin(
                                    Screen.LongDivision.route,
                                    fallback = Screen.LongDivision.route
                                )
                            }
                        )
                    }
                    composable(Screen.WhoAmI.route) {
                        WhoAmIScreen(
                            scrollState = whoAmIScrollState,
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Index.route, false)) {
                                    navController.navigate(Screen.Index.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToSocrates = { navController.navigate(Screen.Socrates.route) { launchSingleTop = true } },
                            onNavigateToLearningInLayers = { navController.navigate(Screen.LearningInLayersIntro.route) { launchSingleTop = true } },
                            onNavigateToHowDoILearn = { navController.navigate(Screen.HowDoILearnIntro.route) { launchSingleTop = true } },
                            onNavigateToSunTzuLearning = { navController.navigate(Screen.SunTzuLearningIntro.route) { launchSingleTop = true } },
                            onNavigateToCongratulation = { navController.navigate(Screen.Congratulation.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.Measuring.route) {
                        MeasuringScreen(
                            scrollState = hubScrollStates.getValue(HubScroll.MEASURING),
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Index.route, false)) {
                                    navController.navigate(Screen.Index.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToBiggerOrSmaller = { navController.navigate(Screen.BiggerOrSmallerIntro.route) { launchSingleTop = true } },
                            onNavigateToGreaterOrSmallerGame = { navController.navigate(Screen.GreaterOrSmallerGame.route) { launchSingleTop = true } },
                            onNavigateToMeasuringOneDirection = { navController.navigate(Screen.MeasuringOneDirectionIntro.route) { launchSingleTop = true } },
                            onNavigateToMeasuringTwoDirections = { navController.navigate(Screen.MeasuringTwoDirectionsIntro.route) { launchSingleTop = true } },
                            onNavigateToCongratulation = { navController.navigate(Screen.Congratulation.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.GreaterOrSmallerGame.route) {
                        GameReturn(navController, ReturnHub.Measuring, Screen.Measuring.route) {
                            GreaterOrSmallerGameScreen(
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore },
                                onNavigateBack = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) }
                            )
                        }
                    }
                    composable(Screen.MeasuringOneDirectionIntro.route) {
                        MeasuringOneDirectionIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) },
                            onNavigateNext = { navController.navigate(Screen.MeasuringOneDirectionStepByStep.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MeasuringOneDirectionStepByStep.route) {
                        MeasuringOneDirectionStepByStepScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) },
                            onNavigatePrev = { navController.navigate(Screen.MeasuringOneDirectionIntro.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.MeasuringOneDirectionExample.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MeasuringOneDirectionExample.route) {
                        MeasuringOneDirectionExampleScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) },
                            onNavigatePrev = { navController.navigate(Screen.MeasuringOneDirectionStepByStep.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.MeasuringOneDirectionThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MeasuringOneDirectionThinking.route) {
                        MeasuringOneDirectionThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) },
                            onNavigatePrev = { navController.navigate(Screen.MeasuringOneDirectionExample.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.MeasuringOneDirectionComparing.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MeasuringOneDirectionComparing.route) {
                        MeasuringOneDirectionComparingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) },
                            onNavigatePrev = { navController.navigate(Screen.MeasuringOneDirectionThinking.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.MeasuringOneDirectionConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MeasuringOneDirectionConclusion.route) {
                        MeasuringOneDirectionConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) },
                            onNavigatePrev = { navController.navigate(Screen.MeasuringOneDirectionComparing.route) { launchSingleTop = true } },
                            onNavigateToMeasuring = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) }
                        )
                    }
                    composable(Screen.MeasuringTwoDirectionsIntro.route) {
                        MeasuringTwoDirectionsIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) },
                            onNavigateNext = { navController.navigate(Screen.MeasuringTwoDirectionsStepByStep.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MeasuringTwoDirectionsStepByStep.route) {
                        MeasuringTwoDirectionsStepByStepScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) },
                            onNavigatePrev = { navController.navigate(Screen.MeasuringTwoDirectionsIntro.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.MeasuringTwoDirectionsExample.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MeasuringTwoDirectionsExample.route) {
                        MeasuringTwoDirectionsExampleScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) },
                            onNavigatePrev = { navController.navigate(Screen.MeasuringTwoDirectionsStepByStep.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.MeasuringTwoDirectionsThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MeasuringTwoDirectionsThinking.route) {
                        MeasuringTwoDirectionsThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) },
                            onNavigatePrev = { navController.navigate(Screen.MeasuringTwoDirectionsExample.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.MeasuringTwoDirectionsComparing.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MeasuringTwoDirectionsComparing.route) {
                        MeasuringTwoDirectionsComparingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) },
                            onNavigatePrev = { navController.navigate(Screen.MeasuringTwoDirectionsThinking.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.MeasuringTwoDirectionsPractice.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MeasuringTwoDirectionsPractice.route) {
                        MeasuringTwoDirectionsPracticeScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) },
                            onNavigatePrev = { navController.navigate(Screen.MeasuringTwoDirectionsComparing.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.MeasuringTwoDirectionsConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MeasuringTwoDirectionsConclusion.route) {
                        MeasuringTwoDirectionsConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) },
                            onNavigatePrev = { navController.navigate(Screen.MeasuringTwoDirectionsPractice.route) { launchSingleTop = true } },
                            onNavigateToMeasuring = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) }
                        )
                    }
                    composable(Screen.BiggerOrSmallerIntro.route) {
                        BiggerOrSmallerIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) },
                            onNavigateNext = { navController.navigate(Screen.BiggerOrSmallerRuler.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.BiggerOrSmallerRuler.route) {
                        BiggerOrSmallerRulerScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) },
                            onNavigatePrev = { navController.navigate(Screen.BiggerOrSmallerIntro.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.BiggerOrSmallerAfter.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.BiggerOrSmallerAfter.route) {
                        BiggerOrSmallerAfterScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) },
                            onNavigatePrev = { navController.navigate(Screen.BiggerOrSmallerRuler.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.BiggerOrSmallerBefore.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.BiggerOrSmallerBefore.route) {
                        BiggerOrSmallerBeforeScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) },
                            onNavigatePrev = { navController.navigate(Screen.BiggerOrSmallerAfter.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.BiggerOrSmallerThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.BiggerOrSmallerThinking.route) {
                        BiggerOrSmallerThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) },
                            onNavigatePrev = { navController.navigate(Screen.BiggerOrSmallerBefore.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.BiggerOrSmallerSameLogic.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.BiggerOrSmallerSameLogic.route) {
                        BiggerOrSmallerSameLogicScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) },
                            onNavigatePrev = { navController.navigate(Screen.BiggerOrSmallerThinking.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.BiggerOrSmallerConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.BiggerOrSmallerConclusion.route) {
                        BiggerOrSmallerConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) },
                            onNavigatePrev = { navController.navigate(Screen.BiggerOrSmallerSameLogic.route) { launchSingleTop = true } },
                            onNavigateToMeasuring = { navController.popBackToOrigin(Screen.Measuring.route, fallback = Screen.Measuring.route) }
                        )
                    }
                    composable(Screen.Returning.route) {
                        ReturningScreen(
                            scrollState = hubScrollStates.getValue(HubScroll.RETURNING),
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Index.route, false)) {
                                    navController.navigate(Screen.Index.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToWalkingBackwards = { navController.navigate(Screen.WalkingBackwardsIntro.route) { launchSingleTop = true } },
                            onNavigateToComplementAndSubtraction = { navController.navigate(Screen.ComplementAndSubtractionIntro.route) { launchSingleTop = true } },
                            onNavigateToSunTzuSubtraction = { navController.navigate(Screen.SunTzuSubtractionIntro.route) { launchSingleTop = true } },
                            onNavigateToPracticingSubtraction = { navController.navigate(Screen.PracticingSubtraction.route) { launchSingleTop = true } },
                            onNavigateToPracticingSubtractionTyped = { navController.navigate(Screen.PracticingSubtractionTyped.route) { launchSingleTop = true } },
                            onNavigateToPracticingSubtractionChosen = { navController.navigate(Screen.PracticingSubtractionChosen.route) { launchSingleTop = true } },
                            onNavigateToCongratulation = { navController.navigate(Screen.Congratulation.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SunTzuSubtractionIntro.route) {
                        SunTzuSubtractionIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Returning.route,
                                    fallback = Screen.Returning.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.SunTzuSubtractionMorale.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SunTzuSubtractionMorale.route) {
                        SunTzuSubtractionMoraleScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Returning.route,
                                    fallback = Screen.Returning.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SunTzuSubtractionIntro.route, false)) {
                                    navController.navigate(Screen.SunTzuSubtractionIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SunTzuSubtractionHeaven.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SunTzuSubtractionHeaven.route) {
                        SunTzuSubtractionHeavenScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Returning.route,
                                    fallback = Screen.Returning.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SunTzuSubtractionMorale.route, false)) {
                                    navController.navigate(Screen.SunTzuSubtractionMorale.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SunTzuSubtractionTerrain.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SunTzuSubtractionTerrain.route) {
                        SunTzuSubtractionTerrainScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Returning.route,
                                    fallback = Screen.Returning.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SunTzuSubtractionHeaven.route, false)) {
                                    navController.navigate(Screen.SunTzuSubtractionHeaven.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SunTzuSubtractionCommander.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SunTzuSubtractionCommander.route) {
                        SunTzuSubtractionCommanderScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Returning.route,
                                    fallback = Screen.Returning.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SunTzuSubtractionTerrain.route, false)) {
                                    navController.navigate(Screen.SunTzuSubtractionTerrain.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SunTzuSubtractionMethod.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SunTzuSubtractionMethod.route) {
                        SunTzuSubtractionMethodScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Returning.route,
                                    fallback = Screen.Returning.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SunTzuSubtractionCommander.route, false)) {
                                    navController.navigate(Screen.SunTzuSubtractionCommander.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SunTzuSubtractionPractice.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SunTzuSubtractionPractice.route) {
                        SunTzuSubtractionPracticeScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Returning.route,
                                    fallback = Screen.Returning.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SunTzuSubtractionMethod.route, false)) {
                                    navController.navigate(Screen.SunTzuSubtractionMethod.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToReturning = {
                                navController.popBackToOrigin(
                                    Screen.Returning.route,
                                    fallback = Screen.Returning.route
                                )
                            },
                            onNavigateToPracticingSubtraction = { navController.navigate(Screen.PracticingSubtraction.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ComplementAndSubtractionIntro.route) {
                        ComplementAndSubtractionIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Returning.route,
                                    fallback = Screen.Returning.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.ComplementAndSubtractionComplement.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ComplementAndSubtractionComplement.route) {
                        ComplementAndSubtractionComplementScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Returning.route,
                                    fallback = Screen.Returning.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.ComplementAndSubtractionIntro.route, false)) {
                                    navController.navigate(Screen.ComplementAndSubtractionIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.ComplementAndSubtractionOrders.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ComplementAndSubtractionOrders.route) {
                        ComplementAndSubtractionOrdersScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Returning.route,
                                    fallback = Screen.Returning.route
                                )
                            },
                            onNavigatePrev = { navController.navigate(Screen.ComplementAndSubtractionComplement.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.ComplementAndSubtractionTogether.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ComplementAndSubtractionTogether.route) {
                        ComplementAndSubtractionTogetherScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Returning.route,
                                    fallback = Screen.Returning.route
                                )
                            },
                            onNavigatePrev = { navController.navigate(Screen.ComplementAndSubtractionOrders.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.ComplementAndSubtractionUnits.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ComplementAndSubtractionUnits.route) {
                        ComplementAndSubtractionUnitsScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Returning.route,
                                    fallback = Screen.Returning.route
                                )
                            },
                            onNavigatePrev = { navController.navigate(Screen.ComplementAndSubtractionTogether.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.ComplementAndSubtractionResult.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ComplementAndSubtractionResult.route) {
                        ComplementAndSubtractionResultScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Returning.route,
                                    fallback = Screen.Returning.route
                                )
                            },
                            onNavigatePrev = { navController.navigate(Screen.ComplementAndSubtractionUnits.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.ComplementAndSubtractionQuestion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ComplementAndSubtractionQuestion.route) {
                        ComplementAndSubtractionQuestionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Returning.route,
                                    fallback = Screen.Returning.route
                                )
                            },
                            onNavigatePrev = { navController.navigate(Screen.ComplementAndSubtractionResult.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.ComplementAndSubtractionBorrow.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ComplementAndSubtractionBorrow.route) {
                        ComplementAndSubtractionBorrowScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Returning.route,
                                    fallback = Screen.Returning.route
                                )
                            },
                            onNavigatePrev = { navController.navigate(Screen.ComplementAndSubtractionQuestion.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.ComplementAndSubtractionConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ComplementAndSubtractionConclusion.route) {
                        ComplementAndSubtractionConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Returning.route,
                                    fallback = Screen.Returning.route
                                )
                            },
                            onNavigatePrev = { navController.navigate(Screen.ComplementAndSubtractionBorrow.route) { launchSingleTop = true } },
                            onNavigateToReturning = {
                                if (!navController.popBackStack(Screen.Returning.route, false)) {
                                    navController.navigate(Screen.Returning.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.PracticingSubtraction.route) {
                        GameReturn(navController, ReturnHub.Returning, Screen.Returning.route) {
                            PracticingSubtractionScreen(
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore },
                                onNavigateBack = {
                                    navController.popBackToOrigin(
                                        Screen.Returning.route,
                                        fallback = Screen.Returning.route
                                    )
                                }
                            )
                        }
                    }
                    composable(Screen.PracticingSubtractionTyped.route) {
                        GameReturn(navController, ReturnHub.Returning, Screen.Returning.route) {
                            PracticingSubtractionTypedScreen(
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore },
                                onNavigateBack = {
                                    navController.popBackToOrigin(
                                        Screen.Returning.route,
                                        fallback = Screen.Returning.route
                                    )
                                }
                            )
                        }
                    }
                    composable(Screen.PracticingSubtractionChosen.route) {
                        GameReturn(navController, ReturnHub.Returning, Screen.Returning.route) {
                            PracticingSubtractionChosenScreen(
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore },
                                onNavigateBack = {
                                    navController.popBackToOrigin(
                                        Screen.Returning.route,
                                        fallback = Screen.Returning.route
                                    )
                                }
                            )
                        }
                    }
                    composable(Screen.WalkingBackwardsIntro.route) {
                        WalkingBackwardsIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Returning.route, false)) {
                                    navController.navigate(Screen.Returning.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.WalkingBackwardsRemembering.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.WalkingBackwardsRemembering.route) {
                        WalkingBackwardsRememberingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Returning.route, false)) {
                                    navController.navigate(Screen.Returning.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.WalkingBackwardsIntro.route, false)) {
                                    navController.navigate(Screen.WalkingBackwardsIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.WalkingBackwardsFiveSteps.route, false)) {
                                    navController.navigate(Screen.WalkingBackwardsFiveSteps.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.WalkingBackwardsFiveSteps.route) {
                        WalkingBackwardsFiveStepsScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Returning.route, false)) {
                                    navController.navigate(Screen.Returning.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.WalkingBackwardsRemembering.route, false)) {
                                    navController.navigate(Screen.WalkingBackwardsRemembering.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.WalkingBackwardsNewOperation.route, false)) {
                                    navController.navigate(Screen.WalkingBackwardsNewOperation.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.WalkingBackwardsNewOperation.route) {
                        WalkingBackwardsNewOperationScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Returning.route, false)) {
                                    navController.navigate(Screen.Returning.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.WalkingBackwardsFiveSteps.route, false)) {
                                    navController.navigate(Screen.WalkingBackwardsFiveSteps.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.WalkingBackwardsBackToOrigin.route, false)) {
                                    navController.navigate(Screen.WalkingBackwardsBackToOrigin.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.WalkingBackwardsBackToOrigin.route) {
                        WalkingBackwardsBackToOriginScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Returning.route, false)) {
                                    navController.navigate(Screen.Returning.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.WalkingBackwardsNewOperation.route, false)) {
                                    navController.navigate(Screen.WalkingBackwardsNewOperation.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.WalkingBackwardsFromAnotherBeginning.route, false)) {
                                    navController.navigate(Screen.WalkingBackwardsFromAnotherBeginning.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.WalkingBackwardsFromAnotherBeginning.route) {
                        WalkingBackwardsFromAnotherBeginningScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Returning.route, false)) {
                                    navController.navigate(Screen.Returning.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.WalkingBackwardsBackToOrigin.route, false)) {
                                    navController.navigate(Screen.WalkingBackwardsBackToOrigin.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.WalkingBackwardsThinking.route, false)) {
                                    navController.navigate(Screen.WalkingBackwardsThinking.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.WalkingBackwardsThinking.route) {
                        WalkingBackwardsThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Returning.route, false)) {
                                    navController.navigate(Screen.Returning.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.WalkingBackwardsFromAnotherBeginning.route, false)) {
                                    navController.navigate(Screen.WalkingBackwardsFromAnotherBeginning.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.WalkingBackwardsSignal.route, false)) {
                                    navController.navigate(Screen.WalkingBackwardsSignal.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.WalkingBackwardsSignal.route) {
                        WalkingBackwardsSignalScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Returning.route, false)) {
                                    navController.navigate(Screen.Returning.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.WalkingBackwardsThinking.route, false)) {
                                    navController.navigate(Screen.WalkingBackwardsThinking.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.WalkingBackwardsConclusion.route, false)) {
                                    navController.navigate(Screen.WalkingBackwardsConclusion.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.WalkingBackwardsConclusion.route) {
                        WalkingBackwardsConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Returning.route, false)) {
                                    navController.navigate(Screen.Returning.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.WalkingBackwardsSignal.route, false)) {
                                    navController.navigate(Screen.WalkingBackwardsSignal.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToReturning = {
                                if (!navController.popBackStack(Screen.Returning.route, false)) {
                                    navController.navigate(Screen.Returning.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.WhereAreWeFrom.route) {
                        WhereAreWeFromScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Index.route, false)) {
                                    navController.navigate(Screen.Index.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToSharedOrigin = { navController.navigate(Screen.SharedOriginIntro.route) { launchSingleTop = true } },
                            onNavigateToMatterAndEnergy = { navController.navigate(Screen.MatterAndEnergyIntro.route) { launchSingleTop = true } },
                            onNavigateToEverythingWasTogether = { navController.navigate(Screen.UniverseExpansion.route) { launchSingleTop = true } },
                            onNavigateToSharingWithWhom = { navController.navigate(Screen.SharingWithWhomIntro.route) { launchSingleTop = true } },
                            onNavigateToTheSameResult = { navController.navigate(Screen.TheSameResultIntro.route) { launchSingleTop = true } },
                            onNavigateToHalfPiece = { navController.navigate(Screen.HalfPieceIntro.route) { launchSingleTop = true } },
                            onNavigateToOddOrEvenClass = { navController.navigate(Screen.OddOrEvenClassIntro.route) { launchSingleTop = true } },
                            onNavigateToOddOrEvenGame = { navController.navigate(Screen.OddOrEvenGame.route) { launchSingleTop = true } },
                            onNavigateToExpanding = { navController.navigate(Screen.ExpandingIntro.route) { launchSingleTop = true } },
                            onNavigateToGroupingThrees = { navController.navigate(Screen.GroupingThrees.route) { launchSingleTop = true } },
                            onNavigateToCongratulation = { navController.navigate(Screen.Congratulation.route) { launchSingleTop = true } },
                            scrollState = whereAreWeFromScrollState
                        )
                    }
                    composable(Screen.OddOrEvenGame.route) {
                        OddOrEvenScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToWhereAreWeFrom = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    val oddOrEvenClassBack: () -> Unit = {
                        navController.popBackToOrigin(
                            Screen.WhereAreWeFrom.route,
                            fallback = Screen.WhereAreWeFrom.route
                        )
                    }
                    composable(Screen.OddOrEvenClassIntro.route) {
                        OddOrEvenClassIntroductionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = oddOrEvenClassBack,
                            onNavigateNext = {
                                navController.navigate(Screen.OddOrEvenClassPerfectDivision.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.OddOrEvenClassPerfectDivision.route) {
                        OddOrEvenClassPerfectDivisionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = oddOrEvenClassBack,
                            onNavigatePrev = {
                                navController.navigate(Screen.OddOrEvenClassIntro.route) { launchSingleTop = true }
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.OddOrEvenClassRemaining.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.OddOrEvenClassRemaining.route) {
                        OddOrEvenClassRemainingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = oddOrEvenClassBack,
                            onNavigatePrev = {
                                navController.navigate(Screen.OddOrEvenClassPerfectDivision.route) { launchSingleTop = true }
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.OddOrEvenClassDivision.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.OddOrEvenClassDivision.route) {
                        OddOrEvenClassDivisionByTwoScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = oddOrEvenClassBack,
                            onNavigatePrev = {
                                navController.navigate(Screen.OddOrEvenClassRemaining.route) { launchSingleTop = true }
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.OddOrEvenClassThinking.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.OddOrEvenClassThinking.route) {
                        OddOrEvenClassThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = oddOrEvenClassBack,
                            onNavigatePrev = {
                                navController.navigate(Screen.OddOrEvenClassDivision.route) { launchSingleTop = true }
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.OddOrEvenClassOddEven.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.OddOrEvenClassOddEven.route) {
                        OddOrEvenClassOddEvenScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = oddOrEvenClassBack,
                            onNavigatePrev = {
                                navController.navigate(Screen.OddOrEvenClassThinking.route) { launchSingleTop = true }
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.OddOrEvenClassConclusion.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.OddOrEvenClassConclusion.route) {
                        OddOrEvenClassConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = oddOrEvenClassBack,
                            onNavigatePrev = {
                                navController.navigate(Screen.OddOrEvenClassOddEven.route) { launchSingleTop = true }
                            },
                            onNavigateToWhereAreWeFrom = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.AnotherWayToCount.route) {
                        AnotherWayToCountScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            scrollState = anotherWayToCountScrollState,
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Index.route, false)) {
                                    navController.navigate(Screen.Index.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToCongratulation = { navController.navigate(Screen.Congratulation.route) },
                            onNavigateToQuipus = { navController.navigate(Screen.QuipusIntro.route) { launchSingleTop = true } },
                            onNavigateToPracticingWithQuipus = { navController.navigate(Screen.PracticingWithQuipusIntro.route) { launchSingleTop = true } },
                            onNavigateToMesoamericanSymbols = { navController.navigate(Screen.MesoamericanSymbolsIntro.route) { launchSingleTop = true } },
                            onNavigateToOvercomingLimits = { navController.navigate(Screen.OvercomingLimitsIntro.route) { launchSingleTop = true } },
                            onNavigateToBuildingLikeAMesoamerican = { navController.navigate(Screen.BuildingLikeAMesoamericanIntro.route) { launchSingleTop = true } },
                            onNavigateToMesoamericanOrder = { navController.navigate(Screen.MesoamericanOrdersIntro.route) { launchSingleTop = true } },
                            onNavigateToTextOrNumber = { navController.navigate(Screen.TextOrNumberIntro.route) { launchSingleTop = true } },
                            onNavigateToTheMissingNumbers = { navController.navigate(Screen.MissingNumbersIntro.route) { launchSingleTop = true } },
                            onNavigateToIPreferThis = { navController.navigate(Screen.IPreferThisIntro.route) { launchSingleTop = true } },
                            onNavigateToBuildingLikeEtruscanRomans = { navController.navigate(Screen.BuildingLikeEtruscanRomansIntro.route) { launchSingleTop = true } },
                            onNavigateToTensAndHundreds = { navController.navigate(Screen.EtruscanRomanTensIntro.route) { launchSingleTop = true } },
                            onNavigateToHundredsAndThousands = { navController.navigate(Screen.HundredsAndThousandsIntro.route) { launchSingleTop = true } },
                            onNavigateToRepresentYou = { navController.navigate(Screen.IRepresentYou.route) { launchSingleTop = true } },
                            onNavigateToCalculi = { navController.navigate(Screen.Calculi.route) { launchSingleTop = true } },
                            onNavigateToHandsOnYupana = { navController.navigate(Screen.HandsOnYupana.route) { launchSingleTop = true } },
                            onNavigateToLargeNumbers = { navController.navigate(Screen.LargeNumbersIntro.route) { launchSingleTop = true } },
                            onNavigateToQuipuOnTheYupana = { navController.navigate(Screen.QuipuOnTheYupanaIntro.route) { launchSingleTop = true } },
                            onNavigateToAbacusHistory = { navController.navigate(Screen.AbacusHistoryIntro.route) { launchSingleTop = true } },
                            onNavigateToSorobanWriting = { navController.navigate(Screen.SorobanWriting.route) },
                            onNavigateToSuanpanWriting = { navController.navigate(Screen.SuanpanWriting.route) },
                            onNavigateToSchyotyWriting = { navController.navigate(Screen.SchyotyWriting.route) },
                            onNavigateToLargeNumbersWriting = { navController.navigate(Screen.LargeNumbersWritingIntro.route) }
                        )
                    }
                    composable(Screen.BuildingLikeAMesoamericanIntro.route) {
                        BuildingLikeAMesoamericanIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(Screen.AnotherWayToCount.route, fallback = Screen.AnotherWayToCount.route)
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.BuildingLikeAMesoamerican.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.BuildingLikeAMesoamerican.route) {
                        BuildingLikeAMesoamericanScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigateToAnotherWayToCount = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.BuildingLikeEtruscanRomansIntro.route) {
                        BuildingLikeEtruscanRomansIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(Screen.AnotherWayToCount.route, fallback = Screen.AnotherWayToCount.route)
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.BuildingLikeEtruscanRomans.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.BuildingLikeEtruscanRomans.route) {
                        BuildingLikeEtruscanRomansScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigateToAnotherWayToCount = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.EtruscanRomanTensIntro.route) {
                        EtruscanRomanTensIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(Screen.AnotherWayToCount.route, fallback = Screen.AnotherWayToCount.route)
                            },
                            onNavigateNext = { navController.navigate(Screen.EtruscanRomanTensLikeBefore.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.EtruscanRomanTensLikeBefore.route) {
                        EtruscanRomanTensLikeBeforeScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.EtruscanRomanTensIntro.route, false)) {
                                    navController.navigate(Screen.EtruscanRomanTensIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.EtruscanRomanTensBetween.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.EtruscanRomanTensBetween.route) {
                        EtruscanRomanTensBetweenScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.EtruscanRomanTensLikeBefore.route, false)) {
                                    navController.navigate(Screen.EtruscanRomanTensLikeBefore.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.EtruscanRomanTensNothingChanges.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.EtruscanRomanTensNothingChanges.route) {
                        EtruscanRomanTensNothingChangesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.EtruscanRomanTensBetween.route, false)) {
                                    navController.navigate(Screen.EtruscanRomanTensBetween.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.EtruscanRomanTensThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.EtruscanRomanTensThinking.route) {
                        EtruscanRomanTensThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.EtruscanRomanTensNothingChanges.route, false)) {
                                    navController.navigate(Screen.EtruscanRomanTensNothingChanges.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.EtruscanRomanTensTenNotOne.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.EtruscanRomanTensTenNotOne.route) {
                        EtruscanRomanTensTenNotOneScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.EtruscanRomanTensThinking.route, false)) {
                                    navController.navigate(Screen.EtruscanRomanTensThinking.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.EtruscanRomanTensAndNow.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.EtruscanRomanTensAndNow.route) {
                        EtruscanRomanTensAndNowScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.EtruscanRomanTensTenNotOne.route, false)) {
                                    navController.navigate(Screen.EtruscanRomanTensTenNotOne.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.EtruscanRomanTensConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.EtruscanRomanTensConclusion.route) {
                        EtruscanRomanTensConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.EtruscanRomanTensAndNow.route, false)) {
                                    navController.navigate(Screen.EtruscanRomanTensAndNow.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToAnotherWayToCount = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.HundredsAndThousandsIntro.route) {
                        HundredsAndThousandsIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(Screen.AnotherWayToCount.route, fallback = Screen.AnotherWayToCount.route)
                            },
                            onNavigateNext = { navController.navigate(Screen.HundredsAndThousandsAppend.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.HundredsAndThousandsAppend.route) {
                        HundredsAndThousandsAppendScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HundredsAndThousandsIntro.route, false)) {
                                    navController.navigate(Screen.HundredsAndThousandsIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.HundredsAndThousandsNewOrders.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.HundredsAndThousandsNewOrders.route) {
                        HundredsAndThousandsNewOrdersScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HundredsAndThousandsAppend.route, false)) {
                                    navController.navigate(Screen.HundredsAndThousandsAppend.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.HundredsAndThousandsThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.HundredsAndThousandsThinking.route) {
                        HundredsAndThousandsThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HundredsAndThousandsNewOrders.route, false)) {
                                    navController.navigate(Screen.HundredsAndThousandsNewOrders.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.HundredsAndThousandsContinue.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.HundredsAndThousandsContinue.route) {
                        HundredsAndThousandsContinueScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HundredsAndThousandsThinking.route, false)) {
                                    navController.navigate(Screen.HundredsAndThousandsThinking.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.HundredsAndThousandsModify.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.HundredsAndThousandsModify.route) {
                        HundredsAndThousandsModifyScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HundredsAndThousandsContinue.route, false)) {
                                    navController.navigate(Screen.HundredsAndThousandsContinue.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.HundredsAndThousandsNewOldLogic.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.HundredsAndThousandsNewOldLogic.route) {
                        HundredsAndThousandsNewOldLogicScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HundredsAndThousandsModify.route, false)) {
                                    navController.navigate(Screen.HundredsAndThousandsModify.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.HundredsAndThousandsConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.HundredsAndThousandsConclusion.route) {
                        HundredsAndThousandsConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HundredsAndThousandsNewOldLogic.route, false)) {
                                    navController.navigate(Screen.HundredsAndThousandsNewOldLogic.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToAnotherWayToCount = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.IRepresentYou.route) {
                        RepresentYouScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToAnotherWayToCount = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.MesoamericanOrdersIntro.route) {
                        MesoamericanOrdersIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(Screen.AnotherWayToCount.route, fallback = Screen.AnotherWayToCount.route)
                            },
                            onNavigateNext = { navController.navigate(Screen.MesoamericanOrdersFirstValue.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MesoamericanOrdersFirstValue.route) {
                        MesoamericanOrdersFirstValueScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MesoamericanOrdersIntro.route, false)) {
                                    navController.navigate(Screen.MesoamericanOrdersIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MesoamericanOrdersLastValue.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MesoamericanOrdersLastValue.route) {
                        MesoamericanOrdersLastValueScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MesoamericanOrdersFirstValue.route, false)) {
                                    navController.navigate(Screen.MesoamericanOrdersFirstValue.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MesoamericanOrdersAncientCalendar.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MesoamericanOrdersAncientCalendar.route) {
                        MesoamericanOrdersAncientCalendarScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MesoamericanOrdersLastValue.route, false)) {
                                    navController.navigate(Screen.MesoamericanOrdersLastValue.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MesoamericanOrdersDifferent.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MesoamericanOrdersDifferent.route) {
                        MesoamericanOrdersDifferentIsNotWrongScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MesoamericanOrdersAncientCalendar.route, false)) {
                                    navController.navigate(Screen.MesoamericanOrdersAncientCalendar.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MesoamericanOrdersNextOrders.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MesoamericanOrdersNextOrders.route) {
                        MesoamericanOrdersNextOrdersScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MesoamericanOrdersDifferent.route, false)) {
                                    navController.navigate(Screen.MesoamericanOrdersDifferent.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MesoamericanOrdersThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MesoamericanOrdersThinking.route) {
                        MesoamericanOrdersThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MesoamericanOrdersNextOrders.route, false)) {
                                    navController.navigate(Screen.MesoamericanOrdersNextOrders.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MesoamericanOrdersNotLikeThis.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MesoamericanOrdersNotLikeThis.route) {
                        MesoamericanOrdersItIsNotLikeThisScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MesoamericanOrdersThinking.route, false)) {
                                    navController.navigate(Screen.MesoamericanOrdersThinking.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MesoamericanOrdersConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MesoamericanOrdersConclusion.route) {
                        MesoamericanOrdersConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MesoamericanOrdersNotLikeThis.route, false)) {
                                    navController.navigate(Screen.MesoamericanOrdersNotLikeThis.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToAnotherWayToCount = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.TextOrNumberIntro.route) {
                        TextOrNumberIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(Screen.AnotherWayToCount.route, fallback = Screen.AnotherWayToCount.route)
                            },
                            onNavigateNext = { navController.navigate(Screen.TextOrNumberMemory.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.TextOrNumberMemory.route) {
                        TextOrNumberMemoryScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.TextOrNumberIntro.route, false)) {
                                    navController.navigate(Screen.TextOrNumberIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.TextOrNumberToday.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.TextOrNumberToday.route) {
                        TextOrNumberTodayScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.TextOrNumberMemory.route, false)) {
                                    navController.navigate(Screen.TextOrNumberMemory.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.TextOrNumberOrigin.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.TextOrNumberOrigin.route) {
                        TextOrNumberOriginScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.TextOrNumberToday.route, false)) {
                                    navController.navigate(Screen.TextOrNumberToday.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.TextOrNumberWhatWeSee.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.TextOrNumberWhatWeSee.route) {
                        TextOrNumberWhatWeSeeScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.TextOrNumberOrigin.route, false)) {
                                    navController.navigate(Screen.TextOrNumberOrigin.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.TextOrNumberThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.TextOrNumberThinking.route) {
                        TextOrNumberThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.TextOrNumberWhatWeSee.route, false)) {
                                    navController.navigate(Screen.TextOrNumberWhatWeSee.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.TextOrNumberBorrowing.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.TextOrNumberBorrowing.route) {
                        TextOrNumberBorrowingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.TextOrNumberThinking.route, false)) {
                                    navController.navigate(Screen.TextOrNumberThinking.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.TextOrNumberConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.TextOrNumberConclusion.route) {
                        TextOrNumberConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.TextOrNumberBorrowing.route, false)) {
                                    navController.navigate(Screen.TextOrNumberBorrowing.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToAnotherWayToCount = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.MissingNumbersIntro.route) {
                        MissingNumbersIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(Screen.AnotherWayToCount.route, fallback = Screen.AnotherWayToCount.route)
                            },
                            onNavigateNext = { navController.navigate(Screen.MissingNumbersOneByOne.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MissingNumbersOneByOne.route) {
                        MissingNumbersOneByOneScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MissingNumbersIntro.route, false)) {
                                    navController.navigate(Screen.MissingNumbersIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MissingNumbersDifferentSymbols.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MissingNumbersDifferentSymbols.route) {
                        MissingNumbersDifferentSymbolsScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MissingNumbersOneByOne.route, false)) {
                                    navController.navigate(Screen.MissingNumbersOneByOne.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MissingNumbersNextNumbers.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MissingNumbersNextNumbers.route) {
                        MissingNumbersNextNumbersScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MissingNumbersDifferentSymbols.route, false)) {
                                    navController.navigate(Screen.MissingNumbersDifferentSymbols.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MissingNumbersThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MissingNumbersThinking.route) {
                        MissingNumbersThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MissingNumbersNextNumbers.route, false)) {
                                    navController.navigate(Screen.MissingNumbersNextNumbers.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MissingNumbersLackOfEvidence.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MissingNumbersLackOfEvidence.route) {
                        MissingNumbersLackOfEvidenceScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MissingNumbersThinking.route, false)) {
                                    navController.navigate(Screen.MissingNumbersThinking.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MissingNumbersNumberTen.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MissingNumbersNumberTen.route) {
                        MissingNumbersNumberTenScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MissingNumbersLackOfEvidence.route, false)) {
                                    navController.navigate(Screen.MissingNumbersLackOfEvidence.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MissingNumbersConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MissingNumbersConclusion.route) {
                        MissingNumbersConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MissingNumbersNumberTen.route, false)) {
                                    navController.navigate(Screen.MissingNumbersNumberTen.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToAnotherWayToCount = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.IPreferThisIntro.route) {
                        IPreferThisIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(Screen.AnotherWayToCount.route, fallback = Screen.AnotherWayToCount.route)
                            },
                            onNavigateNext = { navController.navigate(Screen.IPreferThisNumberBefore.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.IPreferThisNumberBefore.route) {
                        IPreferThisNumberBeforeScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.IPreferThisIntro.route, false)) {
                                    navController.navigate(Screen.IPreferThisIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.IPreferThisNumberFour.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.IPreferThisNumberFour.route) {
                        IPreferThisNumberFourScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.IPreferThisNumberBefore.route, false)) {
                                    navController.navigate(Screen.IPreferThisNumberBefore.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.IPreferThisNumberNine.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.IPreferThisNumberNine.route) {
                        IPreferThisNumberNineScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.IPreferThisNumberFour.route, false)) {
                                    navController.navigate(Screen.IPreferThisNumberFour.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.IPreferThisThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.IPreferThisThinking.route) {
                        IPreferThisThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.IPreferThisNumberNine.route, false)) {
                                    navController.navigate(Screen.IPreferThisNumberNine.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.IPreferThisOrientation.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.IPreferThisOrientation.route) {
                        IPreferThisOrientationScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.IPreferThisThinking.route, false)) {
                                    navController.navigate(Screen.IPreferThisThinking.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.IPreferThisConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.IPreferThisConclusion.route) {
                        IPreferThisConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.IPreferThisOrientation.route, false)) {
                                    navController.navigate(Screen.IPreferThisOrientation.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToAnotherWayToCount = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.QuipusIntro.route) {
                        QuipusIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(Screen.AnotherWayToCount.route, fallback = Screen.AnotherWayToCount.route)
                            },
                            onNavigateNext = { navController.navigate(Screen.QuipusOneOfTheFirst.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.QuipusOneOfTheFirst.route) {
                        QuipusOneOfTheFirstScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.QuipusIntro.route, false)) {
                                    navController.navigate(Screen.QuipusIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.QuipusHowItWorks.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.QuipusHowItWorks.route) {
                        QuipusHowItWorksScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.QuipusOneOfTheFirst.route, false)) {
                                    navController.navigate(Screen.QuipusOneOfTheFirst.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.QuipusSmallNumbers.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.QuipusSmallNumbers.route) {
                        QuipusSmallNumbersScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.QuipusHowItWorks.route, false)) {
                                    navController.navigate(Screen.QuipusHowItWorks.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.QuipusLargeNumbers.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.QuipusLargeNumbers.route) {
                        QuipusLargeNumbersScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.QuipusSmallNumbers.route, false)) {
                                    navController.navigate(Screen.QuipusSmallNumbers.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.QuipusQuestion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.QuipusQuestion.route) {
                        QuipusQuestionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.QuipusLargeNumbers.route, false)) {
                                    navController.navigate(Screen.QuipusLargeNumbers.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.QuipusConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.QuipusConclusion.route) {
                        QuipusConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.QuipusQuestion.route, false)) {
                                    navController.navigate(Screen.QuipusQuestion.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToAnotherWayToCount = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.PracticingWithQuipusIntro.route) {
                        PracticingWithQuipusIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(Screen.AnotherWayToCount.route, fallback = Screen.AnotherWayToCount.route)
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.PracticingWithQuipus.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.PracticingWithQuipus.route) {
                        PracticingWithQuipusScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            restoreStep = navController.previousBackStackEntry == null,
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigateToAnotherWayToCount = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.UniverseExpansion.route) {
                        UniverseExpansionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            restoreStep = navController.previousBackStackEntry == null,
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.WhereAreWeFrom.route,
                                    fallback = Screen.WhereAreWeFrom.route
                                )
                            },
                            onNavigateToWhereAreWeFrom = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.SharedOriginIntro.route) {
                        SharedOriginIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SharedOriginExpanding.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SharedOriginExpanding.route) {
                        SharedOriginExpandingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SharedOriginIntro.route, false)) {
                                    navController.navigate(Screen.SharedOriginIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SharedOriginThink.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SharedOriginThink.route) {
                        SharedOriginThinkScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SharedOriginExpanding.route, false)) {
                                    navController.navigate(Screen.SharedOriginExpanding.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SharedOriginHistory.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SharedOriginHistory.route) {
                        SharedOriginHistoryScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SharedOriginThink.route, false)) {
                                    navController.navigate(Screen.SharedOriginThink.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SharedOriginCmb.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SharedOriginCmb.route) {
                        SharedOriginCmbScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SharedOriginHistory.route, false)) {
                                    navController.navigate(Screen.SharedOriginHistory.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SharedOriginContract.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SharedOriginContract.route) {
                        SharedOriginContractScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SharedOriginCmb.route, false)) {
                                    navController.navigate(Screen.SharedOriginCmb.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SharedOriginConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SharedOriginConclusion.route) {
                        SharedOriginConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SharedOriginContract.route, false)) {
                                    navController.navigate(Screen.SharedOriginContract.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToWhereAreWeFrom = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.MatterAndEnergyIntro.route) {
                        MatterAndEnergyIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MatterAndEnergyTransformation.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MatterAndEnergyTransformation.route) {
                        MatterAndEnergyTransformationScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MatterAndEnergyIntro.route, false)) {
                                    navController.navigate(Screen.MatterAndEnergyIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MatterAndEnergyLaw.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MatterAndEnergyLaw.route) {
                        MatterAndEnergyLawScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MatterAndEnergyTransformation.route, false)) {
                                    navController.navigate(Screen.MatterAndEnergyTransformation.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MatterAndEnergyQuestion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MatterAndEnergyQuestion.route) {
                        MatterAndEnergyQuestionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MatterAndEnergyLaw.route, false)) {
                                    navController.navigate(Screen.MatterAndEnergyLaw.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MatterAndEnergyEnergy.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MatterAndEnergyEnergy.route) {
                        MatterAndEnergyEnergyScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MatterAndEnergyQuestion.route, false)) {
                                    navController.navigate(Screen.MatterAndEnergyQuestion.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MatterAndEnergyTogether.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MatterAndEnergyTogether.route) {
                        MatterAndEnergyTogetherScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MatterAndEnergyEnergy.route, false)) {
                                    navController.navigate(Screen.MatterAndEnergyEnergy.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MatterAndEnergyConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MatterAndEnergyConclusion.route) {
                        MatterAndEnergyConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MatterAndEnergyTogether.route, false)) {
                                    navController.navigate(Screen.MatterAndEnergyTogether.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToWhereAreWeFrom = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.SharingWithWhomIntro.route) {
                        SharingWithWhomIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SharingWithWhomNobody.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SharingWithWhomNobody.route) {
                        SharingWithWhomNobodyScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SharingWithWhomIntro.route, false)) {
                                    navController.navigate(Screen.SharingWithWhomIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SharingWithWhomThink.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SharingWithWhomThink.route) {
                        SharingWithWhomThinkScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SharingWithWhomNobody.route, false)) {
                                    navController.navigate(Screen.SharingWithWhomNobody.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SharingWithWhomScenario.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SharingWithWhomScenario.route) {
                        SharingWithWhomScenarioScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SharingWithWhomThink.route, false)) {
                                    navController.navigate(Screen.SharingWithWhomThink.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SharingWithWhomEmptyRegion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SharingWithWhomEmptyRegion.route) {
                        SharingWithWhomEmptyRegionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SharingWithWhomScenario.route, false)) {
                                    navController.navigate(Screen.SharingWithWhomScenario.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SharingWithWhomConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SharingWithWhomConclusion.route) {
                        SharingWithWhomConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SharingWithWhomEmptyRegion.route, false)) {
                                    navController.navigate(Screen.SharingWithWhomEmptyRegion.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToWhereAreWeFrom = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.TheSameResultIntro.route) {
                        TheSameResultIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.TheSameResultOurBody.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.TheSameResultOurBody.route) {
                        TheSameResultOurBodyScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.TheSameResultIntro.route, false)) {
                                    navController.navigate(Screen.TheSameResultIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.TheSameResultTheyWereTogether.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.TheSameResultTheyWereTogether.route) {
                        TheSameResultTheyWereTogetherScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.TheSameResultOurBody.route, false)) {
                                    navController.navigate(Screen.TheSameResultOurBody.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.TheSameResultSplittingAgain.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.TheSameResultSplittingAgain.route) {
                        TheSameResultSplittingAgainScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.TheSameResultTheyWereTogether.route, false)) {
                                    navController.navigate(Screen.TheSameResultTheyWereTogether.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.TheSameResultThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.TheSameResultThinking.route) {
                        TheSameResultThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.TheSameResultSplittingAgain.route, false)) {
                                    navController.navigate(Screen.TheSameResultSplittingAgain.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.TheSameResultConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.TheSameResultConclusion.route) {
                        TheSameResultConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.TheSameResultThinking.route, false)) {
                                    navController.navigate(Screen.TheSameResultThinking.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToWhereAreWeFrom = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.HalfPieceIntro.route) {
                        HalfPieceIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.HalfPieceOurselves.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.HalfPieceOurselves.route) {
                        HalfPieceOurselvesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HalfPieceIntro.route, false)) {
                                    navController.navigate(Screen.HalfPieceIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.HalfPiecePaper.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.HalfPiecePaper.route) {
                        HalfPiecePaperScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HalfPieceOurselves.route, false)) {
                                    navController.navigate(Screen.HalfPieceOurselves.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.HalfPieceRepresentation.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.HalfPieceRepresentation.route) {
                        HalfPieceRepresentationScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HalfPiecePaper.route, false)) {
                                    navController.navigate(Screen.HalfPiecePaper.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.HalfPieceTogether.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.HalfPieceTogether.route) {
                        HalfPieceTogetherScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HalfPieceRepresentation.route, false)) {
                                    navController.navigate(Screen.HalfPieceRepresentation.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.HalfPieceSplit.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.HalfPieceSplit.route) {
                        HalfPieceSplitScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HalfPieceTogether.route, false)) {
                                    navController.navigate(Screen.HalfPieceTogether.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.HalfPieceThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.HalfPieceThinking.route) {
                        HalfPieceThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HalfPieceSplit.route, false)) {
                                    navController.navigate(Screen.HalfPieceSplit.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.HalfPieceSides.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.HalfPieceSides.route) {
                        HalfPieceSidesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HalfPieceThinking.route, false)) {
                                    navController.navigate(Screen.HalfPieceThinking.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.HalfPieceAnother.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.HalfPieceAnother.route) {
                        HalfPieceAnotherScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HalfPieceSides.route, false)) {
                                    navController.navigate(Screen.HalfPieceSides.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.HalfPieceConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.HalfPieceConclusion.route) {
                        HalfPieceConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HalfPieceAnother.route, false)) {
                                    navController.navigate(Screen.HalfPieceAnother.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToWhereAreWeFrom = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.ExpandingIntro.route) {
                        ExpandingIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.ExpandingHands.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ExpandingHands.route) {
                        ExpandingHandsScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.ExpandingIntro.route, false)) {
                                    navController.navigate(Screen.ExpandingIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.ExpandingSomethingMore.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ExpandingSomethingMore.route) {
                        ExpandingSomethingMoreScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.ExpandingHands.route, false)) {
                                    navController.navigate(Screen.ExpandingHands.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.ExpandingPlane.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ExpandingPlane.route) {
                        ExpandingPlaneScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.ExpandingSomethingMore.route, false)) {
                                    navController.navigate(Screen.ExpandingSomethingMore.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.ExpandingThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ExpandingThinking.route) {
                        ExpandingThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.ExpandingPlane.route, false)) {
                                    navController.navigate(Screen.ExpandingPlane.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.ExpandingDimensions.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ExpandingDimensions.route) {
                        ExpandingDimensionsScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.ExpandingThinking.route, false)) {
                                    navController.navigate(Screen.ExpandingThinking.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.ExpandingConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ExpandingConclusion.route) {
                        ExpandingConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.ExpandingDimensions.route, false)) {
                                    navController.navigate(Screen.ExpandingDimensions.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToWhereAreWeFrom = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.GroupingThrees.route) {
                        GroupingThreesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToWhereAreWeFrom = {
                                if (!navController.popBackStack(Screen.WhereAreWeFrom.route, false)) {
                                    navController.navigate(Screen.WhereAreWeFrom.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.CountingWithBonesIntro.route) {
                        CountingWithBonesIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.CountingWithBonesGame.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.CountingWithBonesGame.route) {
                        CountingWithBonesGameScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.CountingWithBonesIntro.route, false)) {
                                    navController.navigate(Screen.CountingWithBonesIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.CountingWithBonesPractice.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.CountingWithBonesPractice.route) {
                        CountingWithBonesPracticeScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.CountingWithBonesGame.route, false)) {
                                    navController.navigate(Screen.CountingWithBonesGame.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToFirstSteps = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.RunningAndGrowing.route) {
                        RunningAndGrowingScreen(
                            scrollState = hubScrollStates.getValue(HubScroll.RUNNING_AND_GROWING),
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Index.route, false)) {
                                    navController.navigate(Screen.Index.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToCongratulation = { navController.navigate(Screen.Congratulation.route) { launchSingleTop = true } },
                            onNavigateToAddingTheSameNumber = { navController.navigate(Screen.AddingSameNumbersIntro.route) { launchSingleTop = true } },
                            onNavigateToTheResultIs = { navController.navigate(Screen.TheResultIs.route) { launchSingleTop = true } },
                            onNavigateToInversion = { navController.navigate(Screen.InversionIntro.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.RoadToSomewhere.route) {
                        RoadToSomewhereScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            scrollState = roadToSomewhereScrollState,
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Index.route, false)) {
                                    navController.navigate(Screen.Index.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToWalkAmongNumbers = { navController.navigate(Screen.WalkAmongNumbersIntro.route) { launchSingleTop = true } },
                            onNavigateToCarryingInAddition = { navController.navigate(Screen.CarryingInAdditionIntro.route) { launchSingleTop = true } },
                            onNavigateToOrderOfAddition = { navController.navigate(Screen.OrderOfAdditionIntro.route) { launchSingleTop = true } },
                            onNavigateToPlayingWithAxioms = { navController.navigate(Screen.PlayingWithAxiomsGame.route) { launchSingleTop = true } },
                            onNavigateToRunningAmongNumbers = { navController.navigate(Screen.RunningAmongNumbersIntro.route) { launchSingleTop = true } },
                            onNavigateToCarryOrNotCarry = { navController.navigate(Screen.CarryOrNotCarryIntro.route) { launchSingleTop = true } },
                            onNavigateToAdvancingAndComplementing = { navController.navigate(Screen.AdvancingAndComplementingIntro.route) { launchSingleTop = true } },
                            onNavigateToSunTzuAddition = { navController.navigate(Screen.SunTzuAdditionIntro.route) { launchSingleTop = true } },
                            onNavigateToPracticingAddition = { navController.navigate(Screen.PracticingAdditionPractice.route) { launchSingleTop = true } },
                            onNavigateToPracticingAdditionTyped = { navController.navigate(Screen.PracticingAdditionTypedIntro.route) { launchSingleTop = true } },
                            onNavigateToPracticingAdditionChosen = { navController.navigate(Screen.PracticingAdditionChosenGame.route) { launchSingleTop = true } },
                            onNavigateToCongratulation = { navController.navigate(Screen.Congratulation.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SunTzuAdditionIntro.route) {
                        SunTzuAdditionIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SunTzuAdditionMorale.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SunTzuAdditionMorale.route) {
                        SunTzuAdditionMoraleScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SunTzuAdditionIntro.route, false)) {
                                    navController.navigate(Screen.SunTzuAdditionIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SunTzuAdditionHeaven.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SunTzuAdditionHeaven.route) {
                        SunTzuAdditionHeavenScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SunTzuAdditionMorale.route, false)) {
                                    navController.navigate(Screen.SunTzuAdditionMorale.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SunTzuAdditionTerrain.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SunTzuAdditionTerrain.route) {
                        SunTzuAdditionTerrainScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SunTzuAdditionHeaven.route, false)) {
                                    navController.navigate(Screen.SunTzuAdditionHeaven.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SunTzuAdditionCommander.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SunTzuAdditionCommander.route) {
                        SunTzuAdditionCommanderScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SunTzuAdditionTerrain.route, false)) {
                                    navController.navigate(Screen.SunTzuAdditionTerrain.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SunTzuAdditionMethod.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SunTzuAdditionMethod.route) {
                        SunTzuAdditionMethodScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SunTzuAdditionCommander.route, false)) {
                                    navController.navigate(Screen.SunTzuAdditionCommander.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SunTzuAdditionConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SunTzuAdditionConclusion.route) {
                        SunTzuAdditionConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.SunTzuAdditionMethod.route, false)) {
                                    navController.navigate(Screen.SunTzuAdditionMethod.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToRoadToSomewhere = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.PracticingAdditionPractice.route) {
                        PracticingAdditionPracticeScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.PracticingAdditionRoad.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.PracticingAdditionRoad.route) {
                        PracticingAdditionRoadScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToRoadToSomewhere = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.PracticingAdditionTypedIntro.route) {
                        PracticingAdditionTypedIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.PracticingAdditionTypedGame.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.PracticingAdditionTypedGame.route) {
                        PracticingAdditionTypedGameScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToRoadToSomewhere = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.PracticingAdditionChosenGame.route) {
                        PracticingAdditionChosenGameScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.RoadToSomewhere.route,
                                    fallback = Screen.RoadToSomewhere.route
                                )
                            },
                            onNavigateToRoadToSomewhere = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.CarryOrNotCarryIntro.route) {
                        CarryOrNotCarryIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.CarryOrNotCarryGame.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.CarryOrNotCarryGame.route) {
                        CarryOrNotCarryScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToRoadToSomewhere = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.AdvancingAndComplementingIntro.route) {
                        AdvancingAndComplementingIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.AdvancingAndComplementingComplement.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AdvancingAndComplementingComplement.route) {
                        AdvancingAndComplementingComplementScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.AdvancingAndComplementingIntro.route, false)) {
                                    navController.navigate(Screen.AdvancingAndComplementingIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.AdvancingAndComplementingOurselves.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AdvancingAndComplementingOurselves.route) {
                        AdvancingAndComplementingOurselvesScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.AdvancingAndComplementingComplement.route, false)) {
                                    navController.navigate(Screen.AdvancingAndComplementingComplement.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.AdvancingAndComplementingLimit.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AdvancingAndComplementingLimit.route) {
                        AdvancingAndComplementingLimitScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.AdvancingAndComplementingOurselves.route, false)) {
                                    navController.navigate(Screen.AdvancingAndComplementingOurselves.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.AdvancingAndComplementingExercising.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AdvancingAndComplementingExercising.route) {
                        AdvancingAndComplementingExercisingScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.AdvancingAndComplementingLimit.route, false)) {
                                    navController.navigate(Screen.AdvancingAndComplementingLimit.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.AdvancingAndComplementingThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AdvancingAndComplementingThinking.route) {
                        AdvancingAndComplementingThinkingScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.AdvancingAndComplementingExercising.route, false)) {
                                    navController.navigate(Screen.AdvancingAndComplementingExercising.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.AdvancingAndComplementingConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AdvancingAndComplementingConclusion.route) {
                        AdvancingAndComplementingConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.AdvancingAndComplementingThinking.route, false)) {
                                    navController.navigate(Screen.AdvancingAndComplementingThinking.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToRoadToSomewhere = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.WalkAmongNumbersIntro.route) {
                        WalkAmongNumbersIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.WalkAmongNumbersRoads.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.WalkAmongNumbersRoads.route) {
                        WalkAmongNumbersRoadsScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.WalkAmongNumbersIntro.route, false)) {
                                    navController.navigate(Screen.WalkAmongNumbersIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.WalkAmongNumbersIncaRoads.route, false)) {
                                    navController.navigate(Screen.WalkAmongNumbersIncaRoads.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.WalkAmongNumbersIncaRoads.route) {
                        WalkAmongNumbersIncaRoadsScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.WalkAmongNumbersRoads.route, false)) {
                                    navController.navigate(Screen.WalkAmongNumbersRoads.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.WalkAmongNumbersAxes.route, false)) {
                                    navController.navigate(Screen.WalkAmongNumbersAxes.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.WalkAmongNumbersAxes.route) {
                        WalkAmongNumbersAxesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.WalkAmongNumbersIncaRoads.route, false)) {
                                    navController.navigate(Screen.WalkAmongNumbersIncaRoads.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.WalkAmongNumbersHands.route, false)) {
                                    navController.navigate(Screen.WalkAmongNumbersHands.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.WalkAmongNumbersHands.route) {
                        WalkAmongNumbersHandsScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.WalkAmongNumbersAxes.route, false)) {
                                    navController.navigate(Screen.WalkAmongNumbersAxes.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.WalkAmongNumbersQuestion.route, false)) {
                                    navController.navigate(Screen.WalkAmongNumbersQuestion.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.WalkAmongNumbersQuestion.route) {
                        WalkAmongNumbersQuestionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.WalkAmongNumbersHands.route, false)) {
                                    navController.navigate(Screen.WalkAmongNumbersHands.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.WalkAmongNumbersConclusion.route, false)) {
                                    navController.navigate(Screen.WalkAmongNumbersConclusion.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.WalkAmongNumbersConclusion.route) {
                        WalkAmongNumbersConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.WalkAmongNumbersQuestion.route, false)) {
                                    navController.navigate(Screen.WalkAmongNumbersQuestion.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToRoadToSomewhere = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.CarryingInAdditionIntro.route) {
                        CarryingInAdditionIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.CarryingInAdditionAdding.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.CarryingInAdditionAdding.route) {
                        CarryingInAdditionAddingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.CarryingInAdditionIntro.route, false)) {
                                    navController.navigate(Screen.CarryingInAdditionIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.CarryingInAdditionHiddenZero.route, false)) {
                                    navController.navigate(Screen.CarryingInAdditionHiddenZero.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.CarryingInAdditionHiddenZero.route) {
                        CarryingInAdditionHiddenZeroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.CarryingInAdditionAdding.route, false)) {
                                    navController.navigate(Screen.CarryingInAdditionAdding.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.CarryingInAdditionQuestion.route, false)) {
                                    navController.navigate(Screen.CarryingInAdditionQuestion.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.CarryingInAdditionQuestion.route) {
                        CarryingInAdditionQuestionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.CarryingInAdditionHiddenZero.route, false)) {
                                    navController.navigate(Screen.CarryingInAdditionHiddenZero.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.CarryingInAdditionIdentity.route, false)) {
                                    navController.navigate(Screen.CarryingInAdditionIdentity.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.CarryingInAdditionIdentity.route) {
                        CarryingInAdditionIdentityScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.CarryingInAdditionQuestion.route, false)) {
                                    navController.navigate(Screen.CarryingInAdditionQuestion.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.CarryingInAdditionZeroInHands.route, false)) {
                                    navController.navigate(Screen.CarryingInAdditionZeroInHands.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.CarryingInAdditionZeroInHands.route) {
                        CarryingInAdditionZeroInHandsScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.CarryingInAdditionIdentity.route, false)) {
                                    navController.navigate(Screen.CarryingInAdditionIdentity.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.CarryingInAdditionConclusion.route, false)) {
                                    navController.navigate(Screen.CarryingInAdditionConclusion.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.CarryingInAdditionConclusion.route) {
                        CarryingInAdditionConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.CarryingInAdditionZeroInHands.route, false)) {
                                    navController.navigate(Screen.CarryingInAdditionZeroInHands.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToRoadToSomewhere = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.AddingSameNumbersIntro.route) {
                        AddingSameNumbersIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.AddingSameNumbersBody.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AddingSameNumbersBody.route) {
                        AddingSameNumbersBodyScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.AddingSameNumbersIntro.route, false)) {
                                    navController.navigate(Screen.AddingSameNumbersIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.AddingSameNumbersThink.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AddingSameNumbersThink.route) {
                        AddingSameNumbersThinkScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.AddingSameNumbersBody.route, false)) {
                                    navController.navigate(Screen.AddingSameNumbersBody.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.AddingSameNumbersCountOne.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AddingSameNumbersCountOne.route) {
                        AddingSameNumbersCountOneScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.AddingSameNumbersThink.route, false)) {
                                    navController.navigate(Screen.AddingSameNumbersThink.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.AddingSameNumbersCountFive.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AddingSameNumbersCountFive.route) {
                        AddingSameNumbersCountFiveScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.AddingSameNumbersCountOne.route, false)) {
                                    navController.navigate(Screen.AddingSameNumbersCountOne.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.AddingSameNumbersQuestion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AddingSameNumbersQuestion.route) {
                        AddingSameNumbersQuestionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.AddingSameNumbersCountFive.route, false)) {
                                    navController.navigate(Screen.AddingSameNumbersCountFive.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.AddingSameNumbersNewSign.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AddingSameNumbersNewSign.route) {
                        AddingSameNumbersNewSignScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.AddingSameNumbersQuestion.route, false)) {
                                    navController.navigate(Screen.AddingSameNumbersQuestion.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.AddingSameNumbersConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AddingSameNumbersConclusion.route) {
                        AddingSameNumbersConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.AddingSameNumbersNewSign.route, false)) {
                                    navController.navigate(Screen.AddingSameNumbersNewSign.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToRunningAndGrowing = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.TheResultIs.route) {
                        GameReturn(navController, ReturnHub.RunningAndGrowing, Screen.RunningAndGrowing.route) {
                            TheResultIsScreen(
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore },
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                        navController.navigate(Screen.RunningAndGrowing.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                }
                            )
                        }
                    }
                    composable(Screen.InversionIntro.route) {
                        InversionIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.InversionSquaresGoingUp.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.InversionSquaresGoingUp.route) {
                        InversionSquaresGoingUpScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.InversionIntro.route, false)) {
                                    navController.navigate(Screen.InversionIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.InversionSquaresLyingDown.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.InversionSquaresLyingDown.route) {
                        InversionSquaresLyingDownScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.InversionSquaresGoingUp.route, false)) {
                                    navController.navigate(Screen.InversionSquaresGoingUp.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.InversionQuestion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.InversionQuestion.route) {
                        InversionQuestionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.InversionSquaresLyingDown.route, false)) {
                                    navController.navigate(Screen.InversionSquaresLyingDown.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.InversionOrder.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.InversionOrder.route) {
                        InversionOrderScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.InversionQuestion.route, false)) {
                                    navController.navigate(Screen.InversionQuestion.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.InversionConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.InversionConclusion.route) {
                        InversionConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.InversionOrder.route, false)) {
                                    navController.navigate(Screen.InversionOrder.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToRunningAndGrowing = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.DrawingTheTableOfZeroIntro.route) {
                        DrawingTheTableOfZeroIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.DrawingTheTableOfZeroRule.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.DrawingTheTableOfZeroRule.route) {
                        DrawingTheTableOfZeroRuleScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.DrawingTheTableOfZeroIntro.route, false)) {
                                    navController.navigate(Screen.DrawingTheTableOfZeroIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.DrawingTheTableOfZeroTable.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.DrawingTheTableOfZeroTable.route) {
                        DrawingTheTableOfZeroTableScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.DrawingTheTableOfZeroRule.route, false)) {
                                    navController.navigate(Screen.DrawingTheTableOfZeroRule.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.DrawingTheTableOfZeroDrawing.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.DrawingTheTableOfZeroDrawing.route) {
                        DrawingTheTableOfZeroDrawingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.DrawingTheTableOfZeroTable.route, false)) {
                                    navController.navigate(Screen.DrawingTheTableOfZeroTable.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.DrawingTheTableOfZeroQuestion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.DrawingTheTableOfZeroQuestion.route) {
                        DrawingTheTableOfZeroQuestionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.DrawingTheTableOfZeroDrawing.route, false)) {
                                    navController.navigate(Screen.DrawingTheTableOfZeroDrawing.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.DrawingTheTableOfZeroFlatLine.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.DrawingTheTableOfZeroFlatLine.route) {
                        DrawingTheTableOfZeroFlatLineScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.DrawingTheTableOfZeroQuestion.route, false)) {
                                    navController.navigate(Screen.DrawingTheTableOfZeroQuestion.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.DrawingTheTableOfZeroConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.DrawingTheTableOfZeroConclusion.route) {
                        DrawingTheTableOfZeroConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.DrawingTheTableOfZeroFlatLine.route, false)) {
                                    navController.navigate(Screen.DrawingTheTableOfZeroFlatLine.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToRunningAndGrowing = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.DrawingTheTableOfOneIntro.route) {
                        DrawingTheTableOfOneIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.DrawingTheTableOfOneRule.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.DrawingTheTableOfOneRule.route) {
                        DrawingTheTableOfOneRuleScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.DrawingTheTableOfOneIntro.route, false)) {
                                    navController.navigate(Screen.DrawingTheTableOfOneIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.DrawingTheTableOfOneDrawing.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.DrawingTheTableOfOneDrawing.route) {
                        DrawingTheTableOfOneDrawingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.DrawingTheTableOfOneRule.route, false)) {
                                    navController.navigate(Screen.DrawingTheTableOfOneRule.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.DrawingTheTableOfOneQuestion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.DrawingTheTableOfOneQuestion.route) {
                        DrawingTheTableOfOneQuestionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.DrawingTheTableOfOneDrawing.route, false)) {
                                    navController.navigate(Screen.DrawingTheTableOfOneDrawing.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.DrawingTheTableOfOneBoxes.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.DrawingTheTableOfOneBoxes.route) {
                        DrawingTheTableOfOneBoxesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.DrawingTheTableOfOneQuestion.route, false)) {
                                    navController.navigate(Screen.DrawingTheTableOfOneQuestion.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.DrawingTheTableOfOneConnect.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.DrawingTheTableOfOneConnect.route) {
                        DrawingTheTableOfOneConnectScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.DrawingTheTableOfOneBoxes.route, false)) {
                                    navController.navigate(Screen.DrawingTheTableOfOneBoxes.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.DrawingTheTableOfOneConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.DrawingTheTableOfOneConclusion.route) {
                        DrawingTheTableOfOneConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.DrawingTheTableOfOneConnect.route, false)) {
                                    navController.navigate(Screen.DrawingTheTableOfOneConnect.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToRunningAndGrowing = {
                                if (!navController.popBackStack(Screen.RunningAndGrowing.route, false)) {
                                    navController.navigate(Screen.RunningAndGrowing.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.OrderOfAdditionIntro.route) {
                        OrderOfAdditionIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.OrderOfAdditionWhere.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.OrderOfAdditionWhere.route) {
                        OrderOfAdditionWhereScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.OrderOfAdditionIntro.route, false)) {
                                    navController.navigate(Screen.OrderOfAdditionIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.OrderOfAdditionCommutative.route, false)) {
                                    navController.navigate(Screen.OrderOfAdditionCommutative.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.OrderOfAdditionCommutative.route) {
                        OrderOfAdditionCommutativeScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.OrderOfAdditionWhere.route, false)) {
                                    navController.navigate(Screen.OrderOfAdditionWhere.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.OrderOfAdditionQuestion.route, false)) {
                                    navController.navigate(Screen.OrderOfAdditionQuestion.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.OrderOfAdditionQuestion.route) {
                        OrderOfAdditionQuestionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.OrderOfAdditionCommutative.route, false)) {
                                    navController.navigate(Screen.OrderOfAdditionCommutative.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.OrderOfAdditionConclusion.route, false)) {
                                    navController.navigate(Screen.OrderOfAdditionConclusion.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.OrderOfAdditionConclusion.route) {
                        OrderOfAdditionConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.OrderOfAdditionQuestion.route, false)) {
                                    navController.navigate(Screen.OrderOfAdditionQuestion.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToRoadToSomewhere = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.PlayingWithAxiomsGame.route) {
                        PlayingWithAxiomsGameScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToRoadToSomewhere = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.RunningAmongNumbersIntro.route) {
                        RunningAmongNumbersIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.RunningAmongNumbersTemple.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.RunningAmongNumbersTemple.route) {
                        RunningAmongNumbersTempleScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.RunningAmongNumbersIntro.route, false)) {
                                    navController.navigate(Screen.RunningAmongNumbersIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.RunningAmongNumbersReconstruction.route, false)) {
                                    navController.navigate(Screen.RunningAmongNumbersReconstruction.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.RunningAmongNumbersReconstruction.route) {
                        RunningAmongNumbersReconstructionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.RunningAmongNumbersTemple.route, false)) {
                                    navController.navigate(Screen.RunningAmongNumbersTemple.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.RunningAmongNumbersAdding.route, false)) {
                                    navController.navigate(Screen.RunningAmongNumbersAdding.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.RunningAmongNumbersAdding.route) {
                        RunningAmongNumbersAddingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.RunningAmongNumbersReconstruction.route, false)) {
                                    navController.navigate(Screen.RunningAmongNumbersReconstruction.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.RunningAmongNumbersQuestion.route, false)) {
                                    navController.navigate(Screen.RunningAmongNumbersQuestion.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.RunningAmongNumbersQuestion.route) {
                        RunningAmongNumbersQuestionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.RunningAmongNumbersAdding.route, false)) {
                                    navController.navigate(Screen.RunningAmongNumbersAdding.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.RunningAmongNumbersConclusion.route, false)) {
                                    navController.navigate(Screen.RunningAmongNumbersConclusion.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.RunningAmongNumbersConclusion.route) {
                        RunningAmongNumbersConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.RunningAmongNumbersQuestion.route, false)) {
                                    navController.navigate(Screen.RunningAmongNumbersQuestion.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToRoadToSomewhere = {
                                if (!navController.popBackStack(Screen.RoadToSomewhere.route, false)) {
                                    navController.navigate(Screen.RoadToSomewhere.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.IAmNotLikeYou.route) {
                        IAmNotLikeYouScreen(
                            scrollState = hubScrollStates.getValue(HubScroll.I_AM_NOT_LIKE_YOU),
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Index.route, false)) {
                                    navController.navigate(Screen.Index.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToEquality = { navController.navigate(Screen.EqualityIntro.route) { launchSingleTop = true } },
                            onNavigateToTotallyEqual = { navController.navigate(Screen.TotallyEqualIntro.route) { launchSingleTop = true } },
                            onNavigateToHistoricalEquality = { navController.navigate(Screen.HistoricalEqualityIntro.route) { launchSingleTop = true } },
                            onNavigateToHistoricalEqualityPyramids = { navController.navigate(Screen.HistoricalEqualityPyramidsIntro.route) { launchSingleTop = true } },
                            onNavigateToEqualSameGroupDifferent = { navController.navigate(Screen.EqualSameGroupDifferentIntro.route) { launchSingleTop = true } },
                            onNavigateToCongratulation = { navController.navigate(Screen.Congratulation.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.EqualSameGroupDifferentIntro.route) {
                        EqualSameGroupDifferentIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.EqualSameGroupDifferent.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.EqualSameGroupDifferent.route) {
                        EqualSameGroupDifferentScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.IAmNotLikeYou.route,
                                    fallback = Screen.IAmNotLikeYou.route
                                )
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateToIAmNotLikeYou = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.EqualityIntro.route) {
                        EqualityIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.EqualityQuestion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.EqualityQuestion.route) {
                        EqualityQuestionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.EqualityIntro.route, false)) {
                                    navController.navigate(Screen.EqualityIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.EqualityEqual.route, false)) {
                                    navController.navigate(Screen.EqualityEqual.route) { launchSingleTop = true }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.EqualityEqual.route) {
                        EqualityEqualScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.EqualityQuestion.route, false)) {
                                    navController.navigate(Screen.EqualityQuestion.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.EqualityExpanding.route, false)) {
                                    navController.navigate(Screen.EqualityExpanding.route) { launchSingleTop = true }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.EqualityExpanding.route) {
                        EqualityExpandingScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.EqualityEqual.route, false)) {
                                    navController.navigate(Screen.EqualityEqual.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.EqualityInGeneral.route, false)) {
                                    navController.navigate(Screen.EqualityInGeneral.route) { launchSingleTop = true }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.EqualityInGeneral.route) {
                        EqualityInGeneralScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.EqualityExpanding.route, false)) {
                                    navController.navigate(Screen.EqualityExpanding.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.EqualityConclusion.route, false)) {
                                    navController.navigate(Screen.EqualityConclusion.route) { launchSingleTop = true }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.EqualityConclusion.route) {
                        EqualityConclusionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.EqualityInGeneral.route, false)) {
                                    navController.navigate(Screen.EqualityInGeneral.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToIAmNotLikeYou = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TotallyEqualIntro.route) {
                        TotallyEqualIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.TotallyEqualQuestion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TotallyEqualQuestion.route) {
                        TotallyEqualQuestionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.TotallyEqualIntro.route, false)) {
                                    navController.navigate(Screen.TotallyEqualIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.TotallyEqualSign.route, false)) {
                                    navController.navigate(Screen.TotallyEqualSign.route) { launchSingleTop = true }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TotallyEqualSign.route) {
                        TotallyEqualSignScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.TotallyEqualQuestion.route, false)) {
                                    navController.navigate(Screen.TotallyEqualQuestion.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.TotallyEqualExercise.route, false)) {
                                    navController.navigate(Screen.TotallyEqualExercise.route) { launchSingleTop = true }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TotallyEqualExercise.route) {
                        TotallyEqualExerciseScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.TotallyEqualSign.route, false)) {
                                    navController.navigate(Screen.TotallyEqualSign.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.TotallyEqualConclusion.route, false)) {
                                    navController.navigate(Screen.TotallyEqualConclusion.route) { launchSingleTop = true }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TotallyEqualConclusion.route) {
                        TotallyEqualConclusionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.TotallyEqualExercise.route, false)) {
                                    navController.navigate(Screen.TotallyEqualExercise.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToIAmNotLikeYou = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.HistoricalEqualityIntro.route) {
                        HistoricalEqualityIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.HistoricalEqualityMapping.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.HistoricalEqualityMapping.route) {
                        HistoricalEqualityMappingScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HistoricalEqualityIntro.route, false)) {
                                    navController.navigate(Screen.HistoricalEqualityIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.HistoricalEqualityObjects.route, false)) {
                                    navController.navigate(Screen.HistoricalEqualityObjects.route) { launchSingleTop = true }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.HistoricalEqualityObjects.route) {
                        HistoricalEqualityObjectsScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HistoricalEqualityMapping.route, false)) {
                                    navController.navigate(Screen.HistoricalEqualityMapping.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.HistoricalEqualityQuestion.route, false)) {
                                    navController.navigate(Screen.HistoricalEqualityQuestion.route) { launchSingleTop = true }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.HistoricalEqualityQuestion.route) {
                        HistoricalEqualityQuestionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HistoricalEqualityObjects.route, false)) {
                                    navController.navigate(Screen.HistoricalEqualityObjects.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.HistoricalEqualityEvidence.route, false)) {
                                    navController.navigate(Screen.HistoricalEqualityEvidence.route) { launchSingleTop = true }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.HistoricalEqualityEvidence.route) {
                        HistoricalEqualityEvidenceScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HistoricalEqualityQuestion.route, false)) {
                                    navController.navigate(Screen.HistoricalEqualityQuestion.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.HistoricalEqualityConclusion.route, false)) {
                                    navController.navigate(Screen.HistoricalEqualityConclusion.route) { launchSingleTop = true }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.HistoricalEqualityConclusion.route) {
                        HistoricalEqualityConclusionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HistoricalEqualityEvidence.route, false)) {
                                    navController.navigate(Screen.HistoricalEqualityEvidence.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToIAmNotLikeYou = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.HistoricalEqualityPyramidsIntro.route) {
                        HistoricalEqualityPyramidsIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.HistoricalEqualityPyramidsDefinition.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.HistoricalEqualityPyramidsDefinition.route) {
                        HistoricalEqualityPyramidsDefinitionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HistoricalEqualityPyramidsIntro.route, false)) {
                                    navController.navigate(Screen.HistoricalEqualityPyramidsIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.HistoricalEqualityPyramidsMesoamerica.route, false)) {
                                    navController.navigate(Screen.HistoricalEqualityPyramidsMesoamerica.route) { launchSingleTop = true }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.HistoricalEqualityPyramidsMesoamerica.route) {
                        HistoricalEqualityPyramidsMesoamericaScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HistoricalEqualityPyramidsDefinition.route, false)) {
                                    navController.navigate(Screen.HistoricalEqualityPyramidsDefinition.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.HistoricalEqualityPyramidsQuestion.route, false)) {
                                    navController.navigate(Screen.HistoricalEqualityPyramidsQuestion.route) { launchSingleTop = true }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.HistoricalEqualityPyramidsQuestion.route) {
                        HistoricalEqualityPyramidsQuestionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HistoricalEqualityPyramidsMesoamerica.route, false)) {
                                    navController.navigate(Screen.HistoricalEqualityPyramidsMesoamerica.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.HistoricalEqualityPyramidsLookAlike.route, false)) {
                                    navController.navigate(Screen.HistoricalEqualityPyramidsLookAlike.route) { launchSingleTop = true }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.HistoricalEqualityPyramidsLookAlike.route) {
                        HistoricalEqualityPyramidsLookAlikeScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HistoricalEqualityPyramidsQuestion.route, false)) {
                                    navController.navigate(Screen.HistoricalEqualityPyramidsQuestion.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.HistoricalEqualityPyramidsPrecision.route, false)) {
                                    navController.navigate(Screen.HistoricalEqualityPyramidsPrecision.route) { launchSingleTop = true }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.HistoricalEqualityPyramidsPrecision.route) {
                        HistoricalEqualityPyramidsPrecisionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HistoricalEqualityPyramidsLookAlike.route, false)) {
                                    navController.navigate(Screen.HistoricalEqualityPyramidsLookAlike.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = {
                                if (!navController.popBackStack(Screen.HistoricalEqualityPyramidsConclusion.route, false)) {
                                    navController.navigate(Screen.HistoricalEqualityPyramidsConclusion.route) { launchSingleTop = true }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.HistoricalEqualityPyramidsConclusion.route) {
                        HistoricalEqualityPyramidsConclusionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.HistoricalEqualityPyramidsPrecision.route, false)) {
                                    navController.navigate(Screen.HistoricalEqualityPyramidsPrecision.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToIAmNotLikeYou = {
                                if (!navController.popBackStack(Screen.IAmNotLikeYou.route, false)) {
                                    navController.navigate(Screen.IAmNotLikeYou.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.FirstSteps.route) {
                        FirstStepsScreen(
                            scrollState = firstStepsScrollState,
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Index.route, false)) {
                                    navController.navigate(Screen.Index.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToCongratulation = { navController.navigate(Screen.Congratulation.route) },
                            onNavigateToMyHands = { navController.navigate(Screen.MyHands.route) { launchSingleTop = true } },
                            onNavigateToMyBody = { navController.navigate(Screen.MyBody.route) { launchSingleTop = true } },
                            onNavigateToFirstHands = { navController.navigate(Screen.FirstHands.route) { launchSingleTop = true } },
                            onNavigateToCountingWithBones = { navController.navigate(Screen.CountingWithBonesIntro.route) { launchSingleTop = true } },
                            onNavigateToFirstVoice = { navController.navigate(Screen.FirstVoice.route) { launchSingleTop = true } },
                            onNavigateToDrawingAndCouting = { navController.navigate(Screen.DrawingAndCoutingIntro.route) { launchSingleTop = true } },
                            onNavigateToNumbers = { navController.navigate(Screen.NumbersIntro.route) { launchSingleTop = true } },
                            onNavigateToFamilyPart1 = { navController.navigate(Screen.FamilyPart1Intro.route) { launchSingleTop = true } },
                            onNavigateToTheZero = { navController.navigate(Screen.TheZeroIntro.route) { launchSingleTop = true } },
                            onNavigateToSequenceGame = { navController.navigate(Screen.SequenceGame.route) { launchSingleTop = true } },
                            onNavigateToSequenceGameOrders = { navController.navigate(Screen.SequenceGameOrders.route) { launchSingleTop = true } },
                            onNavigateToSequenceGameFamilies = { navController.navigate(Screen.SequenceGameFamilies.route) { launchSingleTop = true } },
                            onNavigateToBuildingGame = { navController.navigate(Screen.BuildingGame.route) { launchSingleTop = true } },
                            onNavigateToNaturalFamiliesPart2 = { navController.navigate(Screen.NaturalFamiliesPart2Intro.route) { launchSingleTop = true } },
                            onNavigateToTowardInfinity = { navController.navigate(Screen.TowardInfinityMaximum.route) { launchSingleTop = true } },
                            onNavigateToLimitsMinMax = { navController.navigate(Screen.LimitsMinMaxBetweenBoth.route) { launchSingleTop = true } },
                            onNavigateToWhereAreThey = { navController.navigate(Screen.WhereAreTheyIntro.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SequenceGameOrders.route) {
                        GameReturn(navController, ReturnHub.FirstSteps, Screen.FirstSteps.route) {
                            SequenceGameOrdersScreen(
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                        navController.navigate(Screen.FirstSteps.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.SequenceGame.route) {
                        GameReturn(navController, ReturnHub.FirstSteps, Screen.FirstSteps.route) {
                            SequenceGameScreen(
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                        navController.navigate(Screen.FirstSteps.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.SequenceGameFamilies.route) {
                        GameReturn(navController, ReturnHub.FirstSteps, Screen.FirstSteps.route) {
                            SequenceGameFamiliesScreen(
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                        navController.navigate(Screen.FirstSteps.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.BuildingGame.route) {
                        GameReturn(navController, ReturnHub.FirstSteps, Screen.FirstSteps.route) {
                            BuildingGameScreen(
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                        navController.navigate(Screen.FirstSteps.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.Socrates.route) {
                        SocratesPhilosophyScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhoAmI.route, false)) {
                                    navController.navigate(Screen.WhoAmI.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SocratesQuestion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.SocratesQuestion.route) {
                        SocratesQuestionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhoAmI.route, false)) {
                                    navController.navigate(Screen.WhoAmI.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.Socrates.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.SocratesMotivation.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.SocratesMotivation.route) {
                        SocratesMotivationScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhoAmI.route, false)) {
                                    navController.navigate(Screen.WhoAmI.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.SocratesQuestion.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.SocratesConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.SocratesConclusion.route) {
                        SocratesConclusionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhoAmI.route, false)) {
                                    navController.navigate(Screen.WhoAmI.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.SocratesMotivation.route) { launchSingleTop = true } },
                            onNavigateToWhoAmI = {
                                if (!navController.popBackStack(Screen.WhoAmI.route, false)) {
                                    navController.navigate(Screen.WhoAmI.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.SunTzuLearningIntro.route) {
                        SunTzuLearningIntroScreen(
                            onNavigateBack = { navController.popBackToOrigin(Screen.WhoAmI.route, fallback = Screen.WhoAmI.route) },
                            onNavigateNext = { navController.navigate(Screen.SunTzuLearningWhoWas.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.SunTzuLearningWhoWas.route) {
                        SunTzuLearningWhoWasScreen(
                            onNavigateBack = { navController.popBackToOrigin(Screen.WhoAmI.route, fallback = Screen.WhoAmI.route) },
                            onNavigatePrev = { navController.navigate(Screen.SunTzuLearningIntro.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.SunTzuLearningMorale.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.SunTzuLearningMorale.route) {
                        SunTzuLearningMoraleScreen(
                            onNavigateBack = { navController.popBackToOrigin(Screen.WhoAmI.route, fallback = Screen.WhoAmI.route) },
                            onNavigatePrev = { navController.navigate(Screen.SunTzuLearningWhoWas.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.SunTzuLearningHeaven.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.SunTzuLearningHeaven.route) {
                        SunTzuLearningHeavenScreen(
                            onNavigateBack = { navController.popBackToOrigin(Screen.WhoAmI.route, fallback = Screen.WhoAmI.route) },
                            onNavigatePrev = { navController.navigate(Screen.SunTzuLearningMorale.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.SunTzuLearningTerrain.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.SunTzuLearningTerrain.route) {
                        SunTzuLearningTerrainScreen(
                            onNavigateBack = { navController.popBackToOrigin(Screen.WhoAmI.route, fallback = Screen.WhoAmI.route) },
                            onNavigatePrev = { navController.navigate(Screen.SunTzuLearningHeaven.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.SunTzuLearningCommander.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.SunTzuLearningCommander.route) {
                        SunTzuLearningCommanderScreen(
                            onNavigateBack = { navController.popBackToOrigin(Screen.WhoAmI.route, fallback = Screen.WhoAmI.route) },
                            onNavigatePrev = { navController.navigate(Screen.SunTzuLearningTerrain.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.SunTzuLearningMethod.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.SunTzuLearningMethod.route) {
                        SunTzuLearningMethodScreen(
                            onNavigateBack = { navController.popBackToOrigin(Screen.WhoAmI.route, fallback = Screen.WhoAmI.route) },
                            onNavigatePrev = { navController.navigate(Screen.SunTzuLearningCommander.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.SunTzuLearningThinking.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.SunTzuLearningThinking.route) {
                        SunTzuLearningThinkingScreen(
                            onNavigateBack = { navController.popBackToOrigin(Screen.WhoAmI.route, fallback = Screen.WhoAmI.route) },
                            onNavigatePrev = { navController.navigate(Screen.SunTzuLearningMethod.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.SunTzuLearningConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.SunTzuLearningConclusion.route) {
                        SunTzuLearningConclusionScreen(
                            onNavigateBack = { navController.popBackToOrigin(Screen.WhoAmI.route, fallback = Screen.WhoAmI.route) },
                            onNavigatePrev = { navController.navigate(Screen.SunTzuLearningThinking.route) { launchSingleTop = true } },
                            onNavigateToWhoAmI = {
                                if (!navController.popBackStack(Screen.WhoAmI.route, false)) {
                                    navController.navigate(Screen.WhoAmI.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.LearningInLayersIntro.route) {
                        LearningInLayersIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhoAmI.route, false)) {
                                    navController.navigate(Screen.WhoAmI.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.LearningInLayersToy.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.LearningInLayersToy.route) {
                        LearningInLayersToyScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhoAmI.route, false)) {
                                    navController.navigate(Screen.WhoAmI.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.LearningInLayersIntro.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.LearningInLayersStages.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.LearningInLayersStages.route) {
                        LearningInLayersStagesScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhoAmI.route, false)) {
                                    navController.navigate(Screen.WhoAmI.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.LearningInLayersToy.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.LearningInLayersQuestion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.LearningInLayersQuestion.route) {
                        LearningInLayersQuestionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhoAmI.route, false)) {
                                    navController.navigate(Screen.WhoAmI.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.LearningInLayersStages.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.LearningInLayersPlaying.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.LearningInLayersPlaying.route) {
                        LearningInLayersPlayingScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhoAmI.route, false)) {
                                    navController.navigate(Screen.WhoAmI.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.LearningInLayersQuestion.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.LearningInLayersConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.LearningInLayersConclusion.route) {
                        LearningInLayersConclusionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhoAmI.route, false)) {
                                    navController.navigate(Screen.WhoAmI.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.LearningInLayersPlaying.route) { launchSingleTop = true } },
                            onNavigateToWhoAmI = {
                                if (!navController.popBackStack(Screen.WhoAmI.route, false)) {
                                    navController.navigate(Screen.WhoAmI.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.HowDoILearnIntro.route) {
                        HowDoILearnIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhoAmI.route, false)) {
                                    navController.navigate(Screen.WhoAmI.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.HowDoILearnComparisons.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.HowDoILearnComparisons.route) {
                        HowDoILearnComparisonsScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhoAmI.route, false)) {
                                    navController.navigate(Screen.WhoAmI.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.HowDoILearnIntro.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.HowDoILearnQuestion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.HowDoILearnQuestion.route) {
                        HowDoILearnQuestionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhoAmI.route, false)) {
                                    navController.navigate(Screen.WhoAmI.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.HowDoILearnComparisons.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.HowDoILearnHorizon.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.HowDoILearnHorizon.route) {
                        HowDoILearnHorizonScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhoAmI.route, false)) {
                                    navController.navigate(Screen.WhoAmI.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.HowDoILearnQuestion.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.HowDoILearnChart.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.HowDoILearnChart.route) {
                        HowDoILearnChartScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhoAmI.route, false)) {
                                    navController.navigate(Screen.WhoAmI.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.HowDoILearnHorizon.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.HowDoILearnChartUnderstanding.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.HowDoILearnChartUnderstanding.route) {
                        HowDoILearnChartUnderstandingScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhoAmI.route, false)) {
                                    navController.navigate(Screen.WhoAmI.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.HowDoILearnChart.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.HowDoILearnDecision.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.HowDoILearnDecision.route) {
                        HowDoILearnDecisionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.WhoAmI.route, false)) {
                                    navController.navigate(Screen.WhoAmI.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.HowDoILearnChartUnderstanding.route) { launchSingleTop = true } },
                            onNavigateToWhoAmI = {
                                if (!navController.popBackStack(Screen.WhoAmI.route, false)) {
                                    navController.navigate(Screen.WhoAmI.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MyHands.route) {
                        MyHandsIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MyHandsQuestion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MyHandsQuestion.route) {
                        MyHandsQuestionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.MyHands.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.MyHandsCounting.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MyHandsCounting.route) {
                        MyHandsCountingScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.MyHandsQuestion.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.MyHandsFingers.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MyHandsFingers.route) {
                        MyHandsFingersScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.MyHandsCounting.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.MyHandsConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MyHandsConclusion.route) {
                        MyHandsConclusionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.MyHandsFingers.route) { launchSingleTop = true } },
                            onNavigateToFirstSteps = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MyBody.route) {
                        MyBodyIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MyBodyFeetQuestion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MyBodyFeetQuestion.route) {
                        MyBodyFeetQuestionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.MyBody.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.MyBodyFeet.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MyBodyFeet.route) {
                        MyBodyFeetScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.MyBodyFeetQuestion.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.MyBodyEverythingQuestion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MyBodyEverythingQuestion.route) {
                        MyBodyEverythingQuestionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.MyBodyFeet.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.MyBodyImprovement.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MyBodyImprovement.route) {
                        MyBodyImprovementScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.MyBodyEverythingQuestion.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.MyBodyConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MyBodyConclusion.route) {
                        MyBodyConclusionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.MyBodyImprovement.route) { launchSingleTop = true } },
                            onNavigateToFirstSteps = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.FirstHands.route) {
                        FirstHandsIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.FirstHandsQuestion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.FirstHandsQuestion.route) {
                        FirstHandsQuestionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.FirstHands.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.FirstHandsKnowledge.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.FirstHandsKnowledge.route) {
                        FirstHandsKnowledgeScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.FirstHandsQuestion.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.FirstHandsHabilis.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.FirstHandsHabilis.route) {
                        FirstHandsHabilisScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.FirstHandsKnowledge.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.FirstHandsReflection.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.FirstHandsReflection.route) {
                        FirstHandsReflectionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.FirstHandsHabilis.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.FirstHandsCounting.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.FirstHandsCounting.route) {
                        FirstHandsCountingScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.FirstHandsReflection.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.FirstHandsConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.FirstHandsConclusion.route) {
                        FirstHandsConclusionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.FirstHandsCounting.route) { launchSingleTop = true } },
                            onNavigateToFirstSteps = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.FirstVoice.route) {
                        FirstVoiceIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.FirstVoiceVoice.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.FirstVoiceVoice.route) {
                        FirstVoiceVoiceScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.FirstVoice.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.FirstVoiceReflection.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.FirstVoiceReflection.route) {
                        FirstVoiceReflectionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.FirstVoiceVoice.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.FirstVoiceDifference.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.FirstVoiceDifference.route) {
                        FirstVoiceDifferenceScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.FirstVoiceReflection.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.FirstVoiceConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.FirstVoiceConclusion.route) {
                        FirstVoiceConclusionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.FirstVoiceDifference.route) { launchSingleTop = true } },
                            onNavigateToFirstSteps = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.DrawingAndCoutingIntro.route) {
                        DrawingAndCoutingIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.DrawingAndCoutingCircles.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.DrawingAndCoutingCircles.route) {
                        DrawingAndCoutingCirclesScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.DrawingAndCoutingIntro.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.DrawingAndCoutingRectangles.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.DrawingAndCoutingRectangles.route) {
                        DrawingAndCoutingRectanglesScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.DrawingAndCoutingCircles.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.DrawingAndCoutingMesoamericans.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.DrawingAndCoutingMesoamericans.route) {
                        DrawingAndCoutingMesoamericansScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.DrawingAndCoutingRectangles.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.DrawingAndCoutingQuestion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.DrawingAndCoutingQuestion.route) {
                        DrawingAndCoutingQuestionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.DrawingAndCoutingMesoamericans.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.DrawingAndCoutingExamples.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.DrawingAndCoutingExamples.route) {
                        DrawingAndCoutingExamplesScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.DrawingAndCoutingQuestion.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.DrawingAndCoutingConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.DrawingAndCoutingConclusion.route) {
                        DrawingAndCoutingConclusionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.DrawingAndCoutingExamples.route) { launchSingleTop = true } },
                            onNavigateToFirstSteps = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.NumbersIntro.route) {
                        NumbersIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.NumbersOrigin.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.NumbersOrigin.route) {
                        NumbersOriginScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.NumbersIntro.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.NumbersEqual.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.NumbersQuestion.route) {
                        NumbersQuestionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.NumbersEqual.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.NumbersVisualizing.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.NumbersEqual.route) {
                        NumbersEqualScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.NumbersOrigin.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.NumbersQuestion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.NumbersVisualizing.route) {
                        NumbersVisualizingScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.NumbersQuestion.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.NumbersConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.NumbersConclusion.route) {
                        NumbersConclusionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.NumbersVisualizing.route) { launchSingleTop = true } },
                            onNavigateToFirstSteps = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.FamilyPart1Intro.route) {
                        FamilyPart1IntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.FamilyPart1Orders.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.FamilyPart1Orders.route) {
                        FamilyPart1OrdersScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.FamilyPart1Intro.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.FamilyPart1Order.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.FamilyPart1Order.route) {
                        FamilyPart1OrderScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.FamilyPart1Orders.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.FamilyPart1Altar.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.FamilyPart1Altar.route) {
                        FamilyPart1AltarScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.FamilyPart1Order.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.FamilyPart1Continuity.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.FamilyPart1Continuity.route) {
                        FamilyPart1ContinuityScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.FamilyPart1Altar.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.FamilyPart1Stages.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.FamilyPart1Stages.route) {
                        FamilyPart1StagesScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.FamilyPart1Continuity.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.FamilyPart1Rule.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.FamilyPart1Rule.route) {
                        FamilyPart1RuleScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.FamilyPart1Stages.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.FamilyPart1Conclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.FamilyPart1Conclusion.route) {
                        FamilyPart1ConclusionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.FamilyPart1Rule.route) { launchSingleTop = true } },
                            onNavigateToFirstSteps = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.NaturalFamiliesPart2Intro.route) {
                        NaturalFamiliesPart2IntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.NaturalFamiliesPart2Question.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.NaturalFamiliesPart2Question.route) {
                        NaturalFamiliesPart2QuestionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.NaturalFamiliesPart2Intro.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.NaturalFamiliesPart2Logic.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.NaturalFamiliesPart2Logic.route) {
                        NaturalFamiliesPart2LogicScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.NaturalFamiliesPart2Question.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.NaturalFamiliesPart2OrdersQuestion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.NaturalFamiliesPart2OrdersQuestion.route) {
                        NaturalFamiliesPart2OrdersQuestionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.NaturalFamiliesPart2Logic.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.NaturalFamiliesPart2Copan.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.NaturalFamiliesPart2Copan.route) {
                        NaturalFamiliesPart2CopanScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.NaturalFamiliesPart2OrdersQuestion.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.NaturalFamiliesPart2Naming.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.NaturalFamiliesPart2Naming.route) {
                        NaturalFamiliesPart2NamingScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.NaturalFamiliesPart2Copan.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.NaturalFamiliesPart2BillionQuestion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.NaturalFamiliesPart2BillionQuestion.route) {
                        NaturalFamiliesPart2BillionQuestionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.NaturalFamiliesPart2Naming.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.NaturalFamiliesPart2Conclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.NaturalFamiliesPart2Conclusion.route) {
                        NaturalFamiliesPart2ConclusionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.NaturalFamiliesPart2BillionQuestion.route) { launchSingleTop = true } },
                            onNavigateToFirstSteps = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TheZeroIntro.route) {
                        TheZeroIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.TheZeroWhatIs.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TheZeroWhatIs.route) {
                        TheZeroWhatIsScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.TheZeroIntro.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.TheZeroIntuitive.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TheZeroIntuitive.route) {
                        TheZeroIntuitiveScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.TheZeroWhatIs.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.TheZeroNumber.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TheZeroNumber.route) {
                        TheZeroNumberScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.TheZeroIntuitive.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.TheZeroQuestion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TheZeroQuestion.route) {
                        TheZeroQuestionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.TheZeroNumber.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.TheZeroConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TheZeroConclusion.route) {
                        TheZeroConclusionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.TheZeroQuestion.route) { launchSingleTop = true } },
                            onNavigateToFirstSteps = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TowardInfinityMaximum.route) {
                        TowardInfinityMaximumScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.TowardInfinityLaw.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TowardInfinityLaw.route) {
                        TowardInfinityLawScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.TowardInfinityMaximum.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.TowardInfinityWithoutLimits.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TowardInfinityWithoutLimits.route) {
                        TowardInfinityWithoutLimitsScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.TowardInfinityLaw.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.TowardInfinitySymbol.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TowardInfinitySymbol.route) {
                        TowardInfinitySymbolScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.TowardInfinityWithoutLimits.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.TowardInfinityDirection.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TowardInfinityDirection.route) {
                        TowardInfinityDirectionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.TowardInfinitySymbol.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.TowardInfinityConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TowardInfinityConclusion.route) {
                        TowardInfinityConclusionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.TowardInfinityDirection.route) { launchSingleTop = true } },
                            onNavigateToFirstSteps = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.LimitsMinMaxBetweenBoth.route) {
                        LimitsMinMaxBetweenBothScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.LimitsMinMaxQuestion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.LimitsMinMaxQuestion.route) {
                        LimitsMinMaxQuestionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.LimitsMinMaxBetweenBoth.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.LimitsMinMaxTending.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.LimitsMinMaxTending.route) {
                        LimitsMinMaxTendingScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.LimitsMinMaxQuestion.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.LimitsMinMaxHands.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.LimitsMinMaxHands.route) {
                        LimitsMinMaxHandsScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.LimitsMinMaxTending.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.LimitsMinMaxConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.LimitsMinMaxConclusion.route) {
                        LimitsMinMaxConclusionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.LimitsMinMaxHands.route) { launchSingleTop = true } },
                            onNavigateToFirstSteps = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.WhereAreTheyIntro.route) {
                        WhereAreTheyIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.WhereAreTheyInUs.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.WhereAreTheyInUs.route) {
                        WhereAreTheyInUsScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.WhereAreTheyIntro.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.WhereAreTheyInTexts.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.WhereAreTheyInTexts.route) {
                        WhereAreTheyInTextsScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.WhereAreTheyInUs.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.WhereAreTheyAges.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.WhereAreTheyAges.route) {
                        WhereAreTheyAgesScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.WhereAreTheyInTexts.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.WhereAreTheyQuestion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.WhereAreTheyQuestion.route) {
                        WhereAreTheyQuestionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.WhereAreTheyAges.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.WhereAreTheyWrongButRight.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.WhereAreTheyWrongButRight.route) {
                        WhereAreTheyWrongButRightScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.WhereAreTheyQuestion.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.WhereAreTheySpecies.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.WhereAreTheySpecies.route) {
                        WhereAreTheySpeciesScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.WhereAreTheyWrongButRight.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.WhereAreTheyUniverse.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.WhereAreTheyUniverse.route) {
                        WhereAreTheyUniverseScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.WhereAreTheySpecies.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.WhereAreTheyConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.WhereAreTheyConclusion.route) {
                        WhereAreTheyConclusionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = { navController.navigate(Screen.WhereAreTheyUniverse.route) { launchSingleTop = true } },
                            onNavigateToFirstSteps = {
                                if (!navController.popBackStack(Screen.FirstSteps.route, false)) {
                                    navController.navigate(Screen.FirstSteps.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.Workout.route) {
                        WorkoutScreen(
                            scrollState = workoutScrollState,
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Index.route, false)) {
                                    navController.navigate(Screen.Index.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToClap = { navController.navigate(Screen.Clap.route) },
                            onNavigateToFeetAndHands = { navController.navigate(Screen.FeetAndHands.route) },
                            onNavigateToCongratulation = { navController.navigate(Screen.Congratulation.route) },
                            onNavigateToExercisingAddition = { navController.navigate(Screen.ExercisingAddition.route) },
                            onNavigateToRelationship = { navController.navigate(Screen.Relationship.route) },
                            onNavigateToExercisingMultiplicationL2 = { navController.navigate(Screen.ExercisingMultiplicationL2.route) }
                        )
                    }
                    composable(Screen.Abacus.route) {
                        AbacusScreen(
                            scrollState = abacusScrollState,
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Index.route, false)) {
                                    navController.navigate(Screen.Index.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToCongratulation = { navController.navigate(Screen.Congratulation.route) },
                            onNavigateToSorobanWriting = { navController.navigate(Screen.SorobanWriting.route) },
                            onNavigateToSuanpanWriting = { navController.navigate(Screen.SuanpanWriting.route) },
                            onNavigateToSchyotyWriting = { navController.navigate(Screen.SchyotyWriting.route) },
                            onNavigateToLargeNumbersWriting = { navController.navigate(Screen.LargeNumbersWritingIntro.route) },
                            onNavigateToPracticingAddition = { navController.navigate(Screen.PracticingAdditionIntro.route) { launchSingleTop = true } },
                            onNavigateToMultiplicationTable = { navController.navigate(Screen.MultiplicationTableWithAbacusIntro.route) { launchSingleTop = true } },
                            onNavigateToMultiplyingWithAbacus = { navController.navigate(Screen.MultiplyingWithAbacusIntro.route) { launchSingleTop = true } },
                            onNavigateToMultiplyingWithAbacusLevel2 = { navController.navigate(Screen.MultiplyingWithAbacusLevel2Intro.route) { launchSingleTop = true } },
                            onNavigateToMultiplyingWithoutLimits = { navController.navigate(Screen.MultiplyingWithoutLimitsIntro.route) { launchSingleTop = true } },
                            onNavigateToCarrying = { navController.navigate(Screen.CarryingIntro.route) { launchSingleTop = true } },
                            onNavigateToSubtractingWithAbacus = { navController.navigate(Screen.SubtractingWithAbacusIntro.route) { launchSingleTop = true } },
                            onNavigateToReturningWithAbacus = { navController.navigate(Screen.ReturningWithAbacusIntro.route) { launchSingleTop = true } },
                            onNavigateToAddingWithAbacus = { navController.navigate(Screen.AddingWithAbacusIntro.route) { launchSingleTop = true } },
                            onNavigateToComplementToTen = { navController.navigate(Screen.ComplementToTenIntro.route) { launchSingleTop = true } },
                            onNavigateToAddingLargeNumbers = { navController.navigate(Screen.AddingLargeNumbersIntro.route) { launchSingleTop = true } },
                            onNavigateToHistory = { navController.navigate(Screen.AbacusHistoryIntro.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.Yupana.route) {
                        YupanaScreen(
                            scrollState = yupanaScrollState,
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Index.route, false)) {
                                    navController.navigate(Screen.Index.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToCongratulation = { navController.navigate(Screen.Congratulation.route) },
                            onNavigateToPracticingAdditionYupana = { navController.navigate(Screen.PracticingAdditionYupana.route) },
                            onNavigateToPracticingMultiplicationYupana = { navController.navigate(Screen.PracticingMultiplicationYupana.route) },
                            onNavigateToMovingInYupana = { navController.navigate(Screen.IskayMovement.route) { launchSingleTop = true } },
                            onNavigateToMultiplyingWithYupana = { navController.navigate(Screen.MultiplyingWithYupanaIntro.route) { launchSingleTop = true } },
                            onNavigateToReverseMovements = { navController.navigate(Screen.ReverseMovementIntro.route) { launchSingleTop = true } },
                            onNavigateToPracticingSubtractionYupana = { navController.navigate(Screen.PracticingSubtractionYupana.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.HandsOnYupana.route) {
                        HandsOnYupanaScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToDrawingToCount = { navController.navigate(Screen.DrawingToCount.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.DrawingToCount.route) {
                        DrawingToCountScreen(
                            skinColor = skinColor,
                            onNavigateToHandsOnYupana = { navController.navigate(Screen.HandsOnYupana.route) { launchSingleTop = true } },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToYupana = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.IskayMovement.route) {
                        IskayMovementScreen(
                            skinColor = skinColor,
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateToKimsa = { navController.navigate(Screen.KimsaMovement.route) { launchSingleTop = true } },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Yupana.route, false)) {
                                    navController.navigate(Screen.Yupana.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.KimsaMovement.route) {
                        KimsaMovementScreen(
                            skinColor = skinColor,
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateToIskay = { navController.navigate(Screen.IskayMovement.route) { launchSingleTop = true } },
                            onNavigateToPisqa = { navController.navigate(Screen.PisqaMovement.route) { launchSingleTop = true } },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Yupana.route, false)) {
                                    navController.navigate(Screen.Yupana.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.PisqaMovement.route) {
                        PisqaMovementScreen(
                            skinColor = skinColor,
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateToKimsa = { navController.navigate(Screen.KimsaMovement.route) { launchSingleTop = true } },
                            onNavigateToPichana = { navController.navigate(Screen.PichanaMovement.route) { launchSingleTop = true } },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Yupana.route, false)) {
                                    navController.navigate(Screen.Yupana.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.PichanaMovement.route) {
                        PichanaMovementScreen(
                            skinColor = skinColor,
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateToPisqa = { navController.navigate(Screen.PisqaMovement.route) { launchSingleTop = true } },
                            onNavigateToKinkin = { navController.navigate(Screen.KinkinMovement.route) { launchSingleTop = true } },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Yupana.route, false)) {
                                    navController.navigate(Screen.Yupana.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.KinkinMovement.route) {
                        KinkinMovementScreen(
                            skinColor = skinColor,
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateToPichana = { navController.navigate(Screen.PichanaMovement.route) { launchSingleTop = true } },
                            onNavigateToYupana = {
                                if (!navController.popBackStack(Screen.Yupana.route, false)) {
                                    navController.navigate(Screen.Yupana.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Yupana.route, false)) {
                                    navController.navigate(Screen.Yupana.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.PracticingAdditionYupana.route) {
                        GameReturn(navController, ReturnHub.Yupana, Screen.Yupana.route) {
                            PracticingAdditionYupanaScreen(
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.Yupana.route, false)) {
                                        navController.navigate(Screen.Yupana.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.QuipuOnTheYupanaIntro.route) {
                        QuipuOnTheYupanaIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(Screen.AnotherWayToCount.route, fallback = Screen.AnotherWayToCount.route)
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.QuipuOnTheYupana.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.QuipuOnTheYupana.route) {
                        QuipuOnTheYupanaScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigateToAnotherWayToCount = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.MesoamericanSymbolsIntro.route) {
                        MesoamericanSymbolsIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(Screen.AnotherWayToCount.route, fallback = Screen.AnotherWayToCount.route)
                            },
                            onNavigateNext = { navController.navigate(Screen.MesoamericanSymbolsSystem.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MesoamericanSymbolsSystem.route) {
                        MesoamericanSymbolsSystemScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MesoamericanSymbolsIntro.route, false)) {
                                    navController.navigate(Screen.MesoamericanSymbolsIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MesoamericanSymbolsThree.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MesoamericanSymbolsThree.route) {
                        MesoamericanSymbolsThreeScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MesoamericanSymbolsSystem.route, false)) {
                                    navController.navigate(Screen.MesoamericanSymbolsSystem.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MesoamericanSymbolsZero.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MesoamericanSymbolsZero.route) {
                        MesoamericanSymbolsZeroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MesoamericanSymbolsThree.route, false)) {
                                    navController.navigate(Screen.MesoamericanSymbolsThree.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MesoamericanSymbolsWrite.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MesoamericanSymbolsWrite.route) {
                        MesoamericanSymbolsWriteScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MesoamericanSymbolsZero.route, false)) {
                                    navController.navigate(Screen.MesoamericanSymbolsZero.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MesoamericanSymbolsVertical.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MesoamericanSymbolsThinking.route) {
                        MesoamericanSymbolsThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MesoamericanSymbolsVertical.route, false)) {
                                    navController.navigate(Screen.MesoamericanSymbolsVertical.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MesoamericanSymbolsConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MesoamericanSymbolsVertical.route) {
                        MesoamericanSymbolsVerticalScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MesoamericanSymbolsWrite.route, false)) {
                                    navController.navigate(Screen.MesoamericanSymbolsWrite.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MesoamericanSymbolsThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MesoamericanSymbolsConclusion.route) {
                        MesoamericanSymbolsConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MesoamericanSymbolsThinking.route, false)) {
                                    navController.navigate(Screen.MesoamericanSymbolsThinking.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToAnotherWayToCount = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.OvercomingLimitsIntro.route) {
                        OvercomingLimitsIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(Screen.AnotherWayToCount.route, fallback = Screen.AnotherWayToCount.route)
                            },
                            onNavigateNext = { navController.navigate(Screen.OvercomingLimitsPreviousNumbers.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.OvercomingLimitsPreviousNumbers.route) {
                        OvercomingLimitsPreviousNumbersScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.OvercomingLimitsIntro.route, false)) {
                                    navController.navigate(Screen.OvercomingLimitsIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.OvercomingLimitsNextFive.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.OvercomingLimitsNextFive.route) {
                        OvercomingLimitsNextFiveScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.OvercomingLimitsPreviousNumbers.route, false)) {
                                    navController.navigate(Screen.OvercomingLimitsPreviousNumbers.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.OvercomingLimitsLogic.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.OvercomingLimitsLogic.route) {
                        OvercomingLimitsLogicScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.OvercomingLimitsNextFive.route, false)) {
                                    navController.navigate(Screen.OvercomingLimitsNextFive.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.OvercomingLimitsLastFoot.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.OvercomingLimitsLastFoot.route) {
                        OvercomingLimitsLastFootScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.OvercomingLimitsLogic.route, false)) {
                                    navController.navigate(Screen.OvercomingLimitsLogic.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.OvercomingLimitsConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.OvercomingLimitsConclusion.route) {
                        OvercomingLimitsConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.OvercomingLimitsLastFoot.route, false)) {
                                    navController.navigate(Screen.OvercomingLimitsLastFoot.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToAnotherWayToCount = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.LargeNumbersIntro.route) {
                        LargeNumbersIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.LargeNumbersQuipu.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.LargeNumbersQuipu.route) {
                        LargeNumbersQuipuScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.LargeNumbersIntro.route, false)) {
                                    navController.navigate(Screen.LargeNumbersIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.LargeNumbersGrowing.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.LargeNumbersGrowing.route) {
                        LargeNumbersGrowingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.LargeNumbersQuipu.route, false)) {
                                    navController.navigate(Screen.LargeNumbersQuipu.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.LargeNumbersPattern.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.LargeNumbersPattern.route) {
                        LargeNumbersPatternScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.LargeNumbersGrowing.route, false)) {
                                    navController.navigate(Screen.LargeNumbersGrowing.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.LargeNumbersApp.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.LargeNumbersApp.route) {
                        LargeNumbersAppScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.LargeNumbersPattern.route, false)) {
                                    navController.navigate(Screen.LargeNumbersPattern.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.LargeNumbersConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.LargeNumbersConclusion.route) {
                        LargeNumbersConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.LargeNumbersApp.route, false)) {
                                    navController.navigate(Screen.LargeNumbersApp.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToYupana = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.MultiplyingWithYupanaIntro.route) {
                        MultiplyingWithYupanaIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Yupana.route,
                                    fallback = Screen.Yupana.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplyingWithYupanaFirstValues.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MultiplyingWithYupanaFirstValues.route) {
                        MultiplyingWithYupanaFirstValuesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Yupana.route,
                                    fallback = Screen.Yupana.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MultiplyingWithYupanaIntro.route, false)) {
                                    navController.navigate(Screen.MultiplyingWithYupanaIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplyingWithYupanaNextStep.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MultiplyingWithYupanaNextStep.route) {
                        MultiplyingWithYupanaNextStepScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Yupana.route,
                                    fallback = Screen.Yupana.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MultiplyingWithYupanaFirstValues.route, false)) {
                                    navController.navigate(Screen.MultiplyingWithYupanaFirstValues.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplyingWithYupanaOrganizing.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MultiplyingWithYupanaOrganizing.route) {
                        MultiplyingWithYupanaOrganizingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Yupana.route,
                                    fallback = Screen.Yupana.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MultiplyingWithYupanaNextStep.route, false)) {
                                    navController.navigate(Screen.MultiplyingWithYupanaNextStep.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplyingWithYupanaThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MultiplyingWithYupanaThinking.route) {
                        MultiplyingWithYupanaThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Yupana.route,
                                    fallback = Screen.Yupana.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MultiplyingWithYupanaOrganizing.route, false)) {
                                    navController.navigate(Screen.MultiplyingWithYupanaOrganizing.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplyingWithYupanaProcess.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MultiplyingWithYupanaProcess.route) {
                        MultiplyingWithYupanaProcessScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Yupana.route,
                                    fallback = Screen.Yupana.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MultiplyingWithYupanaThinking.route, false)) {
                                    navController.navigate(Screen.MultiplyingWithYupanaThinking.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplyingWithYupanaConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MultiplyingWithYupanaConclusion.route) {
                        MultiplyingWithYupanaConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Yupana.route,
                                    fallback = Screen.Yupana.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.MultiplyingWithYupanaProcess.route, false)) {
                                    navController.navigate(Screen.MultiplyingWithYupanaProcess.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToYupana = {
                                if (!navController.popBackStack(Screen.Yupana.route, false)) {
                                    navController.navigate(Screen.Yupana.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.ReverseMovementIntro.route) {
                        ReverseMovementIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Yupana.route,
                                    fallback = Screen.Yupana.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.ReverseMovementIskay.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ReverseMovementIskay.route) {
                        ReverseMovementIskayScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Yupana.route,
                                    fallback = Screen.Yupana.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.ReverseMovementIntro.route, false)) {
                                    navController.navigate(Screen.ReverseMovementIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.ReverseMovementKimsa.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ReverseMovementKimsa.route) {
                        ReverseMovementKimsaScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Yupana.route,
                                    fallback = Screen.Yupana.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.ReverseMovementIskay.route, false)) {
                                    navController.navigate(Screen.ReverseMovementIskay.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.ReverseMovementPisqa.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ReverseMovementPisqa.route) {
                        ReverseMovementPisqaScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Yupana.route,
                                    fallback = Screen.Yupana.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.ReverseMovementKimsa.route, false)) {
                                    navController.navigate(Screen.ReverseMovementKimsa.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.ReverseMovementPichana.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ReverseMovementPichana.route) {
                        ReverseMovementPichanaScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Yupana.route,
                                    fallback = Screen.Yupana.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.ReverseMovementPisqa.route, false)) {
                                    navController.navigate(Screen.ReverseMovementPisqa.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.ReverseMovementCancellation.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ReverseMovementCancellation.route) {
                        ReverseMovementCancellationScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Yupana.route,
                                    fallback = Screen.Yupana.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.ReverseMovementPichana.route, false)) {
                                    navController.navigate(Screen.ReverseMovementPichana.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.ReverseMovementQuestion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ReverseMovementQuestion.route) {
                        ReverseMovementQuestionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Yupana.route,
                                    fallback = Screen.Yupana.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.ReverseMovementCancellation.route, false)) {
                                    navController.navigate(Screen.ReverseMovementCancellation.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.ReverseMovementConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ReverseMovementConclusion.route) {
                        ReverseMovementConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.Yupana.route,
                                    fallback = Screen.Yupana.route
                                )
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.ReverseMovementQuestion.route, false)) {
                                    navController.navigate(Screen.ReverseMovementQuestion.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToYupana = {
                                if (!navController.popBackStack(Screen.Yupana.route, false)) {
                                    navController.navigate(Screen.Yupana.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.PracticingMultiplicationYupana.route) {
                        GameReturn(navController, ReturnHub.Yupana, Screen.Yupana.route) {
                            PracticingMultiplicationYupanaScreen(
                                onNavigateBack = {
                                    navController.popBackToOrigin(
                                        Screen.Yupana.route,
                                        fallback = Screen.Yupana.route
                                    )
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.PracticingSubtractionYupana.route) {
                        GameReturn(navController, ReturnHub.Yupana, Screen.Yupana.route) {
                            PracticingSubtractionYupanaScreen(
                                onNavigateBack = {
                                    navController.popBackToOrigin(
                                        Screen.Yupana.route,
                                        fallback = Screen.Yupana.route
                                    )
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.SorobanWriting.route) {
                        GameReturn(navController, ReturnHub.AnotherWayToCount, Screen.AnotherWayToCount.route) {
                            SorobanWritingScreen(
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                        navController.navigate(Screen.AnotherWayToCount.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.SuanpanWriting.route) {
                        GameReturn(navController, ReturnHub.AnotherWayToCount, Screen.AnotherWayToCount.route) {
                            SuanpanWritingScreen(
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                        navController.navigate(Screen.AnotherWayToCount.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.SchyotyWriting.route) {
                        GameReturn(navController, ReturnHub.AnotherWayToCount, Screen.AnotherWayToCount.route) {
                            SchyotyWritingScreen(
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                        navController.navigate(Screen.AnotherWayToCount.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.LargeNumbersWritingIntro.route) {
                        LargeNumbersWritingIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                    if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                        navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                    }
                                }
                            },
                            onNavigateNext = {
                                navController.navigate(Screen.LargeNumbersWriting.route) { launchSingleTop = true }
                            }
                        )
                    }
                    composable(Screen.LargeNumbersWriting.route) {
                        LargeNumbersWritingScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.AnotherWayToCount.route,
                                    fallback = Screen.AnotherWayToCount.route
                                )
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateToAnotherWayToCount = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.AbacusHistoryIntro.route) {
                        AbacusHistoryIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.AbacusHistorySuanpan.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AbacusHistorySuanpan.route) {
                        AbacusHistorySuanpanScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.AbacusHistoryIntro.route, false)) {
                                    navController.navigate(Screen.AbacusHistoryIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.AbacusHistorySoroban.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AbacusHistorySoroban.route) {
                        AbacusHistorySorobanScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.AbacusHistorySuanpan.route, false)) {
                                    navController.navigate(Screen.AbacusHistorySuanpan.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.AbacusHistoryThinking.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AbacusHistoryThinking.route) {
                        AbacusHistoryThinkingScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.AbacusHistorySoroban.route, false)) {
                                    navController.navigate(Screen.AbacusHistorySoroban.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.AbacusHistorySimilarities.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AbacusHistorySimilarities.route) {
                        AbacusHistorySimilaritiesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.AbacusHistoryThinking.route, false)) {
                                    navController.navigate(Screen.AbacusHistoryThinking.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.AbacusHistorySchyoty.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AbacusHistorySchyoty.route) {
                        AbacusHistorySchyotyScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.AbacusHistorySimilarities.route, false)) {
                                    navController.navigate(Screen.AbacusHistorySimilarities.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.AbacusHistoryCalculi.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AbacusHistoryCalculi.route) {
                        AbacusHistoryCalculiScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.AbacusHistorySchyoty.route, false)) {
                                    navController.navigate(Screen.AbacusHistorySchyoty.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.AbacusHistoryConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AbacusHistoryConclusion.route) {
                        AbacusHistoryConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.AbacusHistoryCalculi.route, false)) {
                                    navController.navigate(Screen.AbacusHistoryCalculi.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToAbacus = {
                                if (!navController.popBackStack(Screen.AnotherWayToCount.route, false)) {
                                    navController.navigate(Screen.AnotherWayToCount.route) { launchSingleTop = true }
                                }
                            }
                        )
                    }
                    composable(Screen.Calculi.route) {
                        GameReturn(navController, ReturnHub.AnotherWayToCount, Screen.AnotherWayToCount.route) {
                            CalculiScreen(
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore },
                                onNavigateBack = {
                                    navController.popBackToOrigin(
                                        Screen.AnotherWayToCount.route,
                                        fallback = Screen.AnotherWayToCount.route
                                    )
                                }
                            )
                        }
                    }
                    composable(Screen.AroundTheWorldIntro.route) {
                        AroundTheWorldIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldMathEvolution.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldMathEvolution.route) {
                        AroundTheWorldMathEvolutionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navController.navigate(Screen.AroundTheWorldIntro.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldBones.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldBones.route) {
                        AroundTheWorldBonesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navController.navigate(Screen.AroundTheWorldMathEvolution.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldPracticeBones.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldPracticeBones.route) {
                        AroundTheWorldPracticeBonesScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navController.navigate(Screen.AroundTheWorldBones.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldQuipus.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldQuipus.route) {
                        AroundTheWorldQuipusScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navController.navigate(Screen.AroundTheWorldPracticeBones.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldPracticeQuipu.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldPracticeQuipu.route) {
                        AroundTheWorldPracticeQuipuScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navController.navigate(Screen.AroundTheWorldQuipus.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldMesoamerican.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldMesoamerican.route) {
                        AroundTheWorldMesoamericanScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navController.navigate(Screen.AroundTheWorldPracticeQuipu.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldPracticeMesoamerican.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldPracticeMesoamerican.route) {
                        AroundTheWorldPracticeMesoamericanScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navController.navigate(Screen.AroundTheWorldMesoamerican.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldCalculi.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldCalculi.route) {
                        AroundTheWorldCalculiScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navController.navigate(Screen.AroundTheWorldPracticeMesoamerican.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldPracticeCalculi.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldPracticeCalculi.route) {
                        AroundTheWorldPracticeCalculiScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navController.navigate(Screen.AroundTheWorldCalculi.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldIndia.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldIndia.route) {
                        AroundTheWorldIndiaScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navController.navigate(Screen.AroundTheWorldPracticeCalculi.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldPracticeIndia.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldPracticeIndia.route) {
                        AroundTheWorldPracticeIndiaScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navController.navigate(Screen.AroundTheWorldIndia.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldChina.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldChina.route) {
                        AroundTheWorldChinaScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navController.navigate(Screen.AroundTheWorldPracticeIndia.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldPracticeSuanpan.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldPracticeSuanpan.route) {
                        AroundTheWorldPracticeSuanpanScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navController.navigate(Screen.AroundTheWorldChina.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldYupana.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldYupana.route) {
                        AroundTheWorldYupanaScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navController.navigate(Screen.AroundTheWorldPracticeSuanpan.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldPracticeYupana.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldPracticeYupana.route) {
                        AroundTheWorldPracticeYupanaScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navController.navigate(Screen.AroundTheWorldYupana.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldJapan.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldJapan.route) {
                        AroundTheWorldJapanScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navController.navigate(Screen.AroundTheWorldPracticeYupana.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldPracticeSoroban.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldPracticeSoroban.route) {
                        AroundTheWorldPracticeSorobanScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navController.navigate(Screen.AroundTheWorldJapan.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldRussia.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldRussia.route) {
                        AroundTheWorldRussiaScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navController.navigate(Screen.AroundTheWorldPracticeSoroban.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldPracticeSchyoty.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldPracticeSchyoty.route) {
                        AroundTheWorldPracticeSchyotyScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navController.navigate(Screen.AroundTheWorldRussia.route) { launchSingleTop = true } },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldConclusion.route) {
                        AroundTheWorldConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navController.navigate(Screen.AroundTheWorldPracticeSchyoty.route) { launchSingleTop = true } },
                            onNavigateToHome = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) }
                        )
                    }
                    composable(Screen.AroundTheWorldAdditionIntro.route) {
                        AroundTheWorldAdditionIntroScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldAdditionComplement.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldAdditionComplement.route) {
                        AroundTheWorldAdditionComplementScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navigateBackToExisting(Screen.AroundTheWorldAdditionIntro.route) },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldAdditionAfrica.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldAdditionAfrica.route) {
                        AroundTheWorldAdditionAfricaScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navigateBackToExisting(Screen.AroundTheWorldAdditionComplement.route) },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldAdditionAfricaGame.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldAdditionAfricaGame.route) {
                        AroundTheWorldAdditionAfricaGameScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navigateBackToExisting(Screen.AroundTheWorldAdditionAfrica.route) },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldAdditionQuipu.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldAdditionQuipu.route) {
                        AroundTheWorldAdditionQuipuScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navigateBackToExisting(Screen.AroundTheWorldAdditionAfricaGame.route) },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldAdditionQuipuGame.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldAdditionQuipuGame.route) {
                        AroundTheWorldAdditionQuipuGameScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navigateBackToExisting(Screen.AroundTheWorldAdditionQuipu.route) },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldAdditionMesoamerica.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldAdditionMesoamerica.route) {
                        AroundTheWorldAdditionMesoamericaScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navigateBackToExisting(Screen.AroundTheWorldAdditionQuipuGame.route) },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldAdditionMesoamericaGame.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldAdditionMesoamericaGame.route) {
                        AroundTheWorldAdditionMesoamericaGameScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navigateBackToExisting(Screen.AroundTheWorldAdditionMesoamerica.route) },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldAdditionEurope.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldAdditionEurope.route) {
                        AroundTheWorldAdditionEuropeScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navigateBackToExisting(Screen.AroundTheWorldAdditionMesoamericaGame.route) },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldAdditionEuropeGame.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldAdditionEuropeGame.route) {
                        AroundTheWorldAdditionEuropeGameScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navigateBackToExisting(Screen.AroundTheWorldAdditionEurope.route) },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldAdditionIndia.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldAdditionIndia.route) {
                        AroundTheWorldAdditionIndiaScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navigateBackToExisting(Screen.AroundTheWorldAdditionEuropeGame.route) },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldAdditionIndiaGame.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldAdditionIndiaGame.route) {
                        AroundTheWorldAdditionIndiaGameScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navigateBackToExisting(Screen.AroundTheWorldAdditionIndia.route) },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldAdditionChina.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldAdditionChina.route) {
                        AroundTheWorldAdditionChinaScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navigateBackToExisting(Screen.AroundTheWorldAdditionIndiaGame.route) },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldAdditionChinaGame.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldAdditionChinaGame.route) {
                        AroundTheWorldAdditionChinaGameScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navigateBackToExisting(Screen.AroundTheWorldAdditionChina.route) },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldAdditionYupana.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldAdditionYupana.route) {
                        AroundTheWorldAdditionYupanaScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navigateBackToExisting(Screen.AroundTheWorldAdditionChinaGame.route) },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldAdditionYupanaGame.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldAdditionYupanaGame.route) {
                        AroundTheWorldAdditionYupanaGameScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navigateBackToExisting(Screen.AroundTheWorldAdditionYupana.route) },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldAdditionJapan.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldAdditionJapan.route) {
                        AroundTheWorldAdditionJapanScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navigateBackToExisting(Screen.AroundTheWorldAdditionYupanaGame.route) },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldAdditionJapanGame.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldAdditionJapanGame.route) {
                        AroundTheWorldAdditionJapanGameScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navigateBackToExisting(Screen.AroundTheWorldAdditionJapan.route) },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldAdditionRussia.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldAdditionRussia.route) {
                        AroundTheWorldAdditionRussiaScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navigateBackToExisting(Screen.AroundTheWorldAdditionJapanGame.route) },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldAdditionRussiaGame.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldAdditionRussiaGame.route) {
                        AroundTheWorldAdditionRussiaGameScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navigateBackToExisting(Screen.AroundTheWorldAdditionRussia.route) },
                            onNavigateNext = { navController.navigate(Screen.AroundTheWorldAdditionConclusion.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AroundTheWorldAdditionConclusion.route) {
                        AroundTheWorldAdditionConclusionScreen(
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore },
                            onNavigateBack = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) },
                            onNavigatePrev = { navigateBackToExisting(Screen.AroundTheWorldAdditionRussiaGame.route) },
                            onNavigateToHome = { navController.popBackToOrigin(Screen.Index.route, fallback = Screen.Index.route) }
                        )
                    }
                    composable(Screen.IsItFree.route) {
                        IsItFreeScreen(
                            onNavigateToAbout = { navController.navigate(Screen.About.route) },
                            onNavigateBack = {
                                if (!navController.popBackStack()) {
                                    navController.navigate(Screen.Subjects.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.About.route) {
                        AboutScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack()) {
                                    navController.navigate(Screen.Subjects.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.Settings.route) {
                        SettingsScreen(
                            currentLanguage = language,
                            currentBreakTime = breakTime,
                            currentSkinColor = skinColor,
                            currentCalendar = calendar,
                            onLanguageChanged = { lang ->
                                scope.launch { preferences.setLanguage(lang) }
                            },
                            onBreakTimeChanged = { minutes ->
                                scope.launch { preferences.setBreakTime(minutes) }
                            },
                            onSkinColorChanged = { color ->
                                scope.launch { preferences.setSkinColor(color) }
                            },
                            onCalendarChanged = { cal ->
                                scope.launch { preferences.setCalendar(cal) }
                            },
                            onScoreSynced = { synced ->
                                if (synced > counter) counter = synced
                            },
                            onNavigateBack = {
                                if (!navController.popBackStack()) {
                                    navController.navigate(Screen.Index.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.LatestAddition.route) {
                        LatestAdditionScreen(
                            onNavigateToReturningWithAbacus = { navController.navigate(Screen.ReturningWithAbacusIntro.route) { launchSingleTop = true } },
                            onNavigateToWhichMethod = { navController.navigate(Screen.WhichMethodIntro.route) { launchSingleTop = true } },
                            onNavigateToIbnAlHaytham = { navController.navigate(Screen.IbnAlHaythamIntro.route) { launchSingleTop = true } },
                            onNavigateToTheMethod = { navController.navigate(Screen.TheMethodIntro.route) { launchSingleTop = true } },
                            onNavigateToPracticingMethod = { navController.navigate(Screen.PracticingMethodIntro.route) { launchSingleTop = true } },
                            onNavigateToNothingIsForever = { navController.navigate(Screen.NothingIsForeverIntro.route) { launchSingleTop = true } },
                            onNavigateToWhichSource = { navController.navigate(Screen.WhichSourceIntro.route) { launchSingleTop = true } },
                            onNavigateToFirstHumans = { navController.navigate(Screen.FirstHumansIntro.route) { launchSingleTop = true } },
                            onNavigateToMiddleEastArchaeology = { navController.navigate(Screen.MiddleEastArchaeologyKingList.route) { launchSingleTop = true } },
                            onNavigateToMesoamericanArchaeology = { navController.navigate(Screen.MesoamericanArchaeologyAltarQ.route) { launchSingleTop = true } },
                            onNavigateToAreYouMyFather = { navController.navigate(Screen.AreYouMyFatherParents.route) { launchSingleTop = true } },
                            onNavigateToOurSurname = { navController.navigate(Screen.OurSurnameRelatives.route) { launchSingleTop = true } },
                            onNavigateToSequenceGameDecimalOrder = { navController.navigate(Screen.SequenceGameDecimalOrderRules.route) { launchSingleTop = true } },
                            onNavigateToMyNicknameIs = { navController.navigate(Screen.MyNicknameIsIntro.route) { launchSingleTop = true } },
                            onNavigateToMyNameIs = { navController.navigate(Screen.MyNameIsIntro.route) { launchSingleTop = true } },
                            onNavigateToGreaterOrSmallerReal = { navController.navigate(Screen.GreaterOrSmallerRealRules.route) { launchSingleTop = true } },
                            onNavigateToNewFrontiers = { navController.navigate(Screen.NewFrontiersIntro.route) { launchSingleTop = true } },
                            onNavigateToCopyingNature = { navController.navigate(Screen.CopyingNatureIntro.route) { launchSingleTop = true } },
                            onNavigateToContinuity = { navController.navigate(Screen.ContinuityIntro.route) { launchSingleTop = true } },
                            onNavigateToReviewing = { navController.navigate(Screen.ReviewingIntro.route) { launchSingleTop = true } },
                            onNavigateBack = {
                                if (!navController.popBackStack()) {
                                    navController.navigate(Screen.Index.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToWhatIsIt = { navController.navigate(Screen.WhatIsItIntroduction.route) { launchSingleTop = true } },
                            onNavigateToMultiplicationTableZero = { navController.navigate(Screen.MultiplicationTableZeroIntroduction.route) { launchSingleTop = true } },
                            onNavigateToMultiplicationDivisionRelationship = { navController.navigate(Screen.MultiplicationDivisionRelationshipIntro.route) { launchSingleTop = true } },
                            onNavigateToDivisionRecipe = { navController.navigate(Screen.DivisionRecipeIntro.route) { launchSingleTop = true } },
                            onNavigateToExtendedDivisionRecipe = { navController.navigate(Screen.ExtendedDivisionRecipeIntro.route) { launchSingleTop = true } },
                            onNavigateToMultiplicationTableEqualSides = { navController.navigate(Screen.MultiplicationTableEqualSidesIntroduction.route) { launchSingleTop = true } },
                            onNavigateToMultiplicationTableDoubleValues = { navController.navigate(Screen.MultiplicationTableDoubleValuesIntroduction.route) { launchSingleTop = true } },
                            onNavigateToMultiplicationTableTripleValues = { navController.navigate(Screen.MultiplicationTableTripleValuesIntroduction.route) { launchSingleTop = true } },
                            onNavigateToMultiplicationTableFirstSquareNumber = { navController.navigate(Screen.MultiplicationTableFirstSquareNumberIntroduction.route) { launchSingleTop = true } },
                            onNavigateToMultiplicationTableMyBody = { navController.navigate(Screen.MultiplicationTableMyBodyIntroduction.route) { launchSingleTop = true } },
                            onNavigateToMultiplyingWithFlowers = { navController.navigate(Screen.MultiplicationTableMultiplyingWithFlowersIntroduction.route) { launchSingleTop = true } },
                            onNavigateToWeeksOfLife = { navController.navigate(Screen.MultiplicationTableWeeksOfLifeIntroduction.route) { launchSingleTop = true } },
                            onNavigateToMultiplyingWithGroups = { navController.navigate(Screen.MultiplyingWithGroupsRules.route) { launchSingleTop = true } },
                            onNavigateToMultiplyingWithGroupsLevel2 = { navController.navigate(Screen.MultiplyingWithGroupsLevel2Rules.route) { launchSingleTop = true } },
                            onNavigateToMatchingTables = { navController.navigate(Screen.MultiplicationTableMatchingTablesRules.route) { launchSingleTop = true } },
                            onNavigateToMatchingTables67 = { navController.navigate(Screen.MultiplicationTableMatchingTables67Rules.route) { launchSingleTop = true } },
                            onNavigateToMatchingTables24 = { navController.navigate(Screen.MultiplicationTableMatchingTables24Rules.route) { launchSingleTop = true } },
                            onNavigateToMyFirstCube = { navController.navigate(Screen.MyFirstCubeIntroduction.route) { launchSingleTop = true } },
                            onNavigateToMatchingTables248 = { navController.navigate(Screen.MultiplicationTableMatchingTables248Rules.route) { launchSingleTop = true } },
                            onNavigateToMatchingTables39 = { navController.navigate(Screen.MultiplicationTableMatchingTables39Rules.route) { launchSingleTop = true } },
                            onNavigateToCompleteTheMultiplicationTable = { navController.navigate(Screen.MultiplicationTableCompleteRules.route) { launchSingleTop = true } },
                            onNavigateToPracticingMultiplicationByOneDigitNumbers = { navController.navigate(Screen.MultiplicationTablePracticingOneDigitRules.route) { launchSingleTop = true } },
                            onNavigateToTypedValues = { navController.navigate(Screen.MultiplicationTableTypedValuesRules.route) { launchSingleTop = true } },
                            onNavigateToChosenNumbers = { navController.navigate(Screen.MultiplicationTableChosenNumbersRules.route) { launchSingleTop = true } },
                            onNavigateToTheLast = { navController.navigate(Screen.TheLastIntroduction.route) { launchSingleTop = true } },
                            onNavigateToCarryingInAdditionIntro = { navController.navigate(Screen.CarryingInAdditionIntro.route) { launchSingleTop = true } },
                            onNavigateToLargeNumbersIntro = { navController.navigate(Screen.LargeNumbersIntro.route) { launchSingleTop = true } },
                            onNavigateToQuipuOnTheYupana = { navController.navigate(Screen.QuipuOnTheYupanaIntro.route) { launchSingleTop = true } },
                            onNavigateToMesoamericanSymbols = { navController.navigate(Screen.MesoamericanSymbolsIntro.route) { launchSingleTop = true } },
                            onNavigateToOvercomingLimits = { navController.navigate(Screen.OvercomingLimitsIntro.route) { launchSingleTop = true } },
                            onNavigateToBuildingLikeAMesoamerican = { navController.navigate(Screen.BuildingLikeAMesoamericanIntro.route) { launchSingleTop = true } },
                            onNavigateToMesoamericanOrders = { navController.navigate(Screen.MesoamericanOrdersIntro.route) { launchSingleTop = true } },
                            onNavigateToTextOrNumber = { navController.navigate(Screen.TextOrNumberIntro.route) { launchSingleTop = true } },
                            onNavigateToTheMissingNumbers = { navController.navigate(Screen.MissingNumbersIntro.route) { launchSingleTop = true } },
                            onNavigateToIPreferThis = { navController.navigate(Screen.IPreferThisIntro.route) { launchSingleTop = true } },
                            onNavigateToBuildingLikeEtruscanRomans = { navController.navigate(Screen.BuildingLikeEtruscanRomansIntro.route) { launchSingleTop = true } },
                            onNavigateToEtruscanRomanTens = { navController.navigate(Screen.EtruscanRomanTensIntro.route) { launchSingleTop = true } },
                            onNavigateToHundredsAndThousands = { navController.navigate(Screen.HundredsAndThousandsIntro.route) { launchSingleTop = true } },
                            onNavigateToCalculi = { navController.navigate(Screen.Calculi.route) { launchSingleTop = true } },
                            onNavigateToAbacusHistory = { navController.navigate(Screen.AbacusHistoryIntro.route) { launchSingleTop = true } },
                            onNavigateToTheSameResult = { navController.navigate(Screen.TheSameResultIntro.route) { launchSingleTop = true } },
                            onNavigateToHalfPiece = { navController.navigate(Screen.HalfPieceIntro.route) { launchSingleTop = true } },
                            onNavigateToBiggerOrSmaller = { navController.navigate(Screen.BiggerOrSmallerIntro.route) { launchSingleTop = true } },
                            onNavigateToGreaterOrSmallerGame = { navController.navigate(Screen.GreaterOrSmallerGame.route) { launchSingleTop = true } },
                            onNavigateToMeasuringOneDirection = { navController.navigate(Screen.MeasuringOneDirectionIntro.route) { launchSingleTop = true } },
                            onNavigateToWalkingBackwards = { navController.navigate(Screen.WalkingBackwardsIntro.route) { launchSingleTop = true } },
                            onNavigateToComplementAndSubtraction = { navController.navigate(Screen.ComplementAndSubtractionIntro.route) { launchSingleTop = true } },
                            onNavigateToSunTzuSubtraction = { navController.navigate(Screen.SunTzuSubtractionIntro.route) { launchSingleTop = true } },
                            onNavigateToPracticingSubtraction = { navController.navigate(Screen.PracticingSubtraction.route) { launchSingleTop = true } },
                            onNavigateToPracticingSubtractionTyped = { navController.navigate(Screen.PracticingSubtractionTyped.route) { launchSingleTop = true } },
                            onNavigateToPracticingSubtractionChosen = { navController.navigate(Screen.PracticingSubtractionChosen.route) { launchSingleTop = true } },
                            onNavigateToAroundTheWorld = { navController.navigate(Screen.AroundTheWorldIntro.route) { launchSingleTop = true } },
                            onNavigateToAroundTheWorldAddition = { navController.navigate(Screen.AroundTheWorldAdditionIntro.route) { launchSingleTop = true } },
                            onNavigateToCarryOrNotCarry = { navController.navigate(Screen.CarryOrNotCarryIntro.route) { launchSingleTop = true } },
                            onNavigateToAdvancingAndComplementing = { navController.navigate(Screen.AdvancingAndComplementingIntro.route) { launchSingleTop = true } },
                            onNavigateToOddOrEven = { navController.navigate(Screen.OddOrEvenGame.route) { launchSingleTop = true } },
                            onNavigateToOddOrEvenClass = { navController.navigate(Screen.OddOrEvenClassIntro.route) { launchSingleTop = true } },
                            onNavigateToExpanding = { navController.navigate(Screen.ExpandingIntro.route) { launchSingleTop = true } },
                            onNavigateToGroupingThrees = { navController.navigate(Screen.GroupingThrees.route) { launchSingleTop = true } },
                            onNavigateToRunningAmongNumbersIntro = { navController.navigate(Screen.RunningAmongNumbersIntro.route) { launchSingleTop = true } },
                            onNavigateToSharedOriginIntro = { navController.navigate(Screen.SharedOriginIntro.route) { launchSingleTop = true } },
                            onNavigateToMatterAndEnergyIntro = { navController.navigate(Screen.MatterAndEnergyIntro.route) { launchSingleTop = true } },
                            onNavigateToCountingWithBonesIntro = { navController.navigate(Screen.CountingWithBonesIntro.route) { launchSingleTop = true } },
                            onNavigateToEverythingWasTogether = { navController.navigate(Screen.UniverseExpansion.route) { launchSingleTop = true } },
                            onNavigateToSharingWithWhomIntro = { navController.navigate(Screen.SharingWithWhomIntro.route) { launchSingleTop = true } },
                            onNavigateToQuipusIntro = { navController.navigate(Screen.QuipusIntro.route) { launchSingleTop = true } },
                            onNavigateToPracticingWithQuipus = { navController.navigate(Screen.PracticingWithQuipusIntro.route) { launchSingleTop = true } },
                            onNavigateToEqualityIntro = { navController.navigate(Screen.EqualityIntro.route) { launchSingleTop = true } },
                            onNavigateToHistoricalEqualityIntro = { navController.navigate(Screen.HistoricalEqualityIntro.route) { launchSingleTop = true } },
                            onNavigateToHistoricalEqualityPyramidsIntro = { navController.navigate(Screen.HistoricalEqualityPyramidsIntro.route) { launchSingleTop = true } },
                            onNavigateToPracticingAdditionChosen = { navController.navigate(Screen.PracticingAdditionChosenGame.route) { launchSingleTop = true } },
                            onNavigateToSunTzuLearning = { navController.navigate(Screen.SunTzuLearningIntro.route) { launchSingleTop = true } },
                            onNavigateToDivisionAndRemainder = { navController.navigate(Screen.DivisionAndRemainderIntro.route) { launchSingleTop = true } },
                            onNavigateToWritingTheQuotient = { navController.navigate(Screen.WritingTheQuotientIntro.route) { launchSingleTop = true } },
                            onNavigateToWritingQuotientAndRemainder = { navController.navigate(Screen.WritingQuotientAndRemainderIntro.route) { launchSingleTop = true } },
                            onNavigateToChoosingDividendAndDivisor = { navController.navigate(Screen.ChoosingDividendAndDivisorIntro.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.Streak.route) {
                        StreakScreen(
                            streakCount = streakCount,
                            completedDates = completedDates,
                            streakDays = streakDays,
                            language = language,
                            calendarType = calendar,
                            reminderEnabled = reminderEnabled,
                            reminderHour = reminderHour,
                            reminderMinute = reminderMinute,
                            onStreakDaysChanged = { scope.launch { preferences.setStreakDays(it) } },
                            onReminderEnabledChanged = { enabled ->
                                scope.launch { preferences.setReminderEnabled(enabled) }
                                if (enabled) requestNotificationPermissionIfNeeded()
                            },
                            onReminderTimeChanged = { hour, minute ->
                                scope.launch {
                                    preferences.setReminderHour(hour)
                                    preferences.setReminderMinute(minute)
                                }
                            },
                            onNavigateBack = {
                                if (!navController.popBackStack()) {
                                    navController.navigate(Screen.Index.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        )
                    }
                    composable(Screen.Clap.route) {
                        GameReturn(navController, ReturnHub.Workout, Screen.Workout.route) {
                            ClapScreen(
                                skinColor = skinColor,
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.Workout.route, false)) {
                                        navController.navigate(Screen.Workout.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.FeetAndHands.route) {
                        GameReturn(navController, ReturnHub.Workout, Screen.Workout.route) {
                            FeetAndHandsScreen(
                                skinColor = skinColor,
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.Workout.route, false)) {
                                        navController.navigate(Screen.Workout.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.ExercisingAddition.route) {
                        GameReturn(navController, ReturnHub.Workout, Screen.Workout.route) {
                            ExercisingAdditionScreen(
                                skinColor = skinColor,
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.Workout.route, false)) {
                                        navController.navigate(Screen.Workout.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.Relationship.route) {
                        GameReturn(navController, ReturnHub.Workout, Screen.Workout.route) {
                            RelationshipScreen(
                                skinColor = skinColor,
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.Workout.route, false)) {
                                        navController.navigate(Screen.Workout.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.ExercisingMultiplicationL2.route) {
                        GameReturn(navController, ReturnHub.Workout, Screen.Workout.route) {
                            ExercisingMultiplicationL2Screen(
                                skinColor = skinColor,
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.Workout.route, false)) {
                                        navController.navigate(Screen.Workout.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.PracticingAdditionIntro.route) {
                        PracticingAdditionIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                    navController.navigate(Screen.Abacus.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.PracticingAddition.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.PracticingAddition.route) {
                        GameReturn(navController, ReturnHub.Abacus, Screen.Abacus.route) {
                            PracticingAdditionScreen(
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                        navController.navigate(Screen.Abacus.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.MultiplicationTableWithAbacusIntro.route) {
                        MultiplicationTableWithAbacusIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                    navController.navigate(Screen.Abacus.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableWithAbacus.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MultiplicationTableWithAbacus.route) {
                        GameReturn(navController, ReturnHub.Abacus, Screen.Abacus.route) {
                            MultiplicationTableWithAbacusScreen(
                                onNavigateBack = {
                                    navController.popBackToOrigin(
                                        Screen.Abacus.route,
                                        Screen.Index.route,
                                        fallback = Screen.Index.route
                                    )
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.MultiplicationTableHub.route) {
                        MultiplicationTableHubScreen(
                            scrollState = multiplicationTableScrollState,
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Index.route, false)) {
                                    navController.navigate(Screen.Index.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateToWhatIsIt = { navController.navigate(Screen.WhatIsItIntroduction.route) { launchSingleTop = true } },
                            onNavigateToTheSameResult = { navController.navigate(Screen.MultiplicationTableZeroIntroduction.route) { launchSingleTop = true } },
                            onNavigateToEqualSides = { navController.navigate(Screen.MultiplicationTableEqualSidesIntroduction.route) { launchSingleTop = true } },
                            onNavigateToDoubleValues = { navController.navigate(Screen.MultiplicationTableDoubleValuesIntroduction.route) { launchSingleTop = true } },
                            onNavigateToTripleValues = { navController.navigate(Screen.MultiplicationTableTripleValuesIntroduction.route) { launchSingleTop = true } },
                            onNavigateToFirstSquareNumber = { navController.navigate(Screen.MultiplicationTableFirstSquareNumberIntroduction.route) { launchSingleTop = true } },
                            onNavigateToMyBody = { navController.navigate(Screen.MultiplicationTableMyBodyIntroduction.route) { launchSingleTop = true } },
                            onNavigateToMultiplyingWithFlowers = { navController.navigate(Screen.MultiplicationTableMultiplyingWithFlowersIntroduction.route) { launchSingleTop = true } },
                            onNavigateToMatchingTables = { navController.navigate(Screen.MultiplicationTableMatchingTablesRules.route) { launchSingleTop = true } },
                            onNavigateToMatchingTables67 = { navController.navigate(Screen.MultiplicationTableMatchingTables67Rules.route) { launchSingleTop = true } },
                            onNavigateToMatchingTables24 = { navController.navigate(Screen.MultiplicationTableMatchingTables24Rules.route) { launchSingleTop = true } },
                            onNavigateToWeeksOfLife = { navController.navigate(Screen.MultiplicationTableWeeksOfLifeIntroduction.route) { launchSingleTop = true } },
                            onNavigateToMultiplyingWithGroups = { navController.navigate(Screen.MultiplyingWithGroupsRules.route) { launchSingleTop = true } },
                            onNavigateToMultiplyingWithGroupsLevel2 = { navController.navigate(Screen.MultiplyingWithGroupsLevel2Rules.route) { launchSingleTop = true } },
                            onNavigateToMyFirstCube = { navController.navigate(Screen.MyFirstCubeIntroduction.route) { launchSingleTop = true } },
                            onNavigateToMatchingTables248 = { navController.navigate(Screen.MultiplicationTableMatchingTables248Rules.route) { launchSingleTop = true } },
                            onNavigateToMatchingTables39 = { navController.navigate(Screen.MultiplicationTableMatchingTables39Rules.route) { launchSingleTop = true } },
                            onNavigateToCompleteTheMultiplicationTable = { navController.navigate(Screen.MultiplicationTableCompleteRules.route) { launchSingleTop = true } },
                            onNavigateToPracticingMultiplicationByOneDigitNumbers = { navController.navigate(Screen.MultiplicationTablePracticingOneDigitRules.route) { launchSingleTop = true } },
                            onNavigateToTypedValues = { navController.navigate(Screen.MultiplicationTableTypedValuesRules.route) { launchSingleTop = true } },
                            onNavigateToChosenNumbers = { navController.navigate(Screen.MultiplicationTableChosenNumbersRules.route) { launchSingleTop = true } },
                            onNavigateToTheLast = { navController.navigate(Screen.TheLastIntroduction.route) { launchSingleTop = true } },
                            onNavigateToCongratulation = { navController.navigate(Screen.Congratulation.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableZeroIntroduction.route) {
                        MultiplicationTableZeroIntroductionScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableZeroWhereIsMyFood.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableZeroWhereIsMyFood.route) {
                        MultiplicationTableZeroWhereIsMyFoodScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableZeroThinking.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableZeroThinking.route) {
                        MultiplicationTableZeroThinkingScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableZeroVisualizing.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableZeroVisualizing.route) {
                        MultiplicationTableZeroVisualizingScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableZeroRule.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableZeroRule.route) {
                        MultiplicationTableZeroRuleScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableZeroReadingRule.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableZeroReadingRule.route) {
                        MultiplicationTableZeroReadingRuleScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableZeroConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableZeroConclusion.route) {
                        MultiplicationTableZeroConclusionScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateToMultiplicationTableHub = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableEqualSidesIntroduction.route) {
                        MultiplicationTableEqualSidesIntroductionScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableEqualSidesLikeYou.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableEqualSidesLikeYou.route) {
                        MultiplicationTableEqualSidesLikeYouScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableEqualSidesThinking.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableEqualSidesThinking.route) {
                        MultiplicationTableEqualSidesThinkingScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableEqualSidesVisualizing.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableEqualSidesVisualizing.route) {
                        MultiplicationTableEqualSidesVisualizingScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableEqualSidesRule.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableEqualSidesRule.route) {
                        MultiplicationTableEqualSidesRuleScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableEqualSidesReadingRule.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableEqualSidesReadingRule.route) {
                        MultiplicationTableEqualSidesReadingRuleScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableEqualSidesConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableEqualSidesConclusion.route) {
                        MultiplicationTableEqualSidesConclusionScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateToMultiplicationTableHub = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableDoubleValuesIntroduction.route) {
                        MultiplicationTableDoubleValuesIntroductionScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableDoubleValuesLikeYou.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableDoubleValuesLikeYou.route) {
                        MultiplicationTableDoubleValuesLikeYouScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableDoubleValuesThinking.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableDoubleValuesThinking.route) {
                        MultiplicationTableDoubleValuesThinkingScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableDoubleValuesVisualizing.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableDoubleValuesVisualizing.route) {
                        MultiplicationTableDoubleValuesVisualizingScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableDoubleValuesRule.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableDoubleValuesRule.route) {
                        MultiplicationTableDoubleValuesRuleScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableDoubleValuesReadingRule.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableDoubleValuesReadingRule.route) {
                        MultiplicationTableDoubleValuesReadingRuleScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableDoubleValuesConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableDoubleValuesConclusion.route) {
                        MultiplicationTableDoubleValuesConclusionScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateToMultiplicationTableHub = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableTripleValuesIntroduction.route) {
                        MultiplicationTableTripleValuesIntroductionScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableTripleValuesLikeYou.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableTripleValuesLikeYou.route) {
                        MultiplicationTableTripleValuesLikeYouScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableTripleValuesThinking.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableTripleValuesThinking.route) {
                        MultiplicationTableTripleValuesThinkingScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableTripleValuesCommon.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableTripleValuesCommon.route) {
                        MultiplicationTableTripleValuesCommonScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableTripleValuesVisualizing.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableTripleValuesVisualizing.route) {
                        MultiplicationTableTripleValuesVisualizingScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableTripleValuesRule.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableTripleValuesRule.route) {
                        MultiplicationTableTripleValuesRuleScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableTripleValuesReadingRule.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableTripleValuesReadingRule.route) {
                        MultiplicationTableTripleValuesReadingRuleScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableTripleValuesConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableTripleValuesConclusion.route) {
                        MultiplicationTableTripleValuesConclusionScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateToMultiplicationTableHub = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableFirstSquareNumberIntroduction.route) {
                        MultiplicationTableFirstSquareNumberIntroductionScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableFirstSquareNumberSquares.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableFirstSquareNumberSquares.route) {
                        MultiplicationTableFirstSquareNumberSquaresScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableFirstSquareNumberThinking.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableFirstSquareNumberThinking.route) {
                        MultiplicationTableFirstSquareNumberThinkingScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableFirstSquareNumberTimesTwo.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableFirstSquareNumberTimesTwo.route) {
                        MultiplicationTableFirstSquareNumberTimesTwoScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableFirstSquareNumberVisualizing.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableFirstSquareNumberVisualizing.route) {
                        MultiplicationTableFirstSquareNumberVisualizingScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableFirstSquareNumberRule.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableFirstSquareNumberRule.route) {
                        MultiplicationTableFirstSquareNumberRuleScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableFirstSquareNumberReadingRule.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableFirstSquareNumberReadingRule.route) {
                        MultiplicationTableFirstSquareNumberReadingRuleScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableFirstSquareNumberConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableFirstSquareNumberConclusion.route) {
                        MultiplicationTableFirstSquareNumberConclusionScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateToMultiplicationTableHub = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMyBodyIntroduction.route) {
                        MultiplicationTableMyBodyIntroductionScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableMyBody.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMyBody.route) {
                        MultiplicationTableMyBodyScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableMyBodyThinking.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMyBodyThinking.route) {
                        MultiplicationTableMyBodyThinkingScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableMyBodyTimesFive.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMyBodyTimesFive.route) {
                        MultiplicationTableMyBodyTimesFiveScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableMyBodyVisualizing.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMyBodyVisualizing.route) {
                        MultiplicationTableMyBodyVisualizingScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableMyBodyRule.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMyBodyRule.route) {
                        MultiplicationTableMyBodyRuleScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableMyBodyReadingRule.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMyBodyReadingRule.route) {
                        MultiplicationTableMyBodyReadingRuleScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableMyBodyConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMyBodyConclusion.route) {
                        MultiplicationTableMyBodyConclusionScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateToMultiplicationTableHub = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMultiplyingWithFlowersIntroduction.route) {
                        MultiplicationTableMultiplyingWithFlowersIntroductionScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableMultiplyingWithFlowersFlowers.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMultiplyingWithFlowersFlowers.route) {
                        MultiplicationTableMultiplyingWithFlowersFlowersScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTableMultiplyingWithFlowersIntroduction.route) },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableMultiplyingWithFlowersThinking.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMultiplyingWithFlowersThinking.route) {
                        MultiplicationTableMultiplyingWithFlowersThinkingScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTableMultiplyingWithFlowersFlowers.route) },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableMultiplyingWithFlowersTimesTwo.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMultiplyingWithFlowersTimesTwo.route) {
                        MultiplicationTableMultiplyingWithFlowersTimesTwoScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTableMultiplyingWithFlowersThinking.route) },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableMultiplyingWithFlowersTimesThree.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMultiplyingWithFlowersTimesThree.route) {
                        MultiplicationTableMultiplyingWithFlowersTimesThreeScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTableMultiplyingWithFlowersTimesTwo.route) },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableMultiplyingWithFlowersVisualizing.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMultiplyingWithFlowersVisualizing.route) {
                        MultiplicationTableMultiplyingWithFlowersVisualizingScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTableMultiplyingWithFlowersTimesThree.route) },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableMultiplyingWithFlowersRule.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMultiplyingWithFlowersRule.route) {
                        MultiplicationTableMultiplyingWithFlowersRuleScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTableMultiplyingWithFlowersVisualizing.route) },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableMultiplyingWithFlowersReadingRule.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMultiplyingWithFlowersReadingRule.route) {
                        MultiplicationTableMultiplyingWithFlowersReadingRuleScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTableMultiplyingWithFlowersRule.route) },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableMultiplyingWithFlowersConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMultiplyingWithFlowersConclusion.route) {
                        MultiplicationTableMultiplyingWithFlowersConclusionScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTableMultiplyingWithFlowersReadingRule.route) },
                            onNavigateToMultiplicationTableHub = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMatchingTablesRules.route) {
                        MatchingTablesRulesScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableMatchingTablesGame.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMatchingTablesGame.route) {
                        MatchingTablesGameScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTableMatchingTablesRules.route) },
                            onNavigateToMultiplicationTableHub = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMatchingTables67Rules.route) {
                        MatchingTables67RulesScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableMatchingTables67Game.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMatchingTables67Game.route) {
                        MatchingTables67GameScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTableMatchingTables67Rules.route) },
                            onNavigateToMultiplicationTableHub = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMatchingTables24Rules.route) {
                        MatchingTables24RulesScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableMatchingTables24Game.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMatchingTables24Game.route) {
                        MatchingTables24GameScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTableMatchingTables24Rules.route) },
                            onNavigateToMultiplicationTableHub = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMatchingTables248Rules.route) {
                        MatchingTables248RulesScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableMatchingTables248Game.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMatchingTables248Game.route) {
                        MatchingTables248GameScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTableMatchingTables248Rules.route) },
                            onNavigateToMultiplicationTableHub = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMatchingTables39Rules.route) {
                        MatchingTables39RulesScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableMatchingTables39Game.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableMatchingTables39Game.route) {
                        MatchingTables39GameScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTableMatchingTables39Rules.route) },
                            onNavigateToMultiplicationTableHub = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableCompleteRules.route) {
                        CompleteTheMultiplicationTableRulesScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableCompleteGame.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableCompleteGame.route) {
                        CompleteTheMultiplicationTableGameScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTableCompleteRules.route) },
                            onNavigateToMultiplicationTableHub = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTablePracticingOneDigitRules.route) {
                        PracticingMultiplicationByOneDigitNumbersRulesScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTablePracticingOneDigitGame.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTablePracticingOneDigitGame.route) {
                        PracticingMultiplicationByOneDigitNumbersGameScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTablePracticingOneDigitRules.route) },
                            onNavigateToMultiplicationTableHub = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableTypedValuesRules.route) {
                        PracticingMultiplicationWithTypedValuesRulesScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableTypedValuesGame.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableTypedValuesGame.route) {
                        PracticingMultiplicationWithTypedValuesGameScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTableTypedValuesRules.route) },
                            onNavigateToMultiplicationTableHub = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableChosenNumbersRules.route) {
                        PracticingMultiplicationWithChosenNumbersRulesScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableChosenNumbersGame.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableChosenNumbersGame.route) {
                        PracticingMultiplicationWithChosenNumbersGameScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTableChosenNumbersRules.route) },
                            onNavigateToMultiplicationTableHub = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TheLastIntroduction.route) {
                        TheLastIntroductionScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.TheLastNonagon.route) { launchSingleTop = true } },
                            currentScoreReader = { counter },
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TheLastNonagon.route) {
                        TheLastNonagonScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.TheLastIntroduction.route) },
                            onNavigateNext = { navController.navigate(Screen.TheLastVisualizing.route) { launchSingleTop = true } },
                            currentScoreReader = { counter },
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TheLastVisualizing.route) {
                        TheLastVisualizingScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.TheLastNonagon.route) },
                            onNavigateNext = { navController.navigate(Screen.TheLastRule.route) { launchSingleTop = true } },
                            currentScoreReader = { counter },
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TheLastRule.route) {
                        TheLastRuleScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.TheLastVisualizing.route) },
                            onNavigateNext = { navController.navigate(Screen.TheLastFromThree.route) { launchSingleTop = true } },
                            currentScoreReader = { counter },
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TheLastFromThree.route) {
                        TheLastFromThreeScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.TheLastRule.route) },
                            onNavigateNext = { navController.navigate(Screen.TheLastReadingRule.route) { launchSingleTop = true } },
                            currentScoreReader = { counter },
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TheLastReadingRule.route) {
                        TheLastReadingRuleScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.TheLastFromThree.route) },
                            onNavigateNext = { navController.navigate(Screen.TheLastConclusion.route) { launchSingleTop = true } },
                            currentScoreReader = { counter },
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.TheLastConclusion.route) {
                        TheLastConclusionScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.TheLastReadingRule.route) },
                            onNavigateToMultiplicationTableHub = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            currentScoreReader = { counter },
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableWeeksOfLifeIntroduction.route) {
                        MultiplicationTableWeeksOfLifeIntroductionScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableWeeksOfLifeWeeks.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableWeeksOfLifeWeeks.route) {
                        MultiplicationTableWeeksOfLifeWeeksScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTableWeeksOfLifeIntroduction.route) },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableWeeksOfLifeVisualizing.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableWeeksOfLifeVisualizing.route) {
                        MultiplicationTableWeeksOfLifeVisualizingScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTableWeeksOfLifeWeeks.route) },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableWeeksOfLifeRule.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableWeeksOfLifeRule.route) {
                        MultiplicationTableWeeksOfLifeRuleScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTableWeeksOfLifeVisualizing.route) },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableWeeksOfLifeFromSix.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableWeeksOfLifeFromSix.route) {
                        MultiplicationTableWeeksOfLifeFromSixScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTableWeeksOfLifeRule.route) },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableWeeksOfLifeReadingRule.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableWeeksOfLifeReadingRule.route) {
                        MultiplicationTableWeeksOfLifeReadingRuleScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTableWeeksOfLifeFromSix.route) },
                            onNavigateNext = { navController.navigate(Screen.MultiplicationTableWeeksOfLifeConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplicationTableWeeksOfLifeConclusion.route) {
                        MultiplicationTableWeeksOfLifeConclusionScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplicationTableWeeksOfLifeReadingRule.route) },
                            onNavigateToMultiplicationTableHub = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MyFirstCubeIntroduction.route) {
                        MyFirstCubeIntroductionScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.MyFirstCubePolygon.route) { launchSingleTop = true } },
                            currentScoreReader = { counter },
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MyFirstCubePolygon.route) {
                        MyFirstCubePolygonScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MyFirstCubeIntroduction.route) },
                            onNavigateNext = { navController.navigate(Screen.MyFirstCubeOctagon.route) { launchSingleTop = true } },
                            currentScoreReader = { counter },
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MyFirstCubeOctagon.route) {
                        MyFirstCubeOctagonScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MyFirstCubePolygon.route) },
                            onNavigateNext = { navController.navigate(Screen.MyFirstCubeVisualizing.route) { launchSingleTop = true } },
                            currentScoreReader = { counter },
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MyFirstCubeVisualizing.route) {
                        MyFirstCubeVisualizingScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MyFirstCubeOctagon.route) },
                            onNavigateNext = { navController.navigate(Screen.MyFirstCubeRule.route) { launchSingleTop = true } },
                            currentScoreReader = { counter },
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MyFirstCubeRule.route) {
                        MyFirstCubeRuleScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MyFirstCubeVisualizing.route) },
                            onNavigateNext = { navController.navigate(Screen.MyFirstCubeFromTwo.route) { launchSingleTop = true } },
                            currentScoreReader = { counter },
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MyFirstCubeFromTwo.route) {
                        MyFirstCubeFromTwoScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MyFirstCubeRule.route) },
                            onNavigateNext = { navController.navigate(Screen.MyFirstCubeFromFour.route) { launchSingleTop = true } },
                            currentScoreReader = { counter },
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MyFirstCubeFromFour.route) {
                        MyFirstCubeFromFourScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MyFirstCubeFromTwo.route) },
                            onNavigateNext = { navController.navigate(Screen.MyFirstCubeReadingRule.route) { launchSingleTop = true } },
                            currentScoreReader = { counter },
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MyFirstCubeReadingRule.route) {
                        MyFirstCubeReadingRuleScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MyFirstCubeFromFour.route) },
                            onNavigateNext = { navController.navigate(Screen.MyFirstCubeConclusion.route) { launchSingleTop = true } },
                            currentScoreReader = { counter },
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MyFirstCubeConclusion.route) {
                        MyFirstCubeConclusionScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MyFirstCubeReadingRule.route) },
                            onNavigateToMultiplicationTableHub = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            currentScoreReader = { counter },
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplyingWithGroupsRules.route) {
                        MultiplyingWithGroupsRulesScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplyingWithGroupsGame.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MultiplyingWithGroupsGame.route) {
                        MultiplyingWithGroupsGameScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplyingWithGroupsRules.route) },
                            onNavigateToMultiplicationTableHub = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplyingWithGroupsLevel2Rules.route) {
                        MultiplyingWithGroupsLevel2RulesScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplyingWithGroupsLevel2Game.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MultiplyingWithGroupsLevel2Game.route) {
                        MultiplyingWithGroupsLevel2GameScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popOrNavigateTo(Screen.MultiplyingWithGroupsLevel2Rules.route) },
                            onNavigateToMultiplicationTableHub = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.WhatIsItIntroduction.route) {
                        WhatIsItIntroductionScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigateNext = { navController.navigate(Screen.WhatIsItTableOf5.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.WhatIsItTableOf5.route) {
                        WhatIsItTableOf5Screen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.WhatIsItThinking.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.WhatIsItThinking.route) {
                        WhatIsItThinkingScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.WhatIsItStepByStep.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.WhatIsItStepByStep.route) {
                        WhatIsItStepByStepScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.WhatIsItStep1.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.WhatIsItStep1.route) {
                        WhatIsItStep1Screen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.WhatIsItStep2.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.WhatIsItStep2.route) {
                        WhatIsItStep2Screen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateNext = { navController.navigate(Screen.WhatIsItConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.WhatIsItConclusion.route) {
                        WhatIsItConclusionScreen(
                            onNavigateBack = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            onNavigatePrev = { navController.popBackStack() },
                            onNavigateToMultiplicationTableHub = {
                                navController.popBackToOrigin(
                                    Screen.MultiplicationTableHub.route,
                                    fallback = Screen.MultiplicationTableHub.route
                                )
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.MultiplyingWithAbacusIntro.route) {
                        MultiplyingWithAbacusIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                    navController.navigate(Screen.Abacus.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplyingWithAbacus.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MultiplyingWithAbacus.route) {
                        GameReturn(navController, ReturnHub.Abacus, Screen.Abacus.route) {
                            MultiplyingWithAbacusScreen(
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                        navController.navigate(Screen.Abacus.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.MultiplyingWithAbacusLevel2Intro.route) {
                        MultiplyingWithAbacusLevel2IntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                    navController.navigate(Screen.Abacus.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplyingWithAbacusLevel2.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MultiplyingWithAbacusLevel2.route) {
                        GameReturn(navController, ReturnHub.Abacus, Screen.Abacus.route) {
                            MultiplyingWithAbacusLevel2Screen(
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                        navController.navigate(Screen.Abacus.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.MultiplyingWithoutLimitsIntro.route) {
                        MultiplyingWithoutLimitsIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                    navController.navigate(Screen.Abacus.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.MultiplyingWithoutLimits.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.MultiplyingWithoutLimits.route) {
                        GameReturn(navController, ReturnHub.Abacus, Screen.Abacus.route) {
                            MultiplyingWithoutLimitsScreen(
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                        navController.navigate(Screen.Abacus.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.CarryingIntro.route) {
                        CarryingIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                    navController.navigate(Screen.Abacus.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.Carrying.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.Carrying.route) {
                        GameReturn(navController, ReturnHub.Abacus, Screen.Abacus.route) {
                            CarryingScreen(
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                        navController.navigate(Screen.Abacus.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.SubtractingWithAbacusIntro.route) {
                        SubtractingWithAbacusIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                    navController.navigate(Screen.Abacus.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.SubtractingWithAbacus.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.SubtractingWithAbacus.route) {
                        GameReturn(navController, ReturnHub.Abacus, Screen.Abacus.route) {
                            SubtractingWithAbacusScreen(
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                        navController.navigate(Screen.Abacus.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.ReturningWithAbacusIntro.route) {
                        ReturningWithAbacusIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                    navController.navigate(Screen.Abacus.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.ReturningWithAbacusVisualizing.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.ReturningWithAbacusVisualizing.route) {
                        ReturningWithAbacusVisualizingScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                    navController.navigate(Screen.Abacus.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.ReturningWithAbacusIntro.route, false)) {
                                    navController.navigate(Screen.ReturningWithAbacusIntro.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.ReturningWithAbacusThinking.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.ReturningWithAbacusThinking.route) {
                        ReturningWithAbacusThinkingScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                    navController.navigate(Screen.Abacus.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.ReturningWithAbacusVisualizing.route, false)) {
                                    navController.navigate(Screen.ReturningWithAbacusVisualizing.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.ReturningWithAbacusBorrowing.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.ReturningWithAbacusBorrowing.route) {
                        ReturningWithAbacusBorrowingScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                    navController.navigate(Screen.Abacus.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.ReturningWithAbacusThinking.route, false)) {
                                    navController.navigate(Screen.ReturningWithAbacusThinking.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.ReturningWithAbacusOnAbacus.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.ReturningWithAbacusOnAbacus.route) {
                        ReturningWithAbacusOnAbacusScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                    navController.navigate(Screen.Abacus.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.ReturningWithAbacusBorrowing.route, false)) {
                                    navController.navigate(Screen.ReturningWithAbacusBorrowing.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.ReturningWithAbacusPlay.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.ReturningWithAbacusPlay.route) {
                        ReturningWithAbacusPlayScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                    navController.navigate(Screen.Abacus.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.ReturningWithAbacusOnAbacus.route, false)) {
                                    navController.navigate(Screen.ReturningWithAbacusOnAbacus.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.ReturningWithAbacusConclusion.route) { launchSingleTop = true } },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.ReturningWithAbacusConclusion.route) {
                        ReturningWithAbacusConclusionScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                    navController.navigate(Screen.Abacus.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigatePrev = {
                                if (!navController.popBackStack(Screen.ReturningWithAbacusPlay.route, false)) {
                                    navController.navigate(Screen.ReturningWithAbacusPlay.route) { launchSingleTop = true }
                                }
                            },
                            onNavigateToAbacus = {
                                if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                    navController.navigate(Screen.Abacus.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            currentScore = counter,
                            onScoreChanged = { newScore -> counter = newScore }
                        )
                    }
                    composable(Screen.AddingWithAbacusIntro.route) {
                        AddingWithAbacusIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                    navController.navigate(Screen.Abacus.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.AddingWithAbacus.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AddingWithAbacus.route) {
                        GameReturn(navController, ReturnHub.Abacus, Screen.Abacus.route) {
                            AddingWithAbacusScreen(
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                        navController.navigate(Screen.Abacus.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.ComplementToTenIntro.route) {
                        ComplementToTenIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                    navController.navigate(Screen.Abacus.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.ComplementToTen.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.ComplementToTen.route) {
                        GameReturn(navController, ReturnHub.Abacus, Screen.Abacus.route) {
                            ComplementToTenScreen(
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                        navController.navigate(Screen.Abacus.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.AddingLargeNumbersIntro.route) {
                        AddingLargeNumbersIntroScreen(
                            onNavigateBack = {
                                if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                    navController.navigate(Screen.Abacus.route) {
                                        popUpTo(0) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onNavigateNext = { navController.navigate(Screen.AddingLargeNumbers.route) { launchSingleTop = true } }
                        )
                    }
                    composable(Screen.AddingLargeNumbers.route) {
                        GameReturn(navController, ReturnHub.Abacus, Screen.Abacus.route) {
                            AddingLargeNumbersScreen(
                                onNavigateBack = {
                                    if (!navController.popBackStack(Screen.Abacus.route, false)) {
                                        navController.navigate(Screen.Abacus.route) {
                                            popUpTo(0) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                currentScore = counter,
                                onScoreChanged = { newScore -> counter = newScore }
                            )
                        }
                    }
                    composable(Screen.Congratulation.route) {
                        CongratulationScreen(
                            onNavigateBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }

    if (showBreakDialog) {
        AlertDialog(
            onDismissRequest = { },
            title = { Text(uiStrings.common.breakReminderTitle) },
            text = { Text(uiStrings.common.breakMessage) },
            confirmButton = {
                TextButton(onClick = {
                    breakStartTime = System.currentTimeMillis() / 1000L
                    showBreakDialog = false
                }) {
                    Text(uiStrings.common.imBack)
                }
            }
        )
    }
}

/**
 * Leaves a class and goes back to its own hub, also when the class was opened from Latest
 * Addition: never list Latest Addition in [origins]. When a class has more than one origin, the
 * most recent one on the back stack wins, whatever their order here. Opens [fallback] when none of
 * them is on the back stack.
 */
@SuppressLint("RestrictedApi") // currentBackStack is the only way to read the order of the stack.
private fun NavController.popBackToOrigin(vararg origins: String, fallback: String) {
    val origin = currentBackStack.value.dropLast(1)
        .lastOrNull { it.destination.route in origins }
        ?.destination?.route
    if (origin != null && popBackStack(origin, false)) return
    navigate(fallback) {
        popUpTo(0) { inclusive = true }
        launchSingleTop = true
    }
}

/**
 * Goes back to [route] when it is already on the back stack, and opens it
 * otherwise. The fallback matters when the screen is the restored start
 * destination (the app resumes on the last visited route): the stack is empty
 * there, so a plain popBackStack() would leave the Previous button doing nothing.
 */
private fun NavController.popOrNavigateTo(route: String) {
    if (!popBackStack(route, false)) {
        navigate(route) { launchSingleTop = true }
    }
}

/** Screens a single-screen game can be opened from, with the label of their return button. */
private val gameOriginHubs = mapOf(
    Screen.FirstSteps.route to ReturnHub.FirstSteps,
    Screen.Workout.route to ReturnHub.Workout,
    Screen.Abacus.route to ReturnHub.Abacus,
    Screen.Yupana.route to ReturnHub.Yupana,
    Screen.Returning.route to ReturnHub.Returning,
    Screen.Measuring.route to ReturnHub.Measuring,
    Screen.RunningAndGrowing.route to ReturnHub.RunningAndGrowing,
    Screen.AnotherWayToCount.route to ReturnHub.AnotherWayToCount,
    Screen.MultiplicationTableHub.route to ReturnHub.MultiplicationTable,
)

/**
 * Adds the green return button below a single-screen game. It goes back to the
 * hub the user tapped to open the game and is labeled with that hub's title; when
 * the game was not opened from a hub (Latest Addition, or the restored start
 * screen), it goes to [defaultRoute] instead.
 */
@Composable
private fun GameReturn(
    navController: NavController,
    defaultHub: ReturnHub,
    defaultRoute: String,
    content: @Composable () -> Unit
) {
    val originRoute = remember { navController.previousBackStackEntry?.destination?.route }
    val originHub = originRoute?.let { gameOriginHubs[it] }
    val targetRoute = if (originHub != null) originRoute else defaultRoute
    GameWithReturnButton(
        hub = originHub ?: defaultHub,
        onReturn = { navController.popBackToOrigin(targetRoute, fallback = targetRoute) },
        content = content
    )
}
