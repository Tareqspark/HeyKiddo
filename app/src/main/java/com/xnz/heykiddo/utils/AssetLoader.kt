package com.xnz.heykiddo.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.media.MediaPlayer
import java.io.IOException

object AssetLoader {

    fun loadImageAsset(context: Context, fileName: String): Bitmap? {
        return try {
            context.assets.open(fileName).use { inputStream ->
                BitmapFactory.decodeStream(inputStream)
            }
        } catch (e: IOException) {
            e.printStackTrace()
            null
        }
    }

    // Plays an audio asset. Returns a MediaPlayer instance for control (e.g., stopping).
    // Caller is responsible for releasing the MediaPlayer when done.
    fun playAudioAsset(context: Context, fileName: String, onCompletion: (() -> Unit)? = null): MediaPlayer? {
        return try {
            val assetFileDescriptor = context.assets.openFd(fileName)
            val mediaPlayer = MediaPlayer()
            mediaPlayer.setDataSource(
                assetFileDescriptor.fileDescriptor,
                assetFileDescriptor.startOffset,
                assetFileDescriptor.length
            )
            assetFileDescriptor.close()
            mediaPlayer.prepareAsync()
            mediaPlayer.setOnPreparedListener {
                it.start()
            }
            mediaPlayer.setOnCompletionListener {
                it.release() // Release the player once audio is done
                onCompletion?.invoke()
            }
            mediaPlayer
        } catch (e: IOException) {
            e.printStackTrace()
            null
        }
    }

    fun createMediaPlayer(context: Context, fileName: String): MediaPlayer? {
        return try {
            val assetFileDescriptor = context.assets.openFd(fileName)
            val mediaPlayer = MediaPlayer()
            mediaPlayer.setDataSource(
                assetFileDescriptor.fileDescriptor,
                assetFileDescriptor.startOffset,
                assetFileDescriptor.length
            )
            assetFileDescriptor.close()
            mediaPlayer.prepare()
            mediaPlayer
        } catch (e: IOException) {
            e.printStackTrace()
            null
        }
    }

}
