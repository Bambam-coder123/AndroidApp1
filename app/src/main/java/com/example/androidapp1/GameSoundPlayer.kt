package com.example.androidapp1

import android.content.Context
import android.media.MediaPlayer

class GameSoundPlayer(private val context: Context) {

    fun playTapSound() {
        val mp = MediaPlayer.create(context, R.raw.tap)
        mp.setOnCompletionListener { it.release() }
        mp.start()
    }

    fun playSuccessSound() {
        val mp = MediaPlayer.create(context, R.raw.success)
        mp.setOnCompletionListener { it.release() }
        mp.start()
    }
}
