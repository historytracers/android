// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioManager
import android.media.MediaPlayer
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.widget.Toast
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Stop
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.Icon
import androidx.compose.foundation.layout.size
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import kotlinx.coroutines.launch

private const val AUDIO_HINT_ID = "audio_button"

private const val AUDIO_BASE_URL = "https://www.historytracers.org/audios/"

/**
 * Returns true when the device currently has network access.
 */
private fun hasInternetConnection(context: Context): Boolean = runCatching {
    val manager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
        ?: return@runCatching false
    val network = manager.activeNetwork ?: return@runCatching false
    val capabilities = manager.getNetworkCapabilities(network) ?: return@runCatching false
    capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
}.getOrDefault(false)

/**
 * Owns the [MediaPlayer] and the audio focus request used by [ScreenAudioButton].
 */
private class ScreenAudioController(
    private val audioManager: AudioManager?,
    private val audioAttributes: AudioAttributes
) {
    private var player: MediaPlayer? = null
    private var prepared = false

    // Set while another app holds transient focus, so a stream that finishes buffering
    // in the meantime does not start over a call or navigation prompt.
    private var focusLost = false

    var isActive by mutableStateOf(false)
        private set

    var onError: (() -> Unit)? = null

    private val focusRequest: AudioFocusRequest? = audioManager?.let { manager ->
        AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN_TRANSIENT)
            .setAudioAttributes(audioAttributes)
            .setOnAudioFocusChangeListener { change -> handleFocusChange(change) }
            .build()
    }

    fun toggle(url: String) {
        if (isActive) {
            release()
            return
        }
        if (!requestAudioFocus()) {
            onError?.invoke()
            return
        }
        try {
            val mediaPlayer = MediaPlayer()
            player = mediaPlayer
            prepared = false
            focusLost = false
            isActive = true
            mediaPlayer.setAudioAttributes(audioAttributes)
            mediaPlayer.setDataSource(url)
            mediaPlayer.setOnPreparedListener { preparedPlayer ->
                if (player === preparedPlayer) {
                    prepared = true
                    if (!focusLost) runCatching { preparedPlayer.start() }
                }
            }
            mediaPlayer.setOnCompletionListener { release() }
            mediaPlayer.setOnErrorListener { _, _, _ ->
                release()
                onError?.invoke()
                true
            }
            mediaPlayer.prepareAsync()
        } catch (exception: Exception) {
            release()
            onError?.invoke()
        }
    }

    fun release() {
        val current = player
        player = null
        prepared = false
        focusLost = false
        isActive = false
        current?.let {
            runCatching { if (it.isPlaying) it.stop() }
            runCatching { it.reset() }
            runCatching { it.release() }
        }
        abandonAudioFocus()
    }

    private fun handleFocusChange(change: Int) {
        when (change) {
            AudioManager.AUDIOFOCUS_LOSS -> release()
            AudioManager.AUDIOFOCUS_LOSS_TRANSIENT,
            AudioManager.AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK -> {
                focusLost = true
                player?.let { current ->
                    runCatching { if (current.isPlaying) current.pause() }
                }
            }
            AudioManager.AUDIOFOCUS_GAIN -> {
                focusLost = false
                player?.let { current ->
                    if (prepared) runCatching { if (!current.isPlaying) current.start() }
                }
            }
        }
    }

    private fun requestAudioFocus(): Boolean {
        val manager = audioManager ?: return false
        val request = focusRequest ?: return false
        return manager.requestAudioFocus(request) == AudioManager.AUDIOFOCUS_REQUEST_GRANTED
    }

    private fun abandonAudioFocus() {
        val request = focusRequest ?: return
        audioManager?.abandonAudioFocusRequest(request)
    }
}

/**
 * Plays the audio narration associated with a screen.
 *
 * The audio files are hosted online and follow the pattern
 * `https://www.historytracers.org/audios/{lessonId}_{contentId}_{language}.ogg`,
 * so playback requires an internet connection. Tapping the button while the
 * audio is playing stops it.
 *
 * Passing a `null` [contentId] selects the class-level narration instead,
 * hosted as `https://www.historytracers.org/audios/{lessonId}_{language}.ogg`.
 */
@Composable
fun ScreenAudioButton(
    lessonId: String,
    contentId: String?,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val language = LocalAppLanguage.current
    val s = LocalUiStrings.current
    val scope = rememberCoroutineScope()
    val preferences = remember(context) { UserPreferences(context) }
    val seenHints by preferences.seenUiHints.collectAsState(initial = null)
    var showHint by remember { mutableStateOf(false) }
    val audioUrl = remember(lessonId, contentId, language) {
        if (contentId == null) {
            "$AUDIO_BASE_URL${lessonId}_$language.ogg"
        } else {
            "$AUDIO_BASE_URL${lessonId}_${contentId}_$language.ogg"
        }
    }

    val audioManager = remember(context) {
        context.getSystemService(Context.AUDIO_SERVICE) as? AudioManager
    }
    val audioAttributes = remember {
        AudioAttributes.Builder()
            .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
            .setUsage(AudioAttributes.USAGE_MEDIA)
            .build()
    }
    val controller = remember(audioUrl, audioManager) {
        ScreenAudioController(audioManager, audioAttributes)
    }

    SideEffect {
        controller.onError = {
            Toast.makeText(context, s.common.audioErrorMessage, Toast.LENGTH_SHORT).show()
        }
    }

    DisposableEffect(controller) {
        onDispose { controller.release() }
    }

    // Leaving the app does not dispose the screen; stop the narration instead of
    // letting it keep playing in the background.
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner, controller) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_STOP) controller.release()
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    // The first speaker button the user meets explains itself once. The flag lives in
    // DataStore, so it is never shown again on this phone.
    LaunchedEffect(seenHints) {
        val hints = seenHints
        if (hints != null && AUDIO_HINT_ID !in hints) showHint = true
    }
    fun dismissHint() {
        showHint = false
        scope.launch { preferences.markUiHintSeen(AUDIO_HINT_ID) }
    }

    Box(modifier = modifier) {
        IconButton(
            modifier = Modifier.size(topBarIconButtonSize()),
            onClick = {
                if (controller.isActive) {
                    controller.release()
                    return@IconButton
                }
                if (!hasInternetConnection(context)) {
                    Toast.makeText(context, s.common.audioOfflineMessage, Toast.LENGTH_SHORT).show()
                    return@IconButton
                }
                controller.toggle(audioUrl)
            }
        ) {
            Icon(
                imageVector = if (controller.isActive) {
                    Icons.Filled.Stop
                } else {
                    Icons.AutoMirrored.Filled.VolumeUp
                },
                contentDescription = if (controller.isActive) s.common.stop else s.common.audio
            )
        }

        // The back-arrow tip comes first: wait while it is still pending on this screen.
        val backArrowTipPending = BackArrowHintState.mounted > 0 &&
            seenHints?.contains(BACK_ARROW_HINT_ID) != true
        if (showHint && !backArrowTipPending) {
            DropdownMenu(
                expanded = true,
                onDismissRequest = { dismissHint() }
            ) {
                Column(
                    modifier = Modifier
                        .widthIn(max = 280.dp)
                        .padding(start = 12.dp, end = 12.dp, top = 8.dp, bottom = 4.dp)
                ) {
                    Text(
                        text = s.common.audioHint,
                        style = MaterialTheme.typography.bodySmall
                    )
                    TextButton(
                        onClick = { dismissHint() },
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text(
                            text = s.common.gotIt,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }
    }
}
