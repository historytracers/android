// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.preferencesDataStore
import com.google.gson.Gson
import com.google.gson.JsonArray
import com.google.gson.JsonObject
import com.google.gson.JsonParser
import java.io.File
import java.time.LocalDate
import java.time.Period
import java.util.Locale
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

// A corrupted file would otherwise throw on every read and crash each launch; start
// over with empty preferences instead (Drive sync can restore the progress).
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(
    name = "user_preferences",
    corruptionHandler = ReplaceFileCorruptionHandler { emptyPreferences() }
)

// Account-linked Drive metadata must never leave the device through any backup path.
// On API 31+ the adb backup transport ignores the res/xml rules, so the file is kept in
// no_backup/, a directory that neither cloud backup, device transfer nor adb backup reads.
private val Context.driveLinkDataStore: DataStore<Preferences>
    get() = DriveLinkStore.instance(applicationContext ?: this)

private const val DRIVE_LINK_STORE_FILE_NAME = "drive_link.preferences_pb"

private object DriveLinkStore {
    @Volatile
    private var store: DataStore<Preferences>? = null

    @Synchronized
    fun instance(context: Context): DataStore<Preferences> {
        store?.let { return it }
        val created = PreferenceDataStoreFactory.create(
            corruptionHandler = ReplaceFileCorruptionHandler { emptyPreferences() },
            produceFile = { File(driveLinkStoreDirectory(context), DRIVE_LINK_STORE_FILE_NAME) }
        )
        store = created
        return created
    }
}

/** Directory of the Drive-link store, outside every backup domain. */
private fun driveLinkStoreDirectory(context: Context): File =
    File(context.noBackupFilesDir, "datastore")

/** Location used before the move to no_backup/, still present on upgraded installs. */
private fun legacyDriveLinkStoreFile(context: Context): File =
    File(File(context.filesDir, "datastore"), DRIVE_LINK_STORE_FILE_NAME)

/**
 * Emits immediately and then once a minute, so date-dependent values (such as the
 * streak) are recomputed when the local day changes, including right after the app
 * resumes from the background: a pending delay completes as soon as the process runs.
 */
private fun localDateTicks(): Flow<Unit> = flow {
    while (true) {
        emit(Unit)
        delay(60_000L)
    }
}

fun detectDefaultLanguage(locale: Locale = Locale.getDefault()): String {
    val lang = locale.language.lowercase()
    return when {
        lang.startsWith("pt") -> "pt-BR"
        lang.startsWith("es") -> "es-ES"
        lang.startsWith("en") -> "en-US"
        else -> "en-US"
    }
}

fun detectDefaultCalendar(locale: Locale = Locale.getDefault()): String {
    val lang = locale.language.lowercase()
    return when {
        lang == "he" -> "hebrew"
        lang == "ar" -> "islamic"
        lang == "fa" -> "persian"
        lang == "zh" -> "chinese"
        lang == "ja" -> "japanese"
        lang == "hi" -> "indian_civil"
        lang.startsWith("es") -> "hispanic"
        else -> "gregorian"
    }
}

/** Minimum age at which Google authorization for Drive Sync is offered. */
const val DRIVE_SYNC_MIN_AGE = 18

/** How long a restricted age answer must stand before it can be changed. */
const val DRIVE_SYNC_AGE_LOCK_MS = 24L * 60L * 60L * 1000L

/** Outcome of the neutral age screen shown before Google authorization. */
enum class DriveSyncAgeStatus { UNKNOWN, ALLOWED, RESTRICTED }

class UserPreferences(private val context: Context) {
    companion object {
        private val LANGUAGE_KEY = stringPreferencesKey("language")
        private val BREAK_TIME_KEY = intPreferencesKey("break_time")
        private val LAST_ROUTE_KEY = stringPreferencesKey("last_route")
        private val SCORE_KEY = intPreferencesKey("score")
        private val STREAK_COUNT_KEY = intPreferencesKey("streak_count")
        private val LAST_COMPLETED_DATE_KEY = stringPreferencesKey("last_completed_date")
        private val COMPLETED_DATES_KEY = stringSetPreferencesKey("completed_dates")
        private val STREAK_DAYS_KEY = stringSetPreferencesKey("streak_days")
        private val REMINDER_ENABLED_KEY = booleanPreferencesKey("reminder_enabled")
        private val REMINDER_HOUR_KEY = intPreferencesKey("reminder_hour")
        private val REMINDER_MINUTE_KEY = intPreferencesKey("reminder_minute")
        private val BREAK_START_TIME_KEY = longPreferencesKey("break_start_time")
        private val SKIN_COLOR_KEY = stringPreferencesKey("skin_color")
        private val FIRST_STEPS_SCROLL_KEY = intPreferencesKey("first_steps_scroll")
        private val WORKOUT_SCROLL_KEY = intPreferencesKey("workout_scroll")
        private val ABACUS_SCROLL_KEY = intPreferencesKey("abacus_scroll")
        private val YUPANA_SCROLL_KEY = intPreferencesKey("yupana_scroll")
        private val ANOTHER_WAY_TO_COUNT_SCROLL_KEY = intPreferencesKey("another_way_to_count_scroll")
        private val ROAD_TO_SOMEWHERE_SCROLL_KEY = intPreferencesKey("road_to_somewhere_scroll")
        private val WHERE_ARE_WE_FROM_SCROLL_KEY = intPreferencesKey("where_are_we_from_scroll")
private val MULTIPLICATION_TABLE_SCROLL_KEY = intPreferencesKey("multiplication_table_scroll")
        private val WHO_AM_I_SCROLL_KEY = intPreferencesKey("who_am_i_scroll")
        private val UNIVERSE_EXPANSION_STEP_KEY = intPreferencesKey("universe_expansion_step")
        private val MULTIPLICATION_OBJECT_KEY = intPreferencesKey("multiplication_object")
        private val MULTIPLICATION_CUSTOM_IMAGE_KEY = stringPreferencesKey("multiplication_custom_image")
        private val QUIPU_PRACTICE_STATE_KEY = stringPreferencesKey("quipu_practice_state")
        private val WORKOUT_SECTIONS_KEY = stringSetPreferencesKey("workout_sections")
        private val FIRST_STEPS_SECTIONS_KEY = stringSetPreferencesKey("first_steps_sections")
        private val WHO_AM_I_SECTIONS_KEY = stringSetPreferencesKey("who_am_i_sections")
        private val WHO_AM_I_LESSONS_MIGRATED_KEY = booleanPreferencesKey("who_am_i_lessons_migrated")
        private val ABACUS_SECTIONS_KEY = stringSetPreferencesKey("abacus_sections")
        private val YUPANA_SECTIONS_KEY = stringSetPreferencesKey("yupana_sections")
        private val I_AM_NOT_LIKE_YOU_SECTIONS_KEY = stringSetPreferencesKey("i_am_not_like_you_sections")
        private val ROAD_TO_SOMEWHERE_SECTIONS_KEY = stringSetPreferencesKey("road_to_somewhere_sections")
        private val RETURNING_SECTIONS_KEY = stringSetPreferencesKey("returning_sections")
        private val MEASURING_SECTIONS_KEY = stringSetPreferencesKey("measuring_sections")
        private val RUNNING_AND_GROWING_SECTIONS_KEY = stringSetPreferencesKey("running_and_growing_sections")
        private val WHERE_ARE_WE_FROM_SECTIONS_KEY = stringSetPreferencesKey("where_are_we_from_sections")
        private val ANOTHER_WAY_TO_COUNT_SECTIONS_KEY = stringSetPreferencesKey("another_way_to_count_sections")
        private val AROUND_THE_WORLD_SECTIONS_KEY = stringSetPreferencesKey("around_the_world_sections")
        private val AROUND_THE_WORLD_ADDITION_SECTIONS_KEY = stringSetPreferencesKey("around_the_world_addition_sections")
        private val LONG_DIVISION_SECTIONS_KEY = stringSetPreferencesKey("long_division_sections")
        private val MULTIPLICATION_TABLE_SECTIONS_KEY = stringSetPreferencesKey("multiplication_table_sections")
        private val SCIENTIFIC_METHOD_SECTIONS_KEY = stringSetPreferencesKey("scientific_method_sections")
        private val LITERATURE_AND_FACTS_SECTIONS_KEY = stringSetPreferencesKey("literature_and_facts_sections")
        private val FILLING_SPACES_SECTIONS_KEY = stringSetPreferencesKey("filling_spaces_sections")
        private val CLAIMED_LEVELS_KEY = stringSetPreferencesKey("claimed_levels")
        private val ONBOARDING_COMPLETED_KEY = booleanPreferencesKey("onboarding_completed")
        private val NOTIFICATION_PERMISSION_REQUESTED_KEY =
            booleanPreferencesKey("notification_permission_requested")
        private val SEEN_NEW_HUBS_KEY = stringSetPreferencesKey("seen_new_hubs")

        // One-time on-screen explanations; each id is shown once per device.
        private val SEEN_UI_HINTS_KEY = stringSetPreferencesKey("seen_ui_hints")
        private val AWARDED_SCREENS_KEY = stringSetPreferencesKey("awarded_screens")
        private val ARRIVAL_AWARDED_SCREENS_KEY = stringSetPreferencesKey("arrival_awarded_screens")
        private val CALENDAR_KEY = stringPreferencesKey("calendar")
        private val YUPANA_LESSONS_MIGRATED_KEY = booleanPreferencesKey("yupana_lessons_migrated_to_another_way_to_count")
        private val ABACUS_LESSONS_MIGRATED_KEY = booleanPreferencesKey("abacus_lessons_migrated_to_another_way_to_count")

        private val DRIVE_SYNC_ENABLED_KEY = booleanPreferencesKey("drive_sync_enabled")
        private val DRIVE_SYNC_ACCOUNT_KEY = stringPreferencesKey("drive_sync_account")
        private val DRIVE_SYNC_LAST_ACCOUNT_KEY = stringPreferencesKey("drive_sync_last_account")
        private val DRIVE_SYNC_LAST_SYNC_KEY = longPreferencesKey("drive_sync_last_sync")
        // syncRevision of the state last uploaded to Drive (device-local, kept in no_backup/).
        private val DRIVE_SYNC_UPLOADED_REVISION_KEY = intPreferencesKey("drive_sync_uploaded_revision")
        private val DRIVE_SYNC_RESET_PENDING_KEY = booleanPreferencesKey("drive_sync_reset_pending")
        private val DRIVE_SYNC_RESET_ACCOUNT_KEY = stringPreferencesKey("drive_sync_reset_account")
        private val DRIVE_SYNC_RESET_VERSION_KEY = intPreferencesKey("drive_sync_reset_version")
        // Neutral age screen shown before Google authorization (Google Play Families
        // policy). Only the allowed/restricted outcome is kept, nothing derived from the
        // birth date, and it lives in the no_backup drive_link store: never uploaded to
        // Drive nor restored from it. Absent until the age screen is answered.
        private val DRIVE_SYNC_AGE_ALLOWED_KEY = booleanPreferencesKey("drive_sync_age_allowed")
        // When a restricted answer was given; it cannot be changed for DRIVE_SYNC_AGE_LOCK_MS.
        private val DRIVE_SYNC_AGE_RESTRICTED_AT_KEY = longPreferencesKey("drive_sync_age_restricted_at")

        // Set in the same edit that copies the legacy drive_link values, so a retried
        // migration never overwrites the values already living in no_backup/.
        private val DRIVE_LINK_MIGRATED_KEY = booleanPreferencesKey("drive_link_migration_complete")

        private const val BACKUP_SCHEMA_VERSION = 1
        private val BACKUP_GSON = Gson()

        // Abacus writing/history lessons that moved to the Another Way to Count hub.
        private val ABACUS_SECTIONS_MOVED_TO_ANOTHER_WAY_TO_COUNT = setOf(
            "soroban_writing", "suanpan_writing", "schyoty_writing",
            "large_numbers_writing", "abacus_history"
        )

        // Device-local settings: never uploaded to Drive and never restored.
        private val DRIVE_SYNC_LOCAL_ONLY_KEYS = setOf(
            DRIVE_SYNC_ENABLED_KEY.name,
            DRIVE_SYNC_ACCOUNT_KEY.name,
            DRIVE_SYNC_LAST_ACCOUNT_KEY.name,
            DRIVE_SYNC_LAST_SYNC_KEY.name,
            DRIVE_SYNC_RESET_PENDING_KEY.name,
            DRIVE_SYNC_RESET_ACCOUNT_KEY.name,
            NOTIFICATION_PERMISSION_REQUESTED_KEY.name,
            LAST_ROUTE_KEY.name,
            BREAK_START_TIME_KEY.name,
            FIRST_STEPS_SCROLL_KEY.name,
            WORKOUT_SCROLL_KEY.name,
            ABACUS_SCROLL_KEY.name,
            YUPANA_SCROLL_KEY.name,
            ANOTHER_WAY_TO_COUNT_SCROLL_KEY.name,
            ROAD_TO_SOMEWHERE_SCROLL_KEY.name,
            WHERE_ARE_WE_FROM_SCROLL_KEY.name,
            MULTIPLICATION_TABLE_SCROLL_KEY.name,
            WHO_AM_I_SCROLL_KEY.name,
            MULTIPLICATION_OBJECT_KEY.name,
            // Taught once on this phone; never restored from Drive on another device.
            SEEN_UI_HINTS_KEY.name
        ) + HubScroll.entries.map { it.preferenceName }

        // Known preference names and their declared types. Used to reject imports that
        // try to store a value under a known name with the wrong type.
        private val INT_PREFERENCE_NAMES = setOf(
            BREAK_TIME_KEY.name, SCORE_KEY.name, STREAK_COUNT_KEY.name,
            REMINDER_HOUR_KEY.name, REMINDER_MINUTE_KEY.name,
            FIRST_STEPS_SCROLL_KEY.name, WORKOUT_SCROLL_KEY.name, ABACUS_SCROLL_KEY.name,
            YUPANA_SCROLL_KEY.name, ANOTHER_WAY_TO_COUNT_SCROLL_KEY.name,
            ROAD_TO_SOMEWHERE_SCROLL_KEY.name, WHERE_ARE_WE_FROM_SCROLL_KEY.name,
            MULTIPLICATION_TABLE_SCROLL_KEY.name, WHO_AM_I_SCROLL_KEY.name,
            UNIVERSE_EXPANSION_STEP_KEY.name, DRIVE_SYNC_RESET_VERSION_KEY.name,
            MULTIPLICATION_OBJECT_KEY.name
        ) + HubScroll.entries.map { it.preferenceName }
        private val LONG_PREFERENCE_NAMES = setOf(
            BREAK_START_TIME_KEY.name, DRIVE_SYNC_LAST_SYNC_KEY.name
        )
        private val BOOLEAN_PREFERENCE_NAMES = setOf(
            REMINDER_ENABLED_KEY.name, ONBOARDING_COMPLETED_KEY.name,
            WHO_AM_I_LESSONS_MIGRATED_KEY.name, YUPANA_LESSONS_MIGRATED_KEY.name,
            ABACUS_LESSONS_MIGRATED_KEY.name,
            DRIVE_SYNC_ENABLED_KEY.name, DRIVE_SYNC_RESET_PENDING_KEY.name,
            NOTIFICATION_PERMISSION_REQUESTED_KEY.name
        )
        private val STRING_PREFERENCE_NAMES = setOf(
            LANGUAGE_KEY.name, LAST_ROUTE_KEY.name, LAST_COMPLETED_DATE_KEY.name,
            SKIN_COLOR_KEY.name, QUIPU_PRACTICE_STATE_KEY.name, CALENDAR_KEY.name,
            DRIVE_SYNC_ACCOUNT_KEY.name, DRIVE_SYNC_LAST_ACCOUNT_KEY.name,
            DRIVE_SYNC_RESET_ACCOUNT_KEY.name,
            MULTIPLICATION_CUSTOM_IMAGE_KEY.name
        )
        private val STRING_SET_PREFERENCE_NAMES = setOf(
            COMPLETED_DATES_KEY.name, STREAK_DAYS_KEY.name, WORKOUT_SECTIONS_KEY.name,
            FIRST_STEPS_SECTIONS_KEY.name, WHO_AM_I_SECTIONS_KEY.name, ABACUS_SECTIONS_KEY.name,
            YUPANA_SECTIONS_KEY.name, I_AM_NOT_LIKE_YOU_SECTIONS_KEY.name,
            ROAD_TO_SOMEWHERE_SECTIONS_KEY.name, RETURNING_SECTIONS_KEY.name,
            MEASURING_SECTIONS_KEY.name, RUNNING_AND_GROWING_SECTIONS_KEY.name,
            WHERE_ARE_WE_FROM_SECTIONS_KEY.name, ANOTHER_WAY_TO_COUNT_SECTIONS_KEY.name,
            AROUND_THE_WORLD_SECTIONS_KEY.name, AROUND_THE_WORLD_ADDITION_SECTIONS_KEY.name,
            LONG_DIVISION_SECTIONS_KEY.name, MULTIPLICATION_TABLE_SECTIONS_KEY.name,
            SCIENTIFIC_METHOD_SECTIONS_KEY.name, LITERATURE_AND_FACTS_SECTIONS_KEY.name,
            FILLING_SPACES_SECTIONS_KEY.name,
            CLAIMED_LEVELS_KEY.name,
            SEEN_NEW_HUBS_KEY.name, AWARDED_SCREENS_KEY.name, ARRIVAL_AWARDED_SCREENS_KEY.name,
            SEEN_UI_HINTS_KEY.name
        )

        // User-facing settings that must not be overwritten by an older remote backup.
        private val USER_SETTING_KEYS = setOf(
            LANGUAGE_KEY.name, BREAK_TIME_KEY.name, SKIN_COLOR_KEY.name,
            REMINDER_ENABLED_KEY.name, REMINDER_HOUR_KEY.name, REMINDER_MINUTE_KEY.name,
            CALENDAR_KEY.name
        )

        private fun declaredPreferenceType(name: String): String? = when (name) {
            in INT_PREFERENCE_NAMES -> "int"
            in LONG_PREFERENCE_NAMES -> "long"
            in BOOLEAN_PREFERENCE_NAMES -> "boolean"
            in STRING_PREFERENCE_NAMES -> "string"
            in STRING_SET_PREFERENCE_NAMES -> "stringSet"
            else -> null
        }

        private fun isValidIsoDate(value: String): Boolean =
            runCatching { java.time.LocalDate.parse(value) }.isSuccess

        private fun preferenceValueKey(value: Any): String = when (value) {
            is Set<*> -> value.map { it.toString() }.sorted().joinToString(",")
            else -> value.toString()
        }
    }

    val onboardingCompleted: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[ONBOARDING_COMPLETED_KEY] ?: false
    }

    suspend fun setOnboardingCompleted() {
        context.dataStore.edit { preferences ->
            preferences[ONBOARDING_COMPLETED_KEY] = true
        }
    }

    /** Whether the app already asked for the notification permission on its own. */
    val notificationPermissionRequested: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[NOTIFICATION_PERMISSION_REQUESTED_KEY] ?: false
    }

    suspend fun setNotificationPermissionRequested() {
        context.dataStore.edit { preferences ->
            preferences[NOTIFICATION_PERMISSION_REQUESTED_KEY] = true
        }
    }

    suspend fun initDefaultLanguage() {
        val current = context.dataStore.data.first()[LANGUAGE_KEY]
        if (current == null) {
            context.dataStore.edit { preferences ->
                preferences[LANGUAGE_KEY] = detectDefaultLanguage()
            }
        }
        val currentCalendar = context.dataStore.data.first()[CALENDAR_KEY]
        if (currentCalendar == null) {
            context.dataStore.edit { preferences ->
                preferences[CALENDAR_KEY] = detectDefaultCalendar()
            }
        }
    }

    val language: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[LANGUAGE_KEY] ?: "en-US"
    }

    val breakTime: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[BREAK_TIME_KEY] ?: 15
    }

    suspend fun setLanguage(language: String) {
        if (language !in setOf("en-US", "pt-BR", "es-ES")) return
        context.dataStore.edit { preferences ->
            preferences[LANGUAGE_KEY] = language
        }
    }

    suspend fun setBreakTime(minutes: Int) {
        context.dataStore.edit { preferences ->
            preferences[BREAK_TIME_KEY] = minutes
        }
    }

    val breakStartTime: Flow<Long> = context.dataStore.data.map { preferences ->
        preferences[BREAK_START_TIME_KEY] ?: 0L
    }

    suspend fun setBreakStartTime(time: Long) {
        context.dataStore.edit { preferences ->
            preferences[BREAK_START_TIME_KEY] = time
        }
    }

    val skinColor: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[SKIN_COLOR_KEY] ?: "#A5672C"
    }

    suspend fun setSkinColor(color: String) {
        context.dataStore.edit { preferences ->
            preferences[SKIN_COLOR_KEY] = color
        }
    }

    val lastRoute: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[LAST_ROUTE_KEY] ?: "subjects"
    }

    suspend fun setLastRoute(route: String) {
        context.dataStore.edit { preferences ->
            preferences[LAST_ROUTE_KEY] = route
        }
    }

    val score: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[SCORE_KEY] ?: 0
    }

    suspend fun setScore(score: Int) {
        context.dataStore.edit { preferences ->
            preferences[SCORE_KEY] = score
        }
    }

    /**
     * The streak as it stands today: the stored count only changes when a lesson is
     * completed, so a selected day missed since then must already show the streak broken.
     *
     * The date is re-checked by [localDateTicks] as well, so the value also updates when
     * the local day changes (or the app resumes after midnight) without any preference
     * write.
     */
    val streakCount: Flow<Int> = context.dataStore.data
        .combine(localDateTicks()) { preferences, _ ->
            val stored = preferences[STREAK_COUNT_KEY] ?: 0
            if (hasMissedSelectedDay(preferences, java.time.LocalDate.now())) 0 else stored
        }
        .distinctUntilChanged()

    suspend fun setStreakCount(count: Int) {
        context.dataStore.edit { preferences ->
            preferences[STREAK_COUNT_KEY] = count
        }
    }

    val lastCompletedDate: Flow<String?> = context.dataStore.data.map { preferences ->
        preferences[LAST_COMPLETED_DATE_KEY]
    }

    suspend fun setLastCompletedDate(date: String) {
        context.dataStore.edit { preferences ->
            preferences[LAST_COMPLETED_DATE_KEY] = date
        }
    }

    val completedDates: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[COMPLETED_DATES_KEY] ?: emptySet()
    }

    suspend fun setCompletedDates(dates: Set<String>) {
        context.dataStore.edit { preferences ->
            preferences[COMPLETED_DATES_KEY] = dates
        }
    }

    val streakDays: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[STREAK_DAYS_KEY] ?: setOf("MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY")
    }

    suspend fun setStreakDays(days: Set<String>) {
        context.dataStore.edit { preferences ->
            preferences[STREAK_DAYS_KEY] = days
        }
    }

    val reminderEnabled: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[REMINDER_ENABLED_KEY] ?: true
    }

    suspend fun setReminderEnabled(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[REMINDER_ENABLED_KEY] = enabled
        }
    }

    val reminderHour: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[REMINDER_HOUR_KEY] ?: 18
    }

    suspend fun setReminderHour(hour: Int) {
        context.dataStore.edit { preferences ->
            preferences[REMINDER_HOUR_KEY] = hour
        }
    }

    val reminderMinute: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[REMINDER_MINUTE_KEY] ?: 0
    }

    suspend fun setReminderMinute(minute: Int) {
        context.dataStore.edit { preferences ->
            preferences[REMINDER_MINUTE_KEY] = minute
        }
    }

    val firstStepsScroll: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[FIRST_STEPS_SCROLL_KEY] ?: 0
    }

    suspend fun setFirstStepsScroll(value: Int) {
        context.dataStore.edit { preferences ->
            preferences[FIRST_STEPS_SCROLL_KEY] = value
        }
    }

    val workoutScroll: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[WORKOUT_SCROLL_KEY] ?: 0
    }

    suspend fun setWorkoutScroll(value: Int) {
        context.dataStore.edit { preferences ->
            preferences[WORKOUT_SCROLL_KEY] = value
        }
    }

    val abacusScroll: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[ABACUS_SCROLL_KEY] ?: 0
    }

    suspend fun setAbacusScroll(value: Int) {
        context.dataStore.edit { preferences ->
            preferences[ABACUS_SCROLL_KEY] = value
        }
    }

    val yupanaScroll: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[YUPANA_SCROLL_KEY] ?: 0
    }

    suspend fun setYupanaScroll(value: Int) {
        context.dataStore.edit { preferences ->
            preferences[YUPANA_SCROLL_KEY] = value
        }
    }

    val anotherWayToCountScroll: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[ANOTHER_WAY_TO_COUNT_SCROLL_KEY] ?: 0
    }

    suspend fun setAnotherWayToCountScroll(value: Int) {
        context.dataStore.edit { preferences ->
            preferences[ANOTHER_WAY_TO_COUNT_SCROLL_KEY] = value
        }
    }

    val roadToSomewhereScroll: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[ROAD_TO_SOMEWHERE_SCROLL_KEY] ?: 0
    }

    suspend fun setRoadToSomewhereScroll(value: Int) {
        context.dataStore.edit { preferences ->
            preferences[ROAD_TO_SOMEWHERE_SCROLL_KEY] = value
        }
    }

    val whereAreWeFromScroll: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[WHERE_ARE_WE_FROM_SCROLL_KEY] ?: 0
    }

    suspend fun setWhereAreWeFromScroll(value: Int) {
        context.dataStore.edit { preferences ->
            preferences[WHERE_ARE_WE_FROM_SCROLL_KEY] = value
        }
    }

    val multiplicationTableScroll: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[MULTIPLICATION_TABLE_SCROLL_KEY] ?: 0
    }

    suspend fun setMultiplicationTableScroll(value: Int) {
        context.dataStore.edit { preferences ->
            preferences[MULTIPLICATION_TABLE_SCROLL_KEY] = value
        }
    }

    fun hubScroll(hub: HubScroll): Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[intPreferencesKey(hub.preferenceName)] ?: 0
    }

    suspend fun setHubScroll(hub: HubScroll, value: Int) {
        val key = intPreferencesKey(hub.preferenceName)
        context.dataStore.edit { preferences ->
            if ((preferences[key] ?: 0) != value) preferences[key] = value
        }
    }

    val whoAmIScroll: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[WHO_AM_I_SCROLL_KEY] ?: 0
    }

    suspend fun setWhoAmIScroll(value: Int) {
        context.dataStore.edit { preferences ->
            preferences[WHO_AM_I_SCROLL_KEY] = value
        }
    }

    val universeExpansionStep: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[UNIVERSE_EXPANSION_STEP_KEY] ?: 0
    }

    suspend fun setUniverseExpansionStep(value: Int) {
        context.dataStore.edit { preferences ->
            preferences[UNIVERSE_EXPANSION_STEP_KEY] = value
        }
    }

    val quipuPracticeState: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[QUIPU_PRACTICE_STATE_KEY] ?: ""
    }

    suspend fun setQuipuPracticeState(value: String) {
        context.dataStore.edit { preferences ->
            preferences[QUIPU_PRACTICE_STATE_KEY] = value
        }
    }

    val completedWorkoutSections: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[WORKOUT_SECTIONS_KEY] ?: emptySet()
    }

    suspend fun markWorkoutSectionCompleted(section: String) {
        context.dataStore.edit { preferences ->
            preferences[WORKOUT_SECTIONS_KEY] = (preferences[WORKOUT_SECTIONS_KEY] ?: emptySet()) + section
        }
    }

    val completedFirstStepsSections: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[FIRST_STEPS_SECTIONS_KEY] ?: emptySet()
    }

    suspend fun markFirstStepsSectionCompleted(section: String) {
        context.dataStore.edit { preferences ->
            preferences[FIRST_STEPS_SECTIONS_KEY] = (preferences[FIRST_STEPS_SECTIONS_KEY] ?: emptySet()) + section
        }
    }

    val completedWhoAmISections: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[WHO_AM_I_SECTIONS_KEY] ?: emptySet()
    }

    suspend fun markWhoAmISectionCompleted(section: String) {
        context.dataStore.edit { preferences ->
            preferences[WHO_AM_I_SECTIONS_KEY] = (preferences[WHO_AM_I_SECTIONS_KEY] ?: emptySet()) + section
        }
    }

    suspend fun migrateMovedSelfAwarenessLessonsToWhoAmI() {
        val current = context.dataStore.data.first()
        if (current[WHO_AM_I_LESSONS_MIGRATED_KEY] == true) return
        val movedSections = setOf("i_dont_know", "learning_in_shells", "how_do_i_learn")
        val toCopy = movedSections intersect (current[FIRST_STEPS_SECTIONS_KEY] ?: emptySet())
        context.dataStore.edit { preferences ->
            if (toCopy.isNotEmpty()) {
                preferences[WHO_AM_I_SECTIONS_KEY] =
                    (preferences[WHO_AM_I_SECTIONS_KEY] ?: emptySet()) + toCopy
            }
            preferences[WHO_AM_I_LESSONS_MIGRATED_KEY] = true
        }
    }

    val completedAbacusSections: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[ABACUS_SECTIONS_KEY] ?: emptySet()
    }

    suspend fun markAbacusSectionCompleted(section: String) {
        context.dataStore.edit { preferences ->
            preferences[ABACUS_SECTIONS_KEY] = (preferences[ABACUS_SECTIONS_KEY] ?: emptySet()) + section
        }
    }

    val completedYupanaSections: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[YUPANA_SECTIONS_KEY] ?: emptySet()
    }

    suspend fun markYupanaSectionCompleted(section: String) {
        context.dataStore.edit { preferences ->
            preferences[YUPANA_SECTIONS_KEY] = (preferences[YUPANA_SECTIONS_KEY] ?: emptySet()) + section
        }
    }

    val completedIAmNotLikeYouSections: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[I_AM_NOT_LIKE_YOU_SECTIONS_KEY] ?: emptySet()
    }

    suspend fun markIAmNotLikeYouSectionCompleted(section: String) {
        context.dataStore.edit { preferences ->
            preferences[I_AM_NOT_LIKE_YOU_SECTIONS_KEY] = (preferences[I_AM_NOT_LIKE_YOU_SECTIONS_KEY] ?: emptySet()) + section
        }
    }

    val completedRoadToSomewhereSections: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[ROAD_TO_SOMEWHERE_SECTIONS_KEY] ?: emptySet()
    }

    suspend fun markRoadToSomewhereSectionCompleted(section: String) {
        context.dataStore.edit { preferences ->
            preferences[ROAD_TO_SOMEWHERE_SECTIONS_KEY] = (preferences[ROAD_TO_SOMEWHERE_SECTIONS_KEY] ?: emptySet()) + section
        }
    }

    val completedReturningSections: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[RETURNING_SECTIONS_KEY] ?: emptySet()
    }

    suspend fun markReturningSectionCompleted(section: String) {
        context.dataStore.edit { preferences ->
            preferences[RETURNING_SECTIONS_KEY] = (preferences[RETURNING_SECTIONS_KEY] ?: emptySet()) + section
        }
    }

    val completedMeasuringSections: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[MEASURING_SECTIONS_KEY] ?: emptySet()
    }

    suspend fun markMeasuringSectionCompleted(section: String) {
        context.dataStore.edit { preferences ->
            preferences[MEASURING_SECTIONS_KEY] = (preferences[MEASURING_SECTIONS_KEY] ?: emptySet()) + section
        }
    }

    val completedRunningAndGrowingSections: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[RUNNING_AND_GROWING_SECTIONS_KEY] ?: emptySet()
    }

    suspend fun markRunningAndGrowingSectionCompleted(section: String) {
        context.dataStore.edit { preferences ->
            preferences[RUNNING_AND_GROWING_SECTIONS_KEY] = (preferences[RUNNING_AND_GROWING_SECTIONS_KEY] ?: emptySet()) + section
        }
    }

    val completedWhereAreWeFromSections: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[WHERE_ARE_WE_FROM_SECTIONS_KEY] ?: emptySet()
    }

    suspend fun markWhereAreWeFromSectionCompleted(section: String) {
        context.dataStore.edit { preferences ->
            preferences[WHERE_ARE_WE_FROM_SECTIONS_KEY] = (preferences[WHERE_ARE_WE_FROM_SECTIONS_KEY] ?: emptySet()) + section
        }
    }

    val completedAnotherWayToCountSections: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[ANOTHER_WAY_TO_COUNT_SECTIONS_KEY] ?: emptySet()
    }

    suspend fun markAnotherWayToCountSectionCompleted(section: String) {
        context.dataStore.edit { preferences ->
            preferences[ANOTHER_WAY_TO_COUNT_SECTIONS_KEY] = (preferences[ANOTHER_WAY_TO_COUNT_SECTIONS_KEY] ?: emptySet()) + section
        }
    }

    val completedAroundTheWorldSections: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[AROUND_THE_WORLD_SECTIONS_KEY] ?: emptySet()
    }

    suspend fun markAroundTheWorldSectionCompleted(section: String) {
        context.dataStore.edit { preferences ->
            preferences[AROUND_THE_WORLD_SECTIONS_KEY] = (preferences[AROUND_THE_WORLD_SECTIONS_KEY] ?: emptySet()) + section
        }
    }

    val completedAroundTheWorldAdditionSections: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[AROUND_THE_WORLD_ADDITION_SECTIONS_KEY] ?: emptySet()
    }

    suspend fun markAroundTheWorldAdditionSectionCompleted(section: String) {
        context.dataStore.edit { preferences ->
            preferences[AROUND_THE_WORLD_ADDITION_SECTIONS_KEY] =
                (preferences[AROUND_THE_WORLD_ADDITION_SECTIONS_KEY] ?: emptySet()) + section
        }
    }

    val completedLongDivisionSections: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[LONG_DIVISION_SECTIONS_KEY] ?: emptySet()
    }

    suspend fun markLongDivisionSectionCompleted(section: String) {
        context.dataStore.edit { preferences ->
            preferences[LONG_DIVISION_SECTIONS_KEY] =
                (preferences[LONG_DIVISION_SECTIONS_KEY] ?: emptySet()) + section
        }
    }

    val completedMultiplicationTableSections: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[MULTIPLICATION_TABLE_SECTIONS_KEY] ?: emptySet()
    }

    suspend fun markMultiplicationTableSectionCompleted(section: String) {
        context.dataStore.edit { preferences ->
            preferences[MULTIPLICATION_TABLE_SECTIONS_KEY] =
                (preferences[MULTIPLICATION_TABLE_SECTIONS_KEY] ?: emptySet()) + section
        }
    }

    /** Classes completed inside the Scientific Method hub (Physics subject). */
    val completedScientificMethodSections: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[SCIENTIFIC_METHOD_SECTIONS_KEY] ?: emptySet()
    }

    suspend fun markScientificMethodSectionCompleted(section: String) {
        context.dataStore.edit { preferences ->
            preferences[SCIENTIFIC_METHOD_SECTIONS_KEY] =
                (preferences[SCIENTIFIC_METHOD_SECTIONS_KEY] ?: emptySet()) + section
        }
    }

    /**
     * Marks a Scientific Method class as completed and records the day's streak in one
     * edit, so both are written together (or neither is).
     */
    suspend fun completeScientificMethodSection(section: String) {
        context.dataStore.edit { preferences ->
            preferences[SCIENTIFIC_METHOD_SECTIONS_KEY] =
                (preferences[SCIENTIFIC_METHOD_SECTIONS_KEY] ?: emptySet()) + section
            applyLessonCompletionStreak(preferences)
        }
    }

    /** Classes completed inside the Literature and Facts hub (Human History subject). */
    val completedLiteratureAndFactsSections: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[LITERATURE_AND_FACTS_SECTIONS_KEY] ?: emptySet()
    }

    suspend fun markLiteratureAndFactsSectionCompleted(section: String) {
        context.dataStore.edit { preferences ->
            preferences[LITERATURE_AND_FACTS_SECTIONS_KEY] =
                (preferences[LITERATURE_AND_FACTS_SECTIONS_KEY] ?: emptySet()) + section
        }
    }

    /**
     * Marks a Literature and Facts class as completed and records the day's streak in one
     * edit, so both are written together (or neither is).
     */
    suspend fun completeLiteratureAndFactsSection(section: String) {
        context.dataStore.edit { preferences ->
            preferences[LITERATURE_AND_FACTS_SECTIONS_KEY] =
                (preferences[LITERATURE_AND_FACTS_SECTIONS_KEY] ?: emptySet()) + section
            applyLessonCompletionStreak(preferences)
        }
    }

    /** Classes completed inside the Filling Spaces hub (The Language Is Continuous subject). */
    val completedFillingSpacesSections: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[FILLING_SPACES_SECTIONS_KEY] ?: emptySet()
    }

    /**
     * Marks a class of the Filling Spaces hub as completed and records the day's streak in
     * one edit, so both are written together (or neither is).
     */
    suspend fun completeFillingSpacesSection(section: String) {
        context.dataStore.edit { preferences ->
            preferences[FILLING_SPACES_SECTIONS_KEY] =
                (preferences[FILLING_SPACES_SECTIONS_KEY] ?: emptySet()) + section
            applyLessonCompletionStreak(preferences)
        }
    }

    suspend fun migrateMovedYupanaLessonsToAnotherWayToCount() {
        val current = context.dataStore.data.first()
        if (current[YUPANA_LESSONS_MIGRATED_KEY] == true) return
        val movedSections = setOf("hands_on_yupana", "large_numbers", "quipu_on_the_yupana")
        val toCopy = movedSections intersect (current[YUPANA_SECTIONS_KEY] ?: emptySet())
        context.dataStore.edit { preferences ->
            if (toCopy.isNotEmpty()) {
                preferences[ANOTHER_WAY_TO_COUNT_SECTIONS_KEY] =
                    (preferences[ANOTHER_WAY_TO_COUNT_SECTIONS_KEY] ?: emptySet()) + toCopy
            }
            preferences[YUPANA_LESSONS_MIGRATED_KEY] = true
        }
    }

    /**
     * The abacus writing and history lessons live in the Another Way to Count hub, so their
     * completion is recorded there; copy completions recorded by older versions.
     */
    suspend fun migrateMovedAbacusLessonsToAnotherWayToCount() {
        val current = context.dataStore.data.first()
        if (current[ABACUS_LESSONS_MIGRATED_KEY] == true) return
        val toCopy = ABACUS_SECTIONS_MOVED_TO_ANOTHER_WAY_TO_COUNT intersect
            (current[ABACUS_SECTIONS_KEY] ?: emptySet())
        context.dataStore.edit { preferences ->
            if (toCopy.isNotEmpty()) {
                preferences[ANOTHER_WAY_TO_COUNT_SECTIONS_KEY] =
                    (preferences[ANOTHER_WAY_TO_COUNT_SECTIONS_KEY] ?: emptySet()) + toCopy
            }
            preferences[ABACUS_LESSONS_MIGRATED_KEY] = true
        }
    }

    val awardedScreens: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[AWARDED_SCREENS_KEY] ?: emptySet()
    }

    suspend fun markScreenAwarded(screenId: String) {
        context.dataStore.edit { preferences ->
            preferences[AWARDED_SCREENS_KEY] = (preferences[AWARDED_SCREENS_KEY] ?: emptySet()) + screenId
        }
    }

    val arrivalAwardedScreens: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[ARRIVAL_AWARDED_SCREENS_KEY] ?: emptySet()
    }

    suspend fun markArrivalAwarded(screenId: String) {
        context.dataStore.edit { preferences ->
            preferences[ARRIVAL_AWARDED_SCREENS_KEY] = (preferences[ARRIVAL_AWARDED_SCREENS_KEY] ?: emptySet()) + screenId
        }
    }

    val calendar: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[CALENDAR_KEY] ?: "gregorian"
    }

    suspend fun setCalendar(calendar: String) {
        if (com.historytracers.app.calendar.CalendarType.entries.none { it.id == calendar }) return
        context.dataStore.edit { preferences ->
            preferences[CALENDAR_KEY] = calendar
        }
    }

    suspend fun recordLessonCompletion() {
        context.dataStore.edit { prefs ->
            applyLessonCompletionStreak(prefs)
        }
    }

    /** True when a selected streak day between the last completion and [today] was skipped. */
    private fun hasMissedSelectedDay(prefs: Preferences, today: java.time.LocalDate): Boolean {
        val lastDate = prefs[LAST_COMPLETED_DATE_KEY]?.let {
            runCatching { java.time.LocalDate.parse(it) }.getOrNull()
        } ?: return false
        val selectedDays = prefs[STREAK_DAYS_KEY] ?: setOf("MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY")
        val completedDates = prefs[COMPLETED_DATES_KEY] ?: emptySet()
        var checkDate = lastDate.plusDays(1)
        while (checkDate.isBefore(today)) {
            if (checkDate.dayOfWeek.name in selectedDays && checkDate.toString() !in completedDates) {
                return true
            }
            checkDate = checkDate.plusDays(1)
        }
        return false
    }

    private fun applyLessonCompletionStreak(prefs: MutablePreferences) {
        val today = java.time.LocalDate.now()
        val todayStr = today.toString()
        val currentDates = prefs[COMPLETED_DATES_KEY] ?: emptySet()
        if (todayStr in currentDates) return
        val currentStreak = prefs[STREAK_COUNT_KEY] ?: 0
        val missedSelectedDay = hasMissedSelectedDay(prefs, today)
        prefs[STREAK_COUNT_KEY] = if (missedSelectedDay) 1 else currentStreak + 1
        prefs[LAST_COMPLETED_DATE_KEY] = todayStr
        prefs[COMPLETED_DATES_KEY] = currentDates + todayStr
    }

    val claimedLevels: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[CLAIMED_LEVELS_KEY] ?: emptySet()
    }

    suspend fun markLevelClaimed(levelId: String) {
        context.dataStore.edit { preferences ->
            preferences[CLAIMED_LEVELS_KEY] = (preferences[CLAIMED_LEVELS_KEY] ?: emptySet()) + levelId
        }
    }

    /**
     * Claims a level flag and awards its bonus atomically: the bonus is added to
     * the score stored in the same edit block, so a score that changed since the
     * caller took its snapshot is never overwritten by a stale total. When
     * [recordCompletion] is true, the lesson-completion streak is written in the
     * same edit so the score and streak commit or fail together. Returns the
     * committed score, or null when the level had already been claimed.
     */
    suspend fun claimLevel(levelId: String, bonus: Int, recordCompletion: Boolean = false): Int? {
        var committed: Int? = null
        context.dataStore.edit { preferences ->
            val levelClaims = preferences[CLAIMED_LEVELS_KEY] ?: emptySet()
            if (levelId in levelClaims) return@edit
            val total = (preferences[SCORE_KEY] ?: 0) + bonus
            preferences[CLAIMED_LEVELS_KEY] = levelClaims + levelId
            preferences[SCORE_KEY] = total
            if (recordCompletion) {
                applyLessonCompletionStreak(preferences)
            }
            committed = total
        }
        return committed
    }

    suspend fun claimReturningLevel(bonus: Int, requiredSections: List<String>): Int? {
        var total: Int? = null
        context.dataStore.edit { preferences ->
            val completed = preferences[RETURNING_SECTIONS_KEY] ?: emptySet()
            if (!requiredSections.all { it in completed }) return@edit
            val levelClaims = preferences[CLAIMED_LEVELS_KEY] ?: emptySet()
            if ("returning" in levelClaims) return@edit
            val newTotal = (preferences[SCORE_KEY] ?: 0) + bonus
            preferences[CLAIMED_LEVELS_KEY] = levelClaims + "returning"
            preferences[SCORE_KEY] = newTotal
            applyLessonCompletionStreak(preferences)
            total = newTotal
        }
        return total
    }

    /**
     * Claims the Where Are We From level only when every required section is
     * completed inside the same DataStore edit, so a claim cannot be written
     * from a stale completion snapshot. Returns true when the level is claimed,
     * including when it had already been claimed, and false while sections are
     * still missing.
     */
    suspend fun claimWhereAreWeFromLevel(requiredSections: List<String>): Boolean {
        var claimed = false
        context.dataStore.edit { preferences ->
            val levelClaims = preferences[CLAIMED_LEVELS_KEY] ?: emptySet()
            if ("where_are_we_from" in levelClaims) {
                claimed = true
                return@edit
            }
            val completed = preferences[WHERE_ARE_WE_FROM_SECTIONS_KEY] ?: emptySet()
            if (!requiredSections.all { it in completed }) return@edit
            preferences[CLAIMED_LEVELS_KEY] = levelClaims + "where_are_we_from"
            claimed = true
        }
        return claimed
    }

    val seenNewHubs: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[SEEN_NEW_HUBS_KEY] ?: emptySet()
    }

    suspend fun markNewHubSeen(hubId: String) {
        context.dataStore.edit { preferences ->
            preferences[SEEN_NEW_HUBS_KEY] = (preferences[SEEN_NEW_HUBS_KEY] ?: emptySet()) + hubId
        }
    }

    /**
     * Object selected in the multiplication table visualizers (index into the
     * shared object list). Persisted so the choice follows the user across
     * screens and app restarts, mirroring the web version's
     * `ht_multiplication_object` preference.
     */
    val multiplicationObject: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[MULTIPLICATION_OBJECT_KEY] ?: 0
    }

    suspend fun setMultiplicationObject(objectIndex: Int) {
        context.dataStore.edit { preferences ->
            preferences[MULTIPLICATION_OBJECT_KEY] = objectIndex
        }
    }

    /**
     * Absolute path of the custom image the user cropped for the multiplication
     * tables, or an empty string when no custom image was saved yet.
     */
    val multiplicationCustomImage: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[MULTIPLICATION_CUSTOM_IMAGE_KEY] ?: ""
    }

    suspend fun setMultiplicationCustomImage(path: String) {
        context.dataStore.edit { preferences ->
            preferences[MULTIPLICATION_CUSTOM_IMAGE_KEY] = path
        }
    }

    /**
     * Moves the account-linked Drive metadata from the shared progress file into the
     * dedicated file that Android backup skips. Safe to call on every launch: it does
     * nothing once the dedicated file holds the link.
     */
    suspend fun migrateDriveLinkPreferences() {
        migrateDriveLinkStoreToNoBackup()
        val legacy = context.dataStore.data.first()
        val legacyKeys = listOf(
            DRIVE_SYNC_ENABLED_KEY,
            DRIVE_SYNC_ACCOUNT_KEY,
            DRIVE_SYNC_LAST_SYNC_KEY,
            DRIVE_SYNC_RESET_PENDING_KEY,
            DRIVE_SYNC_RESET_ACCOUNT_KEY
        )
        if (legacyKeys.none { legacy.contains(it) }) return

        val current = context.driveLinkDataStore.data.first()
        val alreadyMigrated =
            current.contains(DRIVE_SYNC_ENABLED_KEY) || current.contains(DRIVE_SYNC_ACCOUNT_KEY)
        if (!alreadyMigrated) {
            val legacyAccount = legacy[DRIVE_SYNC_ACCOUNT_KEY] ?: ""
            context.driveLinkDataStore.edit { target ->
                legacy[DRIVE_SYNC_ENABLED_KEY]?.let { target[DRIVE_SYNC_ENABLED_KEY] = it }
                if (legacyAccount.isNotBlank()) {
                    target[DRIVE_SYNC_ACCOUNT_KEY] = legacyAccount
                    if (target[DRIVE_SYNC_LAST_ACCOUNT_KEY].isNullOrBlank()) {
                        target[DRIVE_SYNC_LAST_ACCOUNT_KEY] = legacyAccount
                    }
                }
                legacy[DRIVE_SYNC_LAST_SYNC_KEY]?.let { target[DRIVE_SYNC_LAST_SYNC_KEY] = it }
                legacy[DRIVE_SYNC_RESET_PENDING_KEY]?.let { target[DRIVE_SYNC_RESET_PENDING_KEY] = it }
                legacy[DRIVE_SYNC_RESET_ACCOUNT_KEY]?.let { target[DRIVE_SYNC_RESET_ACCOUNT_KEY] = it }
            }
        }
        // Never leave the account email in the file that Android backs up.
        context.dataStore.edit { preferences ->
            legacyKeys.forEach { preferences.remove(it) }
        }
    }

    /**
     * Moves an existing drive_link store from the backed-up files/datastore directory into
     * no_backup/datastore. The old file is read through a throwaway store so every key
     * (and value type) is preserved, and it is deleted afterwards, leaving no account data
     * in a location that adb backup, cloud backup or device transfer can read.
     *
     * The values and [DRIVE_LINK_MIGRATED_KEY] are written by a single edit, so a run that
     * repeats (previous delete failed, crash after copying) never copies stale legacy
     * values over the ones the app has been using since the migration.
     */
    private suspend fun migrateDriveLinkStoreToNoBackup() {
        val legacyFile = legacyDriveLinkStoreFile(context)
        if (!legacyFile.exists()) return
        val alreadyCopied = context.driveLinkDataStore.data.first()[DRIVE_LINK_MIGRATED_KEY] == true
        if (!alreadyCopied) {
            runCatching {
                val legacyStore = PreferenceDataStoreFactory.create(
                    corruptionHandler = ReplaceFileCorruptionHandler { emptyPreferences() },
                    produceFile = { legacyFile }
                )
                val legacyValues = legacyStore.data.first()
                context.driveLinkDataStore.edit { current ->
                    current += legacyValues.toMutablePreferences()
                    current[DRIVE_LINK_MIGRATED_KEY] = true
                }
            }.onFailure { return }
        }
        // Retried on every launch until the backed-up copy is gone, even when the copy
        // above is skipped.
        legacyFile.delete()
    }

    /** Result of the neutral age screen that must precede Google authorization. */
    val driveSyncAgeStatus: Flow<DriveSyncAgeStatus> = context.driveLinkDataStore.data.map { preferences ->
        when (preferences[DRIVE_SYNC_AGE_ALLOWED_KEY]) {
            true -> DriveSyncAgeStatus.ALLOWED
            false -> DriveSyncAgeStatus.RESTRICTED
            null -> DriveSyncAgeStatus.UNKNOWN
        }
    }

    /**
     * Records the answer of the neutral age screen. Only the outcome is stored, never the
     * date. Below [DRIVE_SYNC_MIN_AGE] only Drive Sync is unavailable; the rest of the app
     * is never restricted.
     *
     * A restricted answer cannot be changed for [DRIVE_SYNC_AGE_LOCK_MS]: until then a new
     * answer is ignored, so nobody can unlock Google authorization by trying another date
     * right after being refused. Afterwards a typing mistake can be corrected in Settings,
     * without losing any progress.
     * It also unlinks the Google account and forgets its email in the same write, so no
     * restart or screen exit can leave it linked.
     *
     * Call it through [DriveSyncManager.recordBirthDate], which serializes it with syncs.
     *
     * @return true when Google authorization may be offered.
     */
    suspend fun recordDriveSyncBirthDate(birthDate: LocalDate): Boolean {
        val oldEnough = Period.between(birthDate, LocalDate.now()).years >= DRIVE_SYNC_MIN_AGE
        var allowed = false
        context.driveLinkDataStore.edit { preferences ->
            val now = System.currentTimeMillis()
            if (preferences[DRIVE_SYNC_AGE_ALLOWED_KEY] == false) {
                val restrictedAt = preferences[DRIVE_SYNC_AGE_RESTRICTED_AT_KEY] ?: now
                if (now < restrictedAt + DRIVE_SYNC_AGE_LOCK_MS) return@edit
            }
            allowed = oldEnough
            preferences[DRIVE_SYNC_AGE_ALLOWED_KEY] = allowed
            if (allowed) {
                preferences.remove(DRIVE_SYNC_AGE_RESTRICTED_AT_KEY)
            } else {
                preferences[DRIVE_SYNC_AGE_RESTRICTED_AT_KEY] = now
                preferences[DRIVE_SYNC_ENABLED_KEY] = false
                preferences[DRIVE_SYNC_ACCOUNT_KEY] = ""
                preferences[DRIVE_SYNC_LAST_SYNC_KEY] = 0L
                preferences.remove(DRIVE_SYNC_LAST_ACCOUNT_KEY)
                preferences.remove(DRIVE_SYNC_RESET_ACCOUNT_KEY)
                preferences.remove(DRIVE_SYNC_UPLOADED_REVISION_KEY)
            }
        }
        return allowed
    }

    /** Time from which a restricted answer can be changed, or null when none is recorded. */
    val driveSyncAgeLockedUntil: Flow<Long?> = context.driveLinkDataStore.data.map { preferences ->
        preferences[DRIVE_SYNC_AGE_RESTRICTED_AT_KEY]?.let { it + DRIVE_SYNC_AGE_LOCK_MS }
    }

    /**
     * Starts the lock now for a restricted answer that has no time (given in an older
     * version) or one in the future (the device clock was moved back), so the wait is
     * never longer than [DRIVE_SYNC_AGE_LOCK_MS].
     */
    suspend fun repairDriveSyncAgeLock() {
        context.driveLinkDataStore.edit { preferences ->
            if (preferences[DRIVE_SYNC_AGE_ALLOWED_KEY] != false) return@edit
            val now = System.currentTimeMillis()
            val restrictedAt = preferences[DRIVE_SYNC_AGE_RESTRICTED_AT_KEY]
            if (restrictedAt == null || restrictedAt > now) {
                preferences[DRIVE_SYNC_AGE_RESTRICTED_AT_KEY] = now
            }
        }
    }

    val driveSyncEnabled: Flow<Boolean> = context.driveLinkDataStore.data.map { preferences ->
        preferences[DRIVE_SYNC_ENABLED_KEY] ?: false
    }

    suspend fun setDriveSyncEnabled(enabled: Boolean) {
        context.driveLinkDataStore.edit { preferences ->
            preferences[DRIVE_SYNC_ENABLED_KEY] = enabled
        }
    }

    val driveSyncAccount: Flow<String> = context.driveLinkDataStore.data.map { preferences ->
        preferences[DRIVE_SYNC_ACCOUNT_KEY] ?: ""
    }

    suspend fun setDriveSyncAccount(email: String) {
        context.driveLinkDataStore.edit { preferences ->
            preferences[DRIVE_SYNC_ACCOUNT_KEY] = email
        }
    }

    /**
     * Account that last synchronized with this device. Unlike [driveSyncAccount] it is
     * kept after disconnecting, so connecting a different account can ask the user
     * before this device's progress is merged into it.
     */
    val driveSyncLastAccount: Flow<String> = context.driveLinkDataStore.data.map { preferences ->
        preferences[DRIVE_SYNC_LAST_ACCOUNT_KEY] ?: ""
    }

    suspend fun setDriveSyncLastAccount(email: String) {
        context.driveLinkDataStore.edit { preferences ->
            preferences[DRIVE_SYNC_LAST_ACCOUNT_KEY] = email
        }
    }

    val driveSyncLastSync: Flow<Long> = context.driveLinkDataStore.data.map { preferences ->
        preferences[DRIVE_SYNC_LAST_SYNC_KEY] ?: 0L
    }

    suspend fun setDriveSyncLastSync(timestamp: Long) {
        context.driveLinkDataStore.edit { preferences ->
            preferences[DRIVE_SYNC_LAST_SYNC_KEY] = timestamp
        }
    }

    /**
     * [syncRevision] of the state last uploaded to Drive, or null when unknown. Shared by
     * every sync path, so a queued background upload can skip a revision already uploaded.
     */
    val driveSyncUploadedRevision: Flow<Int?> = context.driveLinkDataStore.data.map { preferences ->
        preferences[DRIVE_SYNC_UPLOADED_REVISION_KEY]
    }

    suspend fun setDriveSyncUploadedRevision(revision: Int?) {
        context.driveLinkDataStore.edit { preferences ->
            if (revision == null) {
                preferences.remove(DRIVE_SYNC_UPLOADED_REVISION_KEY)
            } else {
                preferences[DRIVE_SYNC_UPLOADED_REVISION_KEY] = revision
            }
        }
    }

    /**
     * True after "Reset Classes" until the cleared state has been uploaded, so the next
     * sync overwrites the remote backup instead of merging old progress back in.
     */
    val driveSyncResetPending: Flow<Boolean> = context.driveLinkDataStore.data.map { preferences ->
        preferences[DRIVE_SYNC_RESET_PENDING_KEY] ?: false
    }

    suspend fun setDriveSyncResetPending(pending: Boolean) {
        context.driveLinkDataStore.edit { preferences ->
            preferences[DRIVE_SYNC_RESET_PENDING_KEY] = pending
        }
    }

    /** Account the pending reset belongs to (blank when the reset happened before connecting). */
    val driveSyncResetAccount: Flow<String> = context.driveLinkDataStore.data.map { preferences ->
        preferences[DRIVE_SYNC_RESET_ACCOUNT_KEY] ?: ""
    }

    suspend fun setDriveSyncResetAccount(email: String) {
        context.driveLinkDataStore.edit { preferences ->
            preferences[DRIVE_SYNC_RESET_ACCOUNT_KEY] = email
        }
    }

    /**
     * Reset epoch, incremented on every reset. It is part of the backup so another
     * device can detect the reset and clear its stale local progress before merging.
     * It also prevents an upload from clearing a newer reset that happened during it.
     */
    val driveSyncResetVersion: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[DRIVE_SYNC_RESET_VERSION_KEY] ?: 0
    }

    suspend fun setDriveSyncResetVersion(version: Int) {
        context.dataStore.edit { preferences ->
            preferences[DRIVE_SYNC_RESET_VERSION_KEY] = version
        }
    }

    /**
     * Stable revision of the synced preference state. It changes whenever anything that
     * belongs to the Drive backup changes (score, streak, sections, settings, ...), so
     * automatic Sync can react to more than just score updates.
     */
    val syncRevision: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences.asMap().entries
            .asSequence()
            .filterNot { (key, _) -> key.name in DRIVE_SYNC_LOCAL_ONLY_KEYS }
            .sortedBy { (key, _) -> key.name }
            .joinToString("|") { (key, value) -> "${key.name}=${preferenceValueKey(value)}" }
            .hashCode()
    }

    /**
     * Serializes every synced preference (score, streak, completed sections, settings, ...)
     * into a JSON document suitable for storing in the user's own Google Drive.
     */
    suspend fun exportBackupJson(resetVersionOverride: Int? = null): String {
        val snapshot = context.dataStore.data.first()
        val values = JsonObject()
        snapshot.asMap().forEach { (key, value) ->
            if (key.name in DRIVE_SYNC_LOCAL_ONLY_KEYS) return@forEach
            if (resetVersionOverride != null && key.name == DRIVE_SYNC_RESET_VERSION_KEY.name) {
                values.add(key.name, encodePreferenceValue(resetVersionOverride))
                return@forEach
            }
            values.add(key.name, encodePreferenceValue(value))
        }
        val backup = JsonObject().apply {
            addProperty("schema", BACKUP_SCHEMA_VERSION)
            addProperty("exportedAt", System.currentTimeMillis())
            add("values", values)
        }
        return BACKUP_GSON.toJson(backup)
    }

    /**
     * Merges a backup produced by [exportBackupJson] into the local preferences.
     * Progress is only ever increased: progress sets are unioned, the score keeps the
     * larger value, and the streak count follows the most recent completion date.
     * Invalid values (including dates and known names with the wrong type) are skipped.
     *
     * @return true when the document was a valid backup and was applied.
     */
    /** Reset version stored in a Drive backup, or null when absent or malformed. */
    fun backupResetVersion(json: String): Int? = runCatching {
        JsonParser.parseString(json).asJsonObject
            .getAsJsonObject("values")
            ?.get(DRIVE_SYNC_RESET_VERSION_KEY.name)
            ?.takeIf { it.isJsonObject }
            ?.asJsonObject
            ?.takeIf { it.get("type")?.takeIf { type -> type.isJsonPrimitive }?.asString == "int" }
            ?.get("value")
            ?.asInt
    }.getOrNull()

    /**
     * @param keepLocalProgress never clear local progress because of a higher backup reset
     * version; used when the user keeps the backup over a reset made before connecting.
     */
    suspend fun mergeBackupJson(json: String, keepLocalProgress: Boolean = false): Boolean {
        val root = runCatching { JsonParser.parseString(json).asJsonObject }.getOrNull()
            ?: return false
        val schemaElement = root.get("schema") ?: return false
        if (!schemaElement.isJsonPrimitive) return false
        val schema = runCatching { schemaElement.asInt }.getOrNull() ?: return false
        if (schema > BACKUP_SCHEMA_VERSION) return false
        val valuesElement = root.get("values") ?: return false
        if (!valuesElement.isJsonObject) return false
        val values = valuesElement.asJsonObject

        val importedLastDate = values.get(LAST_COMPLETED_DATE_KEY.name)
            ?.takeIf { it.isJsonObject }
            ?.asJsonObject
            ?.takeIf { it.get("type")?.takeIf { type -> type.isJsonPrimitive }?.asString == "string" }
            ?.get("value")
            ?.takeIf { it.isJsonPrimitive }
            ?.let { runCatching { it.asString }.getOrNull() }
            ?.takeIf { isValidIsoDate(it) }
        val localSnapshot = context.dataStore.data.first()
        val localLastDate = localSnapshot[LAST_COMPLETED_DATE_KEY]?.takeIf { isValidIsoDate(it) }
        val localResetEpoch = localSnapshot[DRIVE_SYNC_RESET_VERSION_KEY] ?: 0
        val importedResetEpoch = values.get(DRIVE_SYNC_RESET_VERSION_KEY.name)
            ?.takeIf { it.isJsonObject }
            ?.asJsonObject
            ?.takeIf { it.get("type")?.takeIf { type -> type.isJsonPrimitive }?.asString == "int" }
            ?.get("value")
            ?.takeIf { it.isJsonPrimitive }
            ?.let { runCatching { it.asInt }.getOrNull() }
        val resetFromRemote = !keepLocalProgress &&
            importedResetEpoch != null && importedResetEpoch > localResetEpoch
        val exportedAt = root.get("exportedAt")
            ?.takeIf { it.isJsonPrimitive }
            ?.let { runCatching { it.asLong }.getOrNull() }
            ?: 0L
        val lastSync = context.driveLinkDataStore.data.first()[DRIVE_SYNC_LAST_SYNC_KEY] ?: 0L
        val importSettings = lastSync == 0L || exportedAt > lastSync

        context.dataStore.edit { preferences ->
            if (resetFromRemote) {
                // Another device reset the classes: discard this device's stale progress
                // before applying the rest of the backup.
                clearProgress(preferences)
                preferences[DRIVE_SYNC_RESET_VERSION_KEY] = importedResetEpoch
            }
            values.entrySet().forEach { (name, element) ->
                if (name == DRIVE_SYNC_RESET_VERSION_KEY.name) return@forEach
                if (name in DRIVE_SYNC_LOCAL_ONLY_KEYS) return@forEach
                if (!element.isJsonObject) return@forEach
                // Ignore a single malformed entry instead of discarding the whole backup.
                runCatching {
                    applyBackupValue(
                        preferences = preferences,
                        name = name,
                        element = element.asJsonObject,
                        localLastDate = localLastDate,
                        importedLastDate = importedLastDate,
                        importSettings = importSettings
                    )
                }
            }
            // Backups made by older versions keep the abacus writing/history lessons in
            // abacus_sections; this hub records them nowadays. Mirror them on every merge
            // instead of relying only on the one-time migration flag.
            val movedAbacusSections = (preferences[ABACUS_SECTIONS_KEY] ?: emptySet())
                .intersect(ABACUS_SECTIONS_MOVED_TO_ANOTHER_WAY_TO_COUNT)
            if (movedAbacusSections.isNotEmpty()) {
                preferences[ANOTHER_WAY_TO_COUNT_SECTIONS_KEY] =
                    (preferences[ANOTHER_WAY_TO_COUNT_SECTIONS_KEY] ?: emptySet()) +
                        movedAbacusSections
            }
        }
        return true
    }

    private fun encodePreferenceValue(value: Any): JsonObject = JsonObject().apply {
        when (value) {
            is Int -> {
                addProperty("type", "int")
                addProperty("value", value)
            }
            is Long -> {
                addProperty("type", "long")
                addProperty("value", value)
            }
            is Float -> {
                addProperty("type", "float")
                addProperty("value", value)
            }
            is Double -> {
                addProperty("type", "double")
                addProperty("value", value)
            }
            is Boolean -> {
                addProperty("type", "boolean")
                addProperty("value", value)
            }
            is String -> {
                addProperty("type", "string")
                addProperty("value", value)
            }
            is Set<*> -> {
                addProperty("type", "stringSet")
                add("value", JsonArray().apply { value.forEach { add(it?.toString() ?: "") } })
            }
            else -> {
                addProperty("type", "string")
                addProperty("value", value.toString())
            }
        }
    }

    private fun applyBackupValue(
        preferences: MutablePreferences,
        name: String,
        element: JsonObject,
        localLastDate: String?,
        importedLastDate: String?,
        importSettings: Boolean
    ) {
        val type = element.get("type")?.takeIf { it.isJsonPrimitive }?.asString ?: return
        val expectedType = declaredPreferenceType(name)
        if (expectedType != null && expectedType != type) return
        val rawValue = element.get("value") ?: return

        when (type) {
            "int" -> {
                val imported = runCatching { rawValue.asInt }.getOrNull() ?: return
                val key = intPreferencesKey(name)
                if (!importSettings && name in USER_SETTING_KEYS && preferences[key] != null) return
                when (name) {
                    SCORE_KEY.name -> {
                        preferences[key] = maxOf(preferences[key] ?: 0, imported)
                    }
                    STREAK_COUNT_KEY.name -> {
                        val localCount = preferences[key] ?: 0
                        val storedDate = preferences[LAST_COMPLETED_DATE_KEY]
                            ?.takeIf { isValidIsoDate(it) }
                        val bestLocalDate = when {
                            localLastDate == null -> storedDate
                            storedDate == null -> localLastDate
                            storedDate > localLastDate -> storedDate
                            else -> localLastDate
                        }
                        preferences[key] = when {
                            importedLastDate == null -> localCount
                            bestLocalDate == null -> imported
                            importedLastDate > bestLocalDate -> imported
                            bestLocalDate > importedLastDate -> localCount
                            else -> maxOf(localCount, imported)
                        }
                    }
                    else -> preferences[key] = imported
                }
            }
            "long" -> {
                val key = longPreferencesKey(name)
                preferences[key] = runCatching { rawValue.asLong }.getOrNull() ?: return
            }
            "float" -> {
                val key = floatPreferencesKey(name)
                preferences[key] = runCatching { rawValue.asFloat }.getOrNull() ?: return
            }
            "double" -> {
                val key = doublePreferencesKey(name)
                preferences[key] = runCatching { rawValue.asDouble }.getOrNull() ?: return
            }
            "boolean" -> {
                val key = booleanPreferencesKey(name)
                if (!importSettings && name in USER_SETTING_KEYS && preferences[key] != null) return
                preferences[key] = runCatching { rawValue.asBoolean }.getOrNull() ?: return
            }
            "string" -> {
                val key = stringPreferencesKey(name)
                if (!importSettings && name in USER_SETTING_KEYS && preferences[key] != null) return
                val imported = runCatching { rawValue.asString }.getOrNull() ?: return
                if (name == LAST_COMPLETED_DATE_KEY.name) {
                    if (!isValidIsoDate(imported)) return
                    val current = preferences[key]?.takeIf { isValidIsoDate(it) }
                    preferences[key] = when {
                        current == null -> imported
                        imported > current -> imported
                        else -> current
                    }
                } else {
                    preferences[key] = imported
                }
            }
            "stringSet" -> {
                val key = stringSetPreferencesKey(name)
                val imported = runCatching {
                    rawValue.asJsonArray.map { it.asString }.toSet()
                }.getOrNull() ?: return
                preferences[key] = if (name == STREAK_DAYS_KEY.name) {
                    imported
                } else {
                    (preferences[key] ?: emptySet()) + imported
                }
            }
        }
    }

    private fun clearProgress(preferences: MutablePreferences) {
        preferences[FIRST_STEPS_SECTIONS_KEY] = emptySet()
        preferences[WHO_AM_I_SECTIONS_KEY] = emptySet()
        preferences[I_AM_NOT_LIKE_YOU_SECTIONS_KEY] = emptySet()
        preferences[WORKOUT_SECTIONS_KEY] = emptySet()
        preferences[ABACUS_SECTIONS_KEY] = emptySet()
        preferences[YUPANA_SECTIONS_KEY] = emptySet()
        preferences[ROAD_TO_SOMEWHERE_SECTIONS_KEY] = emptySet()
        preferences[RETURNING_SECTIONS_KEY] = emptySet()
        preferences[MEASURING_SECTIONS_KEY] = emptySet()
        preferences[RUNNING_AND_GROWING_SECTIONS_KEY] = emptySet()
        preferences[WHERE_ARE_WE_FROM_SECTIONS_KEY] = emptySet()
        preferences[ANOTHER_WAY_TO_COUNT_SECTIONS_KEY] = emptySet()
        preferences[AROUND_THE_WORLD_SECTIONS_KEY] = emptySet()
        preferences[AROUND_THE_WORLD_ADDITION_SECTIONS_KEY] = emptySet()
        preferences[LONG_DIVISION_SECTIONS_KEY] = emptySet()
        preferences[MULTIPLICATION_TABLE_SECTIONS_KEY] = emptySet()
        preferences[SCIENTIFIC_METHOD_SECTIONS_KEY] = emptySet()
        preferences[LITERATURE_AND_FACTS_SECTIONS_KEY] = emptySet()
        preferences[FILLING_SPACES_SECTIONS_KEY] = emptySet()
        preferences[CLAIMED_LEVELS_KEY] = emptySet()
        preferences[AWARDED_SCREENS_KEY] = emptySet()
        preferences[ARRIVAL_AWARDED_SCREENS_KEY] = emptySet()
        preferences[UNIVERSE_EXPANSION_STEP_KEY] = 0
        preferences[QUIPU_PRACTICE_STATE_KEY] = ""
    }

    suspend fun resetAllClasses() {
        val account = driveSyncAccount.first()
        context.dataStore.edit { preferences ->
            clearProgress(preferences)
            // The epoch travels with the backup so other devices also clear their stale
            // progress instead of merging it back.
            preferences[DRIVE_SYNC_RESET_VERSION_KEY] =
                (preferences[DRIVE_SYNC_RESET_VERSION_KEY] ?: 0) + 1
        }
        // The next sync must overwrite the Drive backup instead of merging the progress
        // that was just cleared back into the local preferences. Remember which account
        // the reset belongs to so it cannot overwrite another account.
        context.driveLinkDataStore.edit { preferences ->
            preferences[DRIVE_SYNC_RESET_PENDING_KEY] = true
            preferences[DRIVE_SYNC_RESET_ACCOUNT_KEY] = account
        }
    }

    /** Ids of the one-time on-screen explanations already shown on this phone. */
    val seenUiHints: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[SEEN_UI_HINTS_KEY] ?: emptySet()
    }

    suspend fun markUiHintSeen(hintId: String) {
        context.dataStore.edit { preferences ->
            preferences[SEEN_UI_HINTS_KEY] = (preferences[SEEN_UI_HINTS_KEY] ?: emptySet()) + hintId
        }
    }
}
