// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.notification

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.uiStringsForLanguage
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

/** Alarms are cleared on reboot; re-arm the daily reminder without waiting for the app to open. */
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_BOOT_COMPLETED) return
        val pending = goAsync()
        val appContext = context.applicationContext
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val preferences = UserPreferences(appContext)
                val common = uiStringsForLanguage(preferences.language.first()).common
                NotificationHelper.scheduleAlarm(
                    appContext,
                    preferences.reminderEnabled.first(),
                    preferences.reminderHour.first(),
                    preferences.reminderMinute.first(),
                    common.reminderTitle,
                    common.reminderMessage
                )
            } finally {
                pending.finish()
            }
        }
    }
}
