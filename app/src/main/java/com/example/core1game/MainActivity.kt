package com.example.core1game

import android.media.MediaPlayer
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var score = 0
    private lateinit var scoreText: TextView
    private var clickSound: MediaPlayer? = null
    private var winSound: MediaPlayer? = null

    companion object {
        private const val TAG = "MainActivity"
        private const val SCORE_KEY = "score_key"
        private const val WIN_SCORE = 15
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Log.d(TAG, "onCreate called")

        scoreText = findViewById(R.id.scoreText)
        val btnAddOne: Button = findViewById(R.id.btn1)
        val btnAddTwo: Button = findViewById(R.id.btn2)
        val btnReset: Button = findViewById(R.id.btnReset)

        clickSound = MediaPlayer.create(this, R.raw.click_sound)
        winSound = MediaPlayer.create(this, R.raw.win_sound)

        if (savedInstanceState != null) {
            score = savedInstanceState.getInt(SCORE_KEY, 0)
            Log.d(TAG, "Score restored after rotation: $score")
        }

        updateScoreDisplay()

        btnAddOne.setOnClickListener {
            score += 1
            Log.d(TAG, "Add 1 button clicked. Score = $score")
            playClickSound()
            updateScoreDisplay()
            checkWin()
        }

        btnAddTwo.setOnClickListener {
            score += 2
            Log.d(TAG, "Add 2 button clicked. Score = $score")
            playClickSound()
            updateScoreDisplay()
            checkWin()
        }

        btnReset.setOnClickListener {
            score = 0
            Log.d(TAG, "Reset button clicked. Score reset to 0")
            playClickSound()
            updateScoreDisplay()
        }
    }

    private fun updateScoreDisplay() {
        scoreText.text = getString(R.string.score_value, score)
    }
~