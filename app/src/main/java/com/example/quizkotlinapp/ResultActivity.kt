package com.example.quizkotlinapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.quizkotlinapp.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val score = intent.getIntExtra("score", 0)
        val total = intent.getIntExtra("total", 10)
        val timeUsed = intent.getIntExtra("time_used", 0)

        val percent = if (total > 0) {
            score * 100 / total
        } else {
            0
        }

        val prefs = getSharedPreferences("quiz_prefs", MODE_PRIVATE)
        val oldHighScore = prefs.getInt("high_score", 0)

        if (score > oldHighScore) {
            prefs.edit()
                .putInt("high_score", score)
                .apply()
        }

        val currentHighScore = prefs.getInt("high_score", score)

        binding.tvScoreResult.text = "Điểm: $score/$total"
        binding.tvPercentResult.text = "Tỷ lệ đúng: $percent%"
        binding.tvTimeResult.text = "Thời gian: $timeUsed giây"
        binding.tvHighScoreResult.text = "Điểm cao nhất: $currentHighScore/$total"

        @Suppress("UNCHECKED_CAST")
        val reviewQuestions = intent.getSerializableExtra("questions") as? ArrayList<Question> ?: arrayListOf()

        binding.rvReview.layoutManager = LinearLayoutManager(this)
        binding.rvReview.adapter = ReviewAdapter(reviewQuestions)

        binding.btnRetry.setOnClickListener {
            val intent = Intent(this, TopicActivity::class.java)
            startActivity(intent)
            finish()
        }

        binding.btnHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}