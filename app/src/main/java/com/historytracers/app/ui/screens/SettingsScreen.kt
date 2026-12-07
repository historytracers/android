// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import android.app.Activity
import android.app.PendingIntent
import android.graphics.Bitmap
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.historytracers.app.data.DriveAuthorization
import com.historytracers.app.data.DriveSyncError
import com.historytracers.app.data.PendingResetChoice
import com.historytracers.app.data.DriveSyncManager
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.AutoSizeTitleText
import com.historytracers.app.ui.components.CustomImageAdjustDialog
import com.historytracers.app.ui.components.MULTIPLICATION_CUSTOM_OBJECT_INDEX
import com.historytracers.app.ui.components.MultiplicationTableObjects
import com.historytracers.app.ui.components.loadMultiplicationBitmap
import com.historytracers.app.ui.components.saveCustomMultiplicationImage
import com.historytracers.app.ui.features.HubTitleStrings
import com.historytracers.app.ui.features.SettingsScreenStrings
import com.historytracers.app.ui.features.hubTitleStringsForLanguage
import com.historytracers.app.ui.features.settingsScreenStringsForLanguage
import com.historytracers.app.ui.theme.SkinColorPalette
import com.historytracers.app.calendar.CalendarType
import java.io.File
import java.io.IOException
import java.text.DateFormat
import java.util.Date
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** Tag for the Drive sync events logged by this screen (see also DriveSyncManager). */
private const val DRIVE_SYNC_UI_TAG = "DriveSyncUI"

private fun availableLanguages(hts: HubTitleStrings) = listOf(
    "en-US" to hts.langEnUs,
    "pt-BR" to hts.langPtBr,
    "es-ES" to hts.langEsEs
)

private val availableBreakTimes = listOf(15, 25, 30, 35, 45, 50, 60)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    currentLanguage: String,
    currentBreakTime: Int,
    currentSkinColor: String,
    currentCalendar: String,
    onLanguageChanged: (String) -> Unit,
    onBreakTimeChanged: (Int) -> Unit,
    onSkinColorChanged: (String) -> Unit,
    onCalendarChanged: (String) -> Unit,
    onScoreSynced: (Int) -> Unit = {},
    onNavigateBack: () -> Unit,
    onStartLearning: (() -> Unit)? = null
) {
    val s = LocalUiStrings.current
    val xs = settingsScreenStringsForLanguage(LocalAppLanguage.current)
    val hts = hubTitleStringsForLanguage(LocalAppLanguage.current)
    var languageExpanded by remember { mutableStateOf(false) }
    var breakTimeExpanded by remember { mutableStateOf(false) }

    val selectedLangLabel = availableLanguages(hts).firstOrNull { it.first == currentLanguage }?.second
        ?: currentLanguage

    val scrollState = rememberScrollState()

    Box(modifier = Modifier.fillMaxSize()) {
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
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = s.common.back)
                    }
                    AutoSizeTitleText(
                        text = s.common.settings,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(scrollState)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // First item, on the setup screen too, so users find the optional Drive
                // backup without scrolling past every other setting.
                DriveSyncSection(xs = xs, onScoreSynced = onScoreSynced)

                Spacer(Modifier.height(8.dp))
                Divider()
                Spacer(Modifier.height(8.dp))

                Text(
                    text = s.common.language,
                    style = MaterialTheme.typography.titleMedium
                )

                ExposedDropdownMenuBox(
                    expanded = languageExpanded,
                    onExpandedChange = { languageExpanded = it }
                ) {
                    OutlinedTextField(
                        value = selectedLangLabel,
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = languageExpanded) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor()
                    )
                    ExposedDropdownMenu(
                        expanded = languageExpanded,
                        onDismissRequest = { languageExpanded = false }
                    ) {
                        availableLanguages(hts).forEach { (code, label) ->
                            DropdownMenuItem(
                                text = { Text(label) },
                                onClick = {
                                    onLanguageChanged(code)
                                    languageExpanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(Modifier.height(8.dp))
                Divider()
                Spacer(Modifier.height(8.dp))

                Text(
                    text = s.common.breakTime,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = s.common.breakTimeDesc,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                ExposedDropdownMenuBox(
                    expanded = breakTimeExpanded,
                    onExpandedChange = { breakTimeExpanded = it }
                ) {
                    OutlinedTextField(
                        value = "$currentBreakTime ${s.common.minutes}",
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = breakTimeExpanded) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor()
                    )
                    ExposedDropdownMenu(
                        expanded = breakTimeExpanded,
                        onDismissRequest = { breakTimeExpanded = false }
                    ) {
                        availableBreakTimes.forEach { minutes ->
                            DropdownMenuItem(
                                text = { Text("$minutes ${s.common.minutes}") },
                                onClick = {
                                    onBreakTimeChanged(minutes)
                                    breakTimeExpanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(Modifier.height(8.dp))
                Divider()
                Spacer(Modifier.height(8.dp))

                Text(
                    text = s.common.calendar,
                    style = MaterialTheme.typography.titleMedium
                )

                val calendarListState = rememberLazyListState()

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 300.dp)
                        .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(8.dp))
                        .clip(RoundedCornerShape(8.dp))
                ) {
                    LazyColumn(state = calendarListState) {
                        items(CalendarType.entries) { calendar ->
                            val isSelected = currentCalendar == calendar.id
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .selectable(
                                        selected = isSelected,
                                        onClick = { onCalendarChanged(calendar.id) },
                                        role = Role.RadioButton
                                    )
                                    .padding(horizontal = 16.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = isSelected,
                                    onClick = null
                                )
                                Spacer(Modifier.width(12.dp))
                                Text(
                                    text = calendarLabel(calendar, xs),
                                    style = MaterialTheme.typography.bodyLarge,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                    CalendarScrollbar(
                        listState = calendarListState,
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .padding(end = 2.dp)
                            .fillMaxHeight()
                    )
                }

                Spacer(Modifier.height(8.dp))
                Divider()
                Spacer(Modifier.height(8.dp))

                Text(
                    text = s.common.skinColor,
                    style = MaterialTheme.typography.titleMedium
                )

                LazyVerticalGrid(
                    columns = GridCells.Fixed(6),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 300.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(SkinColorPalette) { (color, hex) ->
                        val isSelected = currentSkinColor.equals(hex, ignoreCase = true)
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(color, CircleShape)
                                .then(
                                    if (isSelected) Modifier.border(3.dp, MaterialTheme.colorScheme.primary, CircleShape)
                                    else Modifier
                                )
                                .clickable { onSkinColorChanged(hex) }
                        )
                    }
                }

                Spacer(Modifier.height(8.dp))
                Divider()
                Spacer(Modifier.height(8.dp))

                MultiplicationImageSection(xs)
            }

            // Kept outside the scrolling list so it stays visible however long the
            // settings get.
            onStartLearning?.let { onStart ->
                Button(
                    onClick = onStart,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF4CAF50),
                        contentColor = Color.White
                    )
                ) {
                    Text(xs.startLearning)
                }
            }
        }

        VerticalScrollbar(
            scrollState = scrollState,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 2.dp)
        )
    }
}

@Composable
private fun MultiplicationImageSection(xs: SettingsScreenStrings) {
    val context = LocalContext.current
    val preferences = remember { UserPreferences(context) }
    val scope = rememberCoroutineScope()
    val selectedObject by preferences.multiplicationObject.collectAsState(initial = 0)
    val customPath by preferences.multiplicationCustomImage.collectAsState(initial = "")
    var pendingBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var showAdjust by remember { mutableStateOf(false) }
    var saving by remember { mutableStateOf(false) }
    var saveError by remember { mutableStateOf<String?>(null) }

    val picker = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) {
            scope.launch {
                val bitmap = loadMultiplicationBitmap(context, uri)
                if (bitmap != null) {
                    pendingBitmap = bitmap
                    showAdjust = true
                }
            }
        }
    }

    Text(
        text = xs.multiplicationImageTitle,
        style = MaterialTheme.typography.titleMedium
    )
    Text(
        text = xs.multiplicationImageDescription,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        MultiplicationTableObjects.forEachIndexed { index, emoji ->
            val selected = selectedObject == index
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        if (selected) MaterialTheme.colorScheme.primaryContainer
                        else MaterialTheme.colorScheme.surfaceVariant
                    )
                    .border(
                        width = 2.dp,
                        color = if (selected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .clickable {
                        scope.launch { preferences.setMultiplicationObject(index) }
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(text = emoji, fontSize = 22.sp)
            }
        }
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (customPath.isNotBlank()) {
            val customSelected = selectedObject == MULTIPLICATION_CUSTOM_OBJECT_INDEX
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .border(
                        width = 2.dp,
                        color = if (customSelected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.outline,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .clickable {
                        scope.launch {
                            preferences.setMultiplicationObject(MULTIPLICATION_CUSTOM_OBJECT_INDEX)
                        }
                    }
            ) {
                AsyncImage(
                    model = File(customPath),
                    contentDescription = xs.customImage,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
            Text(
                text = xs.customImage,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.weight(1f)
            )
        } else {
            Spacer(Modifier.weight(1f))
        }

        Button(
            onClick = {
                picker.launch(
                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                )
            }
        ) {
            Text(if (customPath.isBlank()) xs.chooseImage else xs.changeImage)
        }
    }

    val bitmap = pendingBitmap
    if (showAdjust && bitmap != null) {
        CustomImageAdjustDialog(
            bitmap = bitmap,
            title = xs.adjustImage,
            hint = xs.customImageHint,
            error = saveError,
            onDismiss = {
                showAdjust = false
                pendingBitmap = null
                saveError = null
            },
            onSave = { cropped ->
                if (!saving) {
                    saving = true
                    saveError = null
                    scope.launch {
                        try {
                            val path = withContext(Dispatchers.IO) {
                                saveCustomMultiplicationImage(context, cropped)
                            }
                            preferences.setMultiplicationCustomImage(path)
                            preferences.setMultiplicationObject(MULTIPLICATION_CUSTOM_OBJECT_INDEX)
                            showAdjust = false
                            pendingBitmap = null
                        } catch (e: CancellationException) {
                            throw e
                        } catch (e: IOException) {
                            saveError = xs.customImageSaveError
                        } finally {
                            saving = false
                        }
                    }
                }
            }
        )
    }
}

@Composable
private fun DriveSyncSection(xs: SettingsScreenStrings, onScoreSynced: (Int) -> Unit) {
    val s = LocalUiStrings.current
    val context = LocalContext.current
    val preferences = remember { UserPreferences(context) }
    val syncManager = remember { DriveSyncManager(context) }
    val scope = rememberCoroutineScope()

    val syncEnabled by preferences.driveSyncEnabled.collectAsState(initial = false)
    val account by preferences.driveSyncAccount.collectAsState(initial = "")
    val lastAccount by preferences.driveSyncLastAccount.collectAsState(initial = "")
    val lastSync by preferences.driveSyncLastSync.collectAsState(initial = 0L)

    var busy by remember { mutableStateOf(false) }
    var statusText by remember { mutableStateOf<String?>(null) }
    var statusIsError by remember { mutableStateOf(false) }
    var pendingAuthorization by remember { mutableStateOf<PendingIntent?>(null) }
    var showResetConfirmation by remember { mutableStateOf(false) }
    var showAccountChangeConfirmation by remember { mutableStateOf(false) }
    // Answers already given stay latched until a sync consumes them, so accepting one
    // prompt is not forgotten while the other prompt is shown.
    var pendingResetChoice by remember { mutableStateOf<PendingResetChoice?>(null) }
    var accountChangeApproved by remember { mutableStateOf(false) }

    val playServicesAvailable = remember { DriveSyncManager.isPlayServicesAvailable(context) }

    fun startSync() {
        if (busy) return
        scope.launch {
            busy = true
            statusText = null
            Log.i(DRIVE_SYNC_UI_TAG, "sync requested from Settings")
            val result = syncManager.syncNow(preferences, pendingResetChoice, accountChangeApproved)
            busy = false
            Log.i(
                DRIVE_SYNC_UI_TAG,
                "sync finished: success=${result.success} error=${result.error} " +
                    "detail=${result.detail}"
            )
            if (result.success) {
                onScoreSynced(preferences.score.first())
                pendingResetChoice = null
                accountChangeApproved = false
            }
            statusIsError = !result.success
            if (result.error == DriveSyncError.PERMISSION_REQUIRED &&
                result.resolution != null
            ) {
                pendingAuthorization = result.resolution
            }
            if (result.error == DriveSyncError.RESET_CONFIRMATION_REQUIRED) {
                showResetConfirmation = true
            }
            if (result.error == DriveSyncError.ACCOUNT_CONFIRMATION_REQUIRED) {
                showAccountChangeConfirmation = true
            }
            statusText = when {
                result.success -> xs.driveSyncSuccess
                result.error == DriveSyncError.RESET_CONFIRMATION_REQUIRED -> null
                result.error == DriveSyncError.ACCOUNT_CONFIRMATION_REQUIRED -> null
                result.error == DriveSyncError.NOT_SIGNED_IN -> xs.driveSyncNotSignedIn
                result.error == DriveSyncError.PERMISSION_REQUIRED -> xs.driveSyncPermissionRequired
                result.error == DriveSyncError.PLAY_SERVICES_UNAVAILABLE -> xs.driveSyncUnavailable
                else -> xs.driveSyncError
            }
        }
    }

    fun onAuthorization(authorization: DriveAuthorization) {
        Log.i(DRIVE_SYNC_UI_TAG, "authorization outcome: $authorization")
        when (authorization) {
            is DriveAuthorization.Granted -> scope.launch {
                preferences.setDriveSyncAccount(authorization.email)
                preferences.setDriveSyncEnabled(true)
                startSync()
            }
            is DriveAuthorization.NeedsUser -> pendingAuthorization = authorization.pendingIntent
            DriveAuthorization.Failed -> {
                statusIsError = true
                statusText = if (account.isBlank()) xs.driveSyncNotSignedIn else xs.driveSyncPermissionRequired
            }
        }
    }

    // Google's account picker / consent screen, used both to connect and when a sync
    // reports that access must be granted again.
    val authorizationLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartIntentSenderForResult()
    ) { result ->
        Log.i(DRIVE_SYNC_UI_TAG, "consent activity result: resultCode=${result.resultCode}")
        if (result.resultCode == Activity.RESULT_OK) {
            scope.launch { onAuthorization(syncManager.completeAuthorization(result.data)) }
        } else {
            onAuthorization(DriveAuthorization.Failed)
        }
    }

    LaunchedEffect(pendingAuthorization) {
        val pendingIntent = pendingAuthorization
        if (pendingIntent != null) {
            pendingAuthorization = null
            authorizationLauncher.launch(IntentSenderRequest.Builder(pendingIntent).build())
        }
    }

    val connectDrive: () -> Unit = {
        Log.i(DRIVE_SYNC_UI_TAG, "Connect Drive tapped (playServicesAvailable=$playServicesAvailable)")
        scope.launch { onAuthorization(syncManager.beginAuthorization()) }
    }

    LaunchedEffect(playServicesAvailable) {
        Log.i(
            DRIVE_SYNC_UI_TAG,
            "Drive section shown: playServicesAvailable=$playServicesAvailable " +
                "syncEnabled=$syncEnabled account=$account"
        )
    }

    Row(verticalAlignment = Alignment.CenterVertically) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = xs.driveSyncTitle,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = xs.driveSyncDescription,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Spacer(Modifier.width(12.dp))
        Switch(
            checked = syncEnabled,
            enabled = playServicesAvailable && !busy,
            onCheckedChange = { checked ->
                statusText = null
                if (checked) {
                    if (account.isBlank()) {
                        connectDrive()
                    } else {
                        scope.launch { preferences.setDriveSyncEnabled(true) }
                        startSync()
                    }
                } else {
                    scope.launch { preferences.setDriveSyncEnabled(false) }
                }
            }
        )
    }

    if (!playServicesAvailable) {
        Text(
            text = xs.driveSyncUnavailable,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.error
        )
        return
    }

    if (syncEnabled && account.isBlank()) {
        TextButton(onClick = connectDrive) {
            Text(xs.driveSyncSignIn)
        }
    }

    if (syncEnabled && account.isNotBlank()) {
        Text(
            text = String.format(xs.driveSyncAccount, account),
            style = MaterialTheme.typography.bodySmall
        )
        val lastSyncLabel = remember(lastSync, xs) {
            val formatted = if (lastSync > 0L) {
                DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT)
                    .format(Date(lastSync))
            } else {
                xs.driveSyncNever
            }
            String.format(xs.driveSyncLastSynced, formatted)
        }
        Text(
            text = lastSyncLabel,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { startSync() },
                enabled = !busy,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF4CAF50),
                    contentColor = Color.White
                )
            ) {
                Text(if (busy) xs.driveSyncSyncing else xs.driveSyncNow)
            }
            TextButton(
                onClick = {
                    scope.launch {
                        syncManager.disconnect(preferences)
                        statusText = null
                    }
                },
                enabled = !busy
            ) {
                Text(xs.driveSyncDisconnect)
            }
        }
    }

    statusText?.let { text ->
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = if (statusIsError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
        )
    }

    if (showResetConfirmation) {
        AlertDialog(
            onDismissRequest = { showResetConfirmation = false },
            title = { Text(xs.driveSyncResetTitle) },
            text = { Text(xs.driveSyncResetMessage) },
            confirmButton = {
                TextButton(onClick = {
                    showResetConfirmation = false
                    pendingResetChoice = PendingResetChoice.APPLY
                    startSync()
                }) { Text(xs.driveSyncResetApply) }
            },
            dismissButton = {
                TextButton(onClick = {
                    showResetConfirmation = false
                    pendingResetChoice = PendingResetChoice.KEEP_BACKUP
                    startSync()
                }) { Text(xs.driveSyncResetKeep) }
            }
        )
    }

    if (showAccountChangeConfirmation) {
        val cancelAccountChange: () -> Unit = {
            showAccountChangeConfirmation = false
            accountChangeApproved = false
            pendingResetChoice = null
            scope.launch {
                // Leave the device disconnected instead of syncing into an account the
                // user did not confirm.
                syncManager.disconnect(preferences)
                statusText = null
            }
        }
        AlertDialog(
            onDismissRequest = cancelAccountChange,
            title = { Text(xs.driveSyncAccountChangeTitle) },
            text = {
                Text(
                    String.format(
                        xs.driveSyncAccountChangeMessage,
                        lastAccount.ifBlank { account },
                        account
                    )
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    showAccountChangeConfirmation = false
                    accountChangeApproved = true
                    startSync()
                }) { Text(xs.driveSyncAccountChangeConfirm) }
            },
            dismissButton = {
                TextButton(onClick = cancelAccountChange) { Text(s.common.cancel) }
            }
        )
    }
}

private fun calendarLabel(calendar: CalendarType, xs: SettingsScreenStrings): String = when (calendar) {
    CalendarType.GREGORIAN -> xs.calGregorian
    CalendarType.JULIAN -> xs.calJulian
    CalendarType.HEBREW -> xs.calHebrew
    CalendarType.ISLAMIC -> xs.calIslamic
    CalendarType.PERSIAN -> xs.calPersian
    CalendarType.PERSIAN_ASTRONOMICAL -> xs.calShaka
    CalendarType.MAYAN -> xs.calMesoamerican
    CalendarType.MAYAN_EXTENDED -> xs.calMesoamericanExt
    CalendarType.HISPANIC -> xs.calHispanic
    CalendarType.INDIAN_CIVIL -> xs.calIndianCivil
    CalendarType.FRENCH_REPUBLICAN -> xs.calFrenchRepublican
    CalendarType.CHINESE -> xs.calChinese
    CalendarType.AYMARA -> xs.calAymara
    CalendarType.MAPUCHE -> xs.calMapuche
    CalendarType.INCA -> xs.calInca
    CalendarType.JAVANESE -> xs.calJavanese
    CalendarType.JAPANESE -> xs.calJapanese
}

private data class CalendarScrollMetrics(
    val itemCount: Int,
    val visibleCount: Int,
    val firstVisible: Int
)

@Composable
private fun CalendarScrollbar(
    listState: androidx.compose.foundation.lazy.LazyListState,
    modifier: Modifier = Modifier
) {
    // Derived so composition is not recomposed on every scroll-frame layout change.
    val metrics by remember(listState) {
        derivedStateOf {
            val info = listState.layoutInfo
            CalendarScrollMetrics(
                itemCount = info.totalItemsCount,
                visibleCount = info.visibleItemsInfo.size,
                firstVisible = listState.firstVisibleItemIndex
            )
        }
    }
    val itemCount = metrics.itemCount
    if (itemCount <= 0) return

    val firstVisible = metrics.firstVisible
    val visibleCount = metrics.visibleCount
    if (itemCount <= visibleCount) return

    val scrollbarAlpha by animateFloatAsState(
        targetValue = if (listState.isScrollInProgress) 1f else 0.4f,
        label = "calendarScrollbarAlpha"
    )

    val fraction = firstVisible.toFloat() / (itemCount - visibleCount).coerceAtLeast(1)
    val trackColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.15f)
    val thumbColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = scrollbarAlpha)

    Box(
        modifier = modifier
            .width(4.dp)
            .drawBehind {
                val barHeight = size.height * (visibleCount.toFloat() / itemCount).coerceIn(0.15f, 1f)
                val barTop = fraction * (size.height - barHeight)
                drawRoundRect(
                    color = trackColor,
                    cornerRadius = CornerRadius(2.dp.toPx()),
                    size = Size(size.width, size.height)
                )
                drawRoundRect(
                    color = thumbColor,
                    cornerRadius = CornerRadius(2.dp.toPx()),
                    topLeft = Offset(0f, barTop),
                    size = Size(size.width, barHeight)
                )
            }
    )
}

@Composable
private fun VerticalScrollbar(
    scrollState: androidx.compose.foundation.ScrollState,
    modifier: Modifier = Modifier
) {
    if (scrollState.maxValue <= 0) return

    val scrollbarAlpha by animateFloatAsState(
        targetValue = if (scrollState.isScrollInProgress) 1f else 0.4f,
        label = "scrollbarAlpha"
    )

    val fraction = scrollState.value.toFloat() / scrollState.maxValue
    val trackColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.15f)
    val thumbColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = scrollbarAlpha)

    Box(
        modifier = modifier
            .width(4.dp)
            .fillMaxHeight()
            .drawBehind {
                val barHeight = size.height * 0.3f
                val barTop = fraction * (size.height - barHeight)
                drawRoundRect(
                    color = trackColor,
                    cornerRadius = CornerRadius(2.dp.toPx()),
                    size = Size(size.width, size.height)
                )
                drawRoundRect(
                    color = thumbColor,
                    cornerRadius = CornerRadius(2.dp.toPx()),
                    topLeft = Offset(0f, barTop),
                    size = Size(size.width, barHeight)
                )
            }
    )
}
