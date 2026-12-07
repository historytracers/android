// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.data

import android.accounts.Account
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.content.pm.Signature
import android.os.Build
import android.util.Log
import com.google.android.gms.auth.api.identity.AuthorizationClient
import com.google.android.gms.auth.api.identity.AuthorizationRequest
import com.google.android.gms.auth.api.identity.AuthorizationResult
import com.google.android.gms.auth.api.identity.ClearTokenRequest
import com.google.android.gms.auth.api.identity.Identity
import com.google.android.gms.common.ConnectionResult
import com.google.android.gms.common.GoogleApiAvailability
import com.google.android.gms.common.api.ApiException
import com.google.android.gms.common.api.Scope
import com.google.android.gms.tasks.Tasks
import com.google.gson.JsonObject
import com.google.gson.JsonParser
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import java.security.MessageDigest
import java.time.Instant
import java.util.concurrent.ExecutionException
import java.util.concurrent.TimeUnit
import java.util.concurrent.TimeoutException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

enum class DriveSyncError {
    PLAY_SERVICES_UNAVAILABLE,
    NOT_SIGNED_IN,
    PERMISSION_REQUIRED,
    NO_CONNECTION,
    SERVER,
    INVALID_BACKUP,
    /** A reset made before Drive was connected is pending and a backup exists: ask the user. */
    RESET_CONFIRMATION_REQUIRED,
    /**
     * The connected account is not the one this device last synchronized with. Importing
     * the local progress into it needs the user's explicit confirmation, otherwise the
     * study history of the previous account would be mixed into the new one.
     */
    ACCOUNT_CONFIRMATION_REQUIRED,
    UNKNOWN
}

/** The user's answer for a reset made before Drive was connected (see RESET_CONFIRMATION_REQUIRED). */
enum class PendingResetChoice { APPLY, KEEP_BACKUP }

data class DriveSyncResult(
    val success: Boolean,
    val error: DriveSyncError? = null,
    /** Consent screen to show when [DriveSyncError.PERMISSION_REQUIRED] can be resolved. */
    val resolution: PendingIntent? = null,
    val lastSync: Long = 0L,
    val detail: String? = null
)

/** Outcome of asking Google for access to the user's Drive. */
sealed interface DriveAuthorization {
    data class Granted(val email: String) : DriveAuthorization
    /** The user must pick an account and/or grant access in Google's consent screen. */
    data class NeedsUser(val pendingIntent: PendingIntent) : DriveAuthorization
    data object Failed : DriveAuthorization
}

/**
 * Synchronizes [UserPreferences] with a JSON backup file stored in the signed-in
 * user's own Google Drive.
 *
 * There is no History Tracers server involved: the app talks to the Google Drive REST
 * API directly using an access token obtained from the Google Identity Services
 * AuthorizationClient. The `drive.file`
 * scope grants access to files this app creates or that the user explicitly shares with
 * it; the app uses it to create and update its backup file.
 *
 * Setup required by the app publisher (one time, in Google Cloud Console):
 *  - enable the Google Drive API;
 *  - create an Android OAuth client for application id `com.historytracers.premath` with
 *    the SHA-1 of every certificate that signs an installed build: debug, the upload key
 *    used for release builds, the Play app signing certificate and the internal app
 *    sharing certificate (each one authenticates a different install, so a missing entry
 *    fails with `DEVELOPER_ERROR`);
 *  - add `https://www.googleapis.com/auth/drive.file` to the OAuth consent screen.
 */
class DriveSyncManager(private val context: Context) {

    companion object {
        private const val TAG = "DriveSyncManager"
        private const val BACKUP_FILE_NAME = "History Tracers Backup.json"
        private const val DRIVE_SCOPE_URL = "https://www.googleapis.com/auth/drive.file"
        // Lets the app read the account's email, shown in Settings and used to bind a
        // pending reset to one account.
        private const val EMAIL_SCOPE = "email"
        private const val USERINFO_URL = "https://openidconnect.googleapis.com/v1/userinfo"
        private const val FILES_URL = "https://www.googleapis.com/drive/v3/files"
        private const val UPLOAD_URL = "https://www.googleapis.com/upload/drive/v3/files"
        private const val CONNECT_TIMEOUT_MS = 15_000
        private const val READ_TIMEOUT_MS = 15_000
        private const val AUTHORIZATION_TIMEOUT_SECONDS = 60L

        // A process-wide lock: different DriveSyncManager instances (Settings and the
        // background sync) must not race while choosing/creating the backup file.
        private val SYNC_MUTEX = Mutex()

        fun isPlayServicesAvailable(context: Context): Boolean =
            GoogleApiAvailability.getInstance()
                .isGooglePlayServicesAvailable(context) == ConnectionResult.SUCCESS
    }

    private fun authorizationClient(): AuthorizationClient = Identity.getAuthorizationClient(context)

    /** Targets [accountEmail] when known, so background syncs never switch accounts. */
    private fun authorizationRequest(accountEmail: String?): AuthorizationRequest {
        val builder = AuthorizationRequest.builder()
            .setRequestedScopes(listOf(Scope(DRIVE_SCOPE_URL), Scope(EMAIL_SCOPE)))
        if (!accountEmail.isNullOrBlank()) {
            builder.setAccount(Account(accountEmail, "com.google"))
        }
        return builder.build()
    }

    /** Starts connecting Drive: access is granted silently or needs the user's consent. */
    suspend fun beginAuthorization(): DriveAuthorization = withContext(Dispatchers.IO) {
        val authorization = runCatching {
            val result = Tasks.await(
                authorizationClient().authorize(authorizationRequest(null)),
                AUTHORIZATION_TIMEOUT_SECONDS,
                TimeUnit.SECONDS
            )
            logAuthorizationResult("authorize", result)
            resolveAuthorization(result)
        }.getOrElse { error ->
            logAuthorizationFailure("beginAuthorization", error)
            DriveAuthorization.Failed
        }
        Log.i(TAG, "beginAuthorization → ${describeAuthorization(authorization)} ($buildDiagnostics)")
        authorization
    }

    /** Completes the consent screen started from [DriveAuthorization.NeedsUser] or a sync resolution. */
    suspend fun completeAuthorization(resultData: Intent?): DriveAuthorization =
        withContext(Dispatchers.IO) {
            val authorization = runCatching {
                val result = authorizationClient().getAuthorizationResultFromIntent(resultData)
                logAuthorizationResult("completeAuthorization", result)
                resolveAuthorization(result)
            }.getOrElse { error ->
                logAuthorizationFailure("completeAuthorization", error)
                DriveAuthorization.Failed
            }
            Log.i(TAG, "completeAuthorization → ${describeAuthorization(authorization)} ($buildDiagnostics)")
            authorization
        }

    private fun describeAuthorization(authorization: DriveAuthorization): String =
        when (authorization) {
            is DriveAuthorization.Granted -> "granted for ${authorization.email}"
            is DriveAuthorization.NeedsUser -> "needs user consent"
            DriveAuthorization.Failed -> "failed"
        }

    private fun logAuthorizationResult(operation: String, result: AuthorizationResult) {
        val scopes = runCatching { result.grantedScopes.joinToString(",") }.getOrNull()
        Log.i(
            TAG,
            "$operation: hasResolution=${result.hasResolution()} " +
                "hasToken=${result.accessToken != null} grantedScopes=$scopes"
        )
    }

    /**
     * Logs why Google refused to authorize this build. Authorization failures are reported
     * to the user as a generic message, so this is the only place with the real cause.
     *
     * `DEVELOPER_ERROR` (10) means Google could not match the running package name and
     * signing certificate to an Android OAuth client in the Cloud project: the package
     * here must be [Context.getPackageName] (the application id) and the certificate must
     * be the one that signed the *installed* build, which differs between a locally
     * installed release APK, a Play-distributed bundle and an internal-app-sharing build.
     */
    private fun logAuthorizationFailure(operation: String, error: Throwable) {
        Log.e(TAG, "$operation failed: ${authorizationDiagnostics(error)}", error)
    }

    private fun authorizationDiagnostics(error: Throwable): String {
        val code = (error as? ApiException)?.statusCode
        val reason = when (code) {
            10 -> "DEVELOPER_ERROR: no Android OAuth client matches this package name and signing certificate"
            4 -> "SIGN_IN_REQUIRED: the user must sign in again"
            12500 -> "SIGN_IN_FAILED"
            12501 -> "SIGN_IN_CANCELLED"
            12502 -> "SIGN_IN_CURRENTLY_IN_PROGRESS"
            null -> error::class.java.simpleName
            else -> "ApiException"
        }
        return "$buildDiagnostics ($reason)"
    }

    /**
     * Identity of the running build. Google matches the Android OAuth client against the
     * package name and the certificate of the installed build, so every log line carries
     * both: they differ between a sideloaded release APK, a Play-distributed bundle and an
     * internal app sharing build.
     */
    private val buildDiagnostics: String by lazy {
        val packageInfo = runCatching {
            context.packageManager.getPackageInfo(context.packageName, 0)
        }.getOrNull()
        val version = if (packageInfo == null) {
            "?"
        } else {
            "${packageInfo.versionName} (${versionCodeOf(packageInfo)})"
        }
        "package=${context.packageName} version=$version " +
            "installer=${installerPackage()} cert=${installedSigningSha1()}"
    }

    @Suppress("DEPRECATION")
    private fun versionCodeOf(packageInfo: PackageInfo): Long =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            packageInfo.longVersionCode
        } else {
            packageInfo.versionCode.toLong()
        }

    @Suppress("DEPRECATION")
    private fun installerPackage(): String =
        runCatching { context.packageManager.getInstallerPackageName(context.packageName) }
            .getOrNull() ?: "sideloaded"

    /**
     * SHA-1 of the certificates that signed the installed build, in the same
     * `AA:BB:…` form keytool and Play Console show. Google matches the Android OAuth
     * client against this value together with the package name, so logging it tells
     * which certificate the Cloud project must list for the failing install.
     */
    private fun installedSigningSha1(): String {
        val signatures = runCatching { packageSignatures() }.getOrNull().orEmpty()
        if (signatures.isEmpty()) return "unknown"
        return signatures.joinToString(",") { signature ->
            MessageDigest.getInstance("SHA-1")
                .digest(signature.toByteArray())
                .joinToString(":") { byte -> "%02X".format(byte) }
        }
    }

    @Suppress("DEPRECATION")
    private fun packageSignatures(): Array<out Signature> {
        val packageManager = context.packageManager
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            packageManager.getPackageInfo(
                context.packageName,
                PackageManager.GET_SIGNING_CERTIFICATES
            ).signingInfo?.apkContentsSigners.orEmpty()
        } else {
            packageManager.getPackageInfo(
                context.packageName,
                PackageManager.GET_SIGNATURES
            ).signatures.orEmpty()
        }
    }

    private fun resolveAuthorization(result: AuthorizationResult): DriveAuthorization {
        if (result.hasResolution()) {
            return result.pendingIntent?.let { DriveAuthorization.NeedsUser(it) }
                ?: DriveAuthorization.Failed
        }
        val token = result.accessToken
        if (token == null) {
            Log.e(TAG, "authorize returned no access token and no resolution")
            return DriveAuthorization.Failed
        }
        val email = fetchEmail(token)
        if (email == null) {
            Log.e(TAG, "authorize granted access but the account email could not be read (email scope)")
            return DriveAuthorization.Failed
        }
        return DriveAuthorization.Granted(email)
    }

    private fun fetchEmail(token: String): String? =
        JsonParser.parseString(execute(token, "GET", USERINFO_URL)).asJsonObject
            .get("email")
            ?.takeIf { it.isJsonPrimitive }
            ?.asString
            ?.takeIf { it.isNotBlank() }

    /**
     * Downloads every copy of the backup, merges them into the local preferences and
     * uploads the merged result back to Drive. When a reset is pending for the connected
     * account, the cleared local state is uploaded instead of merging.
     *
     * @param allowAccountChange when false, a synchronization that would merge this
     * device's progress into an account it was not last synchronized with is refused
     * with [DriveSyncError.ACCOUNT_CONFIRMATION_REQUIRED]; the caller asks the user and
     * retries with true.
     */
    suspend fun syncNow(
        preferences: UserPreferences,
        pendingResetChoice: PendingResetChoice? = null,
        allowAccountChange: Boolean = false
    ): DriveSyncResult =
        SYNC_MUTEX.withLock {
            withContext(Dispatchers.IO) {
                Log.i(
                    TAG,
                    "sync requested (allowAccountChange=$allowAccountChange, " +
                        "pendingResetChoice=$pendingResetChoice) ($buildDiagnostics)"
                )
                val result = runSyncLocked(preferences, pendingResetChoice, allowAccountChange)
                Log.i(TAG, "sync result: success=${result.success} error=${result.error} " +
                    "detail=${result.detail}")
                result
            }
        }

    /**
     * Forgets the connected account locally. The Drive grant itself is kept (as the old
     * sign-out did), so reconnecting the same account does not ask for consent again.
     */
    suspend fun disconnect(preferences: UserPreferences) = SYNC_MUTEX.withLock {
        withContext(Dispatchers.IO) {
            preferences.setDriveSyncEnabled(false)
            preferences.setDriveSyncAccount("")
            preferences.setDriveSyncLastSync(0L)
        }
    }

    private suspend fun runSyncLocked(
        preferences: UserPreferences,
        pendingResetChoice: PendingResetChoice?,
        allowAccountChange: Boolean
    ): DriveSyncResult {
        if (!isPlayServicesAvailable(context)) {
            val status = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context)
            Log.e(TAG, "sync aborted: Google Play services unavailable (status=$status) ($buildDiagnostics)")
            return DriveSyncResult(false, DriveSyncError.PLAY_SERVICES_UNAVAILABLE)
        }
        val currentEmail = preferences.driveSyncAccount.first()
        if (currentEmail.isBlank()) {
            Log.e(TAG, "sync aborted: no Drive account connected yet ($buildDiagnostics)")
            return DriveSyncResult(false, DriveSyncError.NOT_SIGNED_IN)
        }

        // The local progress may belong to a different account (disconnect keeps it).
        // Never upload it to a new account without the user's explicit confirmation.
        val lastAccount = preferences.driveSyncLastAccount.first()
        if (!allowAccountChange &&
            lastAccount.isNotBlank() &&
            !lastAccount.equals(currentEmail, ignoreCase = true)
        ) {
            Log.w(TAG, "sync aborted: connected account $currentEmail differs from last synced $lastAccount")
            return DriveSyncResult(
                false,
                DriveSyncError.ACCOUNT_CONFIRMATION_REQUIRED,
                detail = lastAccount
            )
        }

        Log.i(TAG, "sync started for $currentEmail (lastAccount=$lastAccount)")
        var token: String? = null
        try {
            val authorization = Tasks.await(
                authorizationClient().authorize(authorizationRequest(currentEmail)),
                AUTHORIZATION_TIMEOUT_SECONDS,
                TimeUnit.SECONDS
            )
            logAuthorizationResult("sync authorize", authorization)
            if (authorization.hasResolution()) {
                Log.w(TAG, "sync needs the user's consent (resolution returned)")
                return DriveSyncResult(
                    false,
                    DriveSyncError.PERMISSION_REQUIRED,
                    resolution = authorization.pendingIntent
                )
            }
            val accessToken = authorization.accessToken
            if (accessToken == null) {
                Log.e(TAG, "sync aborted: authorize returned no access token")
                return DriveSyncResult(false, DriveSyncError.NOT_SIGNED_IN)
            }
            token = accessToken
            val backups = findBackupFiles(accessToken)
            Log.i(
                TAG,
                "found ${backups.size} backup file(s): " +
                    backups.joinToString { "${it.id}@${it.modifiedTime}" }
            )
            val existingFileId = backups.firstOrNull()?.id

            // After "Reset Classes" the local state must win: upload it as-is instead
            // of merging the old remote progress back in. The reset only applies to the
            // account it was created for (or to the first account when it happened
            // before Drive was connected).
            var resetPending = preferences.driveSyncResetPending.first()
            val resetAccount = preferences.driveSyncResetAccount.first()
            // A reset made before any account was connected must not silently wipe an
            // existing backup (and, through the reset version, every other device).
            val unboundReset = resetPending && resetAccount.isBlank() && backups.isNotEmpty()
            if (unboundReset && pendingResetChoice == null) {
                Log.w(TAG, "sync needs confirmation: a reset happened before Drive was connected")
                return DriveSyncResult(false, DriveSyncError.RESET_CONFIRMATION_REQUIRED)
            }
            val keepBackup = unboundReset && pendingResetChoice == PendingResetChoice.KEEP_BACKUP
            if (keepBackup) resetPending = false
            val resetApplies = resetPending &&
                (resetAccount.isBlank() || resetAccount.equals(currentEmail, ignoreCase = true))

            // Download everything first: a failed download must abort the sync before any
            // local change, otherwise the upload below would overwrite (and the cleanup
            // would delete) progress that was never merged.
            val remoteBackups = backups.map { backup -> downloadBackup(accessToken, backup.id) }
            val remoteResetVersion = remoteBackups
                .mapNotNull { json -> json?.let { preferences.backupResetVersion(it) } }
                .maxOrNull()

            if (resetApplies) {
                // Other devices only clear their progress when the uploaded reset version
                // is higher than the one they already merged from the backup.
                val localResetVersion = preferences.driveSyncResetVersion.first()
                if (remoteResetVersion != null && remoteResetVersion >= localResetVersion) {
                    preferences.setDriveSyncResetVersion(remoteResetVersion + 1)
                }
            } else {
                var foundNonBlankBackup = false
                var mergedAnyBackup = false
                remoteBackups.forEach { remoteBackup ->
                    if (!remoteBackup.isNullOrBlank()) {
                        foundNonBlankBackup = true
                        if (preferences.mergeBackupJson(remoteBackup, keepLocalProgress = keepBackup)) {
                            mergedAnyBackup = true
                        }
                    }
                }
                if (foundNonBlankBackup && !mergedAnyBackup) {
                    Log.e(TAG, "sync aborted: the remote backup could not be parsed")
                    return DriveSyncResult(false, DriveSyncError.INVALID_BACKUP)
                }
                if (keepBackup) {
                    // Drop the local reset and take the backup's reset version, so the
                    // upload does not make other devices clear their progress.
                    preferences.setDriveSyncResetPending(false)
                    preferences.setDriveSyncResetVersion(remoteResetVersion ?: 0)
                }
            }

            val resetVersionBefore = preferences.driveSyncResetVersion.first()
            // A reset bound to another account must not travel with this account's
            // backup: upload the epoch already stored there (if any) instead.
            val resetForOtherAccount = resetPending && !resetApplies
            val backupJson = preferences.exportBackupJson(
                resetVersionOverride =
                    if (resetForOtherAccount) (remoteResetVersion ?: 0) else null
            )
            Log.i(
                TAG,
                "merging done: localBackup=${backupJson.length} chars resetApplies=$resetApplies " +
                    "keepBackup=$keepBackup remoteResetVersion=$remoteResetVersion"
            )
            // The account change was already accepted and its history imported: remember
            // it now, so a failed upload does not revive the confirmation on the next
            // sync. The timestamp still only advances after a successful upload.
            preferences.setDriveSyncLastAccount(currentEmail)
            uploadBackup(accessToken, existingFileId, backupJson)

            // Keep one canonical backup; remove older duplicates from previous races.
            backups.drop(1).forEach { duplicate ->
                runCatching { deleteBackup(accessToken, duplicate.id) }
            }

            val now = System.currentTimeMillis()
            preferences.setDriveSyncAccount(currentEmail)
            preferences.setDriveSyncLastSync(now)
            if (resetApplies &&
                resetVersionBefore == preferences.driveSyncResetVersion.first()
            ) {
                preferences.setDriveSyncResetPending(false)
            }
            return DriveSyncResult(success = true, lastSync = now).also {
                Log.i(TAG, "sync succeeded for $currentEmail at $now")
            }
        } catch (e: ExecutionException) {
            // The authorization request failed (no account, access denied, ...).
            logAuthorizationFailure("syncNow", e.cause ?: e)
            return DriveSyncResult(false, DriveSyncError.NOT_SIGNED_IN, detail = e.cause?.message)
        } catch (e: TimeoutException) {
            Log.e(TAG, "syncNow timed out", e)
            return DriveSyncResult(false, DriveSyncError.NO_CONNECTION, detail = e.message)
        } catch (e: DriveHttpException) {
            val error = if (e.status == 401 || e.status == 403) {
                DriveSyncError.NOT_SIGNED_IN
            } else {
                DriveSyncError.SERVER
            }
            // A 403 also covers a disabled Drive API or a missing drive.file grant, which
            // look like "not signed in" in the UI: keep Google's response in the log.
            Log.e(TAG, "syncNow Drive request failed (${e.status}): ${e.message}", e)
            // A rejected token stays cached by Play services; drop it so the next sync
            // gets a fresh one.
            val rejectedToken = token
            if (e.status == 401 && rejectedToken != null) {
                runCatching {
                    Tasks.await(
                        authorizationClient().clearToken(
                            ClearTokenRequest.builder().setToken(rejectedToken).build()
                        ),
                        AUTHORIZATION_TIMEOUT_SECONDS,
                        TimeUnit.SECONDS
                    )
                }
            }
            return DriveSyncResult(false, error, detail = e.message)
        } catch (e: IOException) {
            Log.e(TAG, "syncNow network failure", e)
            return DriveSyncResult(false, DriveSyncError.NO_CONNECTION, detail = e.message)
        } catch (e: Exception) {
            Log.e(TAG, "syncNow failed", e)
            return DriveSyncResult(false, DriveSyncError.UNKNOWN, detail = e.message)
        }
    }

    private data class RemoteBackup(val id: String, val modifiedTime: Long)

    private fun findBackupFiles(token: String): List<RemoteBackup> {
        val query = URLEncoder.encode("name = '$BACKUP_FILE_NAME' and trashed = false", "UTF-8")
        val body = execute(
            token = token,
            method = "GET",
            url = "$FILES_URL?pageSize=100&orderBy=modifiedTime%20desc" +
                "&fields=files(id,modifiedTime)&q=$query"
        )
        val files = JsonParser.parseString(body).asJsonObject.getAsJsonArray("files")
            ?: return emptyList()
        return files.mapNotNull { element ->
            val obj = element.takeIf { it.isJsonObject }?.asJsonObject ?: return@mapNotNull null
            val id = obj.get("id")?.takeIf { it.isJsonPrimitive }?.asString
                ?: return@mapNotNull null
            val modifiedTime = obj.get("modifiedTime")
                ?.takeIf { it.isJsonPrimitive }
                ?.asString
                ?.let { runCatching { Instant.parse(it).toEpochMilli() }.getOrNull() }
                ?: 0L
            RemoteBackup(id, modifiedTime)
        }.sortedWith(
            compareByDescending<RemoteBackup> { it.modifiedTime }
                .thenByDescending { it.id }
        )
    }

    private fun downloadBackup(token: String, fileId: String): String? =
        execute(token, "GET", "$FILES_URL/$fileId?alt=media").also { body ->
            Log.i(TAG, "downloaded backup $fileId (${body.length} chars)")
        }

    private fun deleteBackup(token: String, fileId: String) {
        execute(token, "DELETE", "$FILES_URL/$fileId")
        Log.i(TAG, "deleted duplicate backup $fileId")
    }

    private fun uploadBackup(token: String, existingFileId: String?, content: String) {
        if (existingFileId == null) {
            val metadata = JsonObject().apply {
                addProperty("name", BACKUP_FILE_NAME)
                addProperty("mimeType", "application/json")
            }
            val created = execute(token, "POST", "$FILES_URL?fields=id", metadata.toString())
            val fileId = JsonParser.parseString(created).asJsonObject.get("id").asString
            execute(token, "PATCH", "$UPLOAD_URL/$fileId?uploadType=media", content)
            Log.i(TAG, "created backup $fileId (${content.length} chars)")
        } else {
            execute(token, "PATCH", "$UPLOAD_URL/$existingFileId?uploadType=media", content)
            Log.i(TAG, "updated backup $existingFileId (${content.length} chars)")
        }
    }

    private fun execute(
        token: String,
        method: String,
        url: String,
        body: String? = null
    ): String {
        val connection = URL(url).openConnection() as HttpURLConnection
        try {
            connection.connectTimeout = CONNECT_TIMEOUT_MS
            connection.readTimeout = READ_TIMEOUT_MS
            connection.setRequestProperty("Authorization", "Bearer $token")
            // Android's HttpURLConnection rejects the PATCH verb; Google APIs accept a
            // POST with the X-HTTP-Method-Override header instead.
            if (method == "PATCH") {
                connection.requestMethod = "POST"
                connection.setRequestProperty("X-HTTP-Method-Override", "PATCH")
            } else {
                connection.requestMethod = method
            }
            if (body != null) {
                connection.doOutput = true
                connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8")
                connection.outputStream.use { it.write(body.toByteArray(Charsets.UTF_8)) }
            }

            val status = connection.responseCode
            Log.d(TAG, "$method ${url.substringBefore('?')} → $status")
            if (status == HttpURLConnection.HTTP_UNAUTHORIZED || status == HttpURLConnection.HTTP_FORBIDDEN) {
                throw DriveHttpException(status, readError(connection))
            }
            if (status !in 200..299) {
                throw DriveHttpException(status, readError(connection))
            }
            return connection.inputStream?.bufferedReader()?.use { it.readText() } ?: ""
        } finally {
            connection.disconnect()
        }
    }

    private fun readError(connection: HttpURLConnection): String =
        connection.errorStream?.bufferedReader()?.use { it.readText() } ?: ""

    private class DriveHttpException(val status: Int, body: String) :
        IOException("Google Drive request failed ($status): $body")
}
