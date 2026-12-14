// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.data

import android.content.Context
import androidx.work.BackoffPolicy
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.flow.first

/**
 * Uploads the local progress to Google Drive when the app goes to the background.
 *
 * The foreground sync waits a few seconds before uploading; without this worker, a lesson
 * finished right before the app was closed would only reach Drive on the next launch and
 * would be lost if the app were uninstalled in between. WorkManager runs the upload even
 * after the process is killed, and retries it once the network is back.
 */
class DriveSyncWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    companion object {
        private const val UNIQUE_WORK_NAME = "drive_sync_on_background"

        fun enqueue(context: Context) {
            val request = OneTimeWorkRequestBuilder<DriveSyncWorker>()
                .setConstraints(
                    Constraints.Builder()
                        .setRequiredNetworkType(NetworkType.CONNECTED)
                        .build()
                )
                .setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 30, TimeUnit.SECONDS)
                .build()
            // Append, so changes made while an upload is running are uploaded by the
            // next one instead of being dropped. Uploads stay serialized; a queued one
            // whose revision was already uploaded skips itself (see syncNow).
            WorkManager.getInstance(context).enqueueUniqueWork(
                UNIQUE_WORK_NAME,
                ExistingWorkPolicy.APPEND_OR_REPLACE,
                request
            )
        }
    }

    override suspend fun doWork(): Result {
        val preferences = UserPreferences(applicationContext)
        if (!preferences.driveSyncEnabled.first()) return Result.success()
        if (preferences.driveSyncAccount.first().isBlank()) return Result.success()

        val result = DriveSyncManager(applicationContext).syncNow(preferences, background = true)
        if (result.success) return Result.success()
        return when (result.error) {
            // Transient: try again later.
            DriveSyncError.NO_CONNECTION, DriveSyncError.SERVER, DriveSyncError.UNKNOWN ->
                if (runAttemptCount < 5) Result.retry() else Result.success()
            // Needs the user (consent, account or reset choice) or cannot succeed: the
            // foreground sync and Settings handle these on the next launch.
            //
            // Never Result.failure(): with APPEND_OR_REPLACE a failed upload would fail
            // every upload appended after it, so a newer revision queued during this one
            // would never be attempted. Ending successfully lets that follow-up run.
            else -> Result.success()
        }
    }
}
