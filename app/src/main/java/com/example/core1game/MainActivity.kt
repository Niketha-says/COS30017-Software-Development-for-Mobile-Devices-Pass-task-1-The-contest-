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

    private fun playClickSound() {
        clickSound?.let {
            if (it.isPlaying) {
                it.seekTo(0)
            }
            it.start()
        }
    }

    private fun checkWin() {
        if (score >= WIN_SCORE) {
            Log.d(TAG, "Win condition reached at score $score")
            winSound?.start()
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt(SCORE_KEY, score)
        Log.d(TAG, "onSaveInstanceState called. Saved score = $score")
        super.onSaveInstanceState(outState)
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart called")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume called")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause called")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy called")

        clickSound?.release()
        winSound?.release()
        clickSound = null
        winSound = null
    }
}