package com.example.androidapp1

import android.animation.ObjectAnimator
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.os.VibrationEffect
import android.os.Vibrator
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var tapCount = 0
    private var timeLeft = 30
    private lateinit var timer: CountDownTimer

    private lateinit var soundPlayer: GameSoundPlayer
    private lateinit var vibrator: Vibrator

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val timerText = findViewById<TextView>(R.id.timerText)
        val tapCountText = findViewById<TextView>(R.id.tapCountText)
        val tapButton = findViewById<Button>(R.id.tapButton)

        soundPlayer = GameSoundPlayer(this)
        vibrator = getSystemService(Context.VIBRATOR_SERVICE) as Vibrator

        startCountdown(timerText)

        tapButton.setOnClickListener {
            tapCount++
            tapCountText.text = tapCount.toString()
            playTapEffects(tapButton)
        }
    }

    private fun startCountdown(timerText: TextView) {
        timer = object : CountDownTimer(30000, 1000) {
            override fun onTick(ms: Long) {
                timeLeft--
                timerText.text = timeLeft.toString()
            }

            override fun onFinish() {
                goToResults()
            }
        }.start()
    }

    private fun playTapEffects(button: Button) {
        // Button Animation
        ObjectAnimator.ofFloat(button, "scaleX", 1f, 0.85f, 1f).setDuration(120).start()
        ObjectAnimator.ofFloat(button, "scaleY", 1f, 0.85f, 1f).setDuration(120).start()

        // Sound effect
        soundPlayer.playTapSound()

        // Vibration (API-compatible)
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            vibrator.vibrate(
                VibrationEffect.createOneShot(40, VibrationEffect.DEFAULT_AMPLITUDE)
            )
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(40)
        }
    }

    private fun goToResults() {
        val intent = Intent(this, ResultsActivity::class.java)
        intent.putExtra("score", tapCount)
        startActivity(intent)
        finish()
    }
}
