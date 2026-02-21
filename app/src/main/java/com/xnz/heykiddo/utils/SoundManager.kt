package com.xnz.heykiddo.utils

import android.content.Context
import android.content.SharedPreferences
import android.media.MediaPlayer
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class SoundManager(private val context: Context) {

    private val PREFS_NAME = "HeyKiddoPrefs"
    private val SOUND_ENABLED_KEY = "sound_enabled"
    private val sharedPrefs: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    var isSoundEnabled by mutableStateOf(sharedPrefs.getBoolean(SOUND_ENABLED_KEY, true))
        private set // Only allow internal modification

    private var currentMediaPlayer: MediaPlayer? = null

    fun toggleSound() {
        isSoundEnabled = !isSoundEnabled
        sharedPrefs.edit().putBoolean(SOUND_ENABLED_KEY, isSoundEnabled).apply()
        if (!isSoundEnabled) {
            stopCurrentSound()
        }
    }

    fun playSound(assetFileName: String, onCompletion: (() -> Unit)? = null) {
        if (isSoundEnabled) {
            stopCurrentSound()
            currentMediaPlayer = AssetLoader.playAudioAsset(context, assetFileName, onCompletion)
        }
    }

    fun stopCurrentSound() {
        currentMediaPlayer?.release()
        currentMediaPlayer = null
    }

    // For sounds that need to loop or have more complex control, like background music.
    // Caller is responsible for releasing the returned MediaPlayer.
    fun createManagedMediaPlayer(assetFileName: String): MediaPlayer? {
        return if (isSoundEnabled) {
            AssetLoader.createMediaPlayer(context, assetFileName)
        } else {
            null
        }
    }

}
