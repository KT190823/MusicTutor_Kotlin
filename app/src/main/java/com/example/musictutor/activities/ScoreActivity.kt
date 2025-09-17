package com.example.musictutor.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.musictutor.MainActivity
import com.example.musictutor.R

class ScoreActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_score)

        val score = intent.getIntExtra("score", 0)
        val totalQuestions = intent.getIntExtra("totalQuestions", 0)
        val duration = intent.getLongExtra("duration", 0L)
        val date = intent.getStringExtra("date")

        val tvScore = findViewById<TextView>(R.id.tvScore)
        val tvTotal = findViewById<TextView>(R.id.tvTotal)
        val tvDuration = findViewById<TextView>(R.id.tvDuration)
        val tvDate = findViewById<TextView>(R.id.tvDate)

        tvScore.text = "Score: $score"
        tvTotal.text = "Total Questions: $totalQuestions"
        tvDuration.text = "Duration: ${duration / 1000}s"
        tvDate.text = "Date: $date"

        val btnGoBack = findViewById<Button>(R.id.btnGoBack)
        btnGoBack.setOnClickListener {
            val intent = Intent(this@ScoreActivity, MainActivity::class.java)
            startActivity(intent)
            finish() // đóng ScoreActivity để không quay lại khi bấm back
        }
    }
}
