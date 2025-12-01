package com.example.androidapp1

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_results)

        val score = intent.getIntExtra("score", 0)

        val prefs = getSharedPreferences("gameData", Context.MODE_PRIVATE)
        val highScore = prefs.getInt("highScore", 0)

        val scoreText = findViewById<TextView>(R.id.scoreText)
        val highScoreText = findViewById<TextView>(R.id.highScoreText)
        val playAgainButton = findViewById<Button>(R.id.playAgainButton)

        scoreText.text = "Score: $score"

        // Update high score
        if (score > highScore) {
            prefs.edit().putInt("highScore", score).apply()
            highScoreText.text = "High Score: $score"
        } else {
            highScoreText.text = "High Score: $highScore"
        }

        playAgainButton.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
