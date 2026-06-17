package com.example.quizkotlinapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.quizkotlinapp.databinding.ActivityMainBinding
import android.content.Intent

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnStart.setOnClickListener {
            val intent = Intent(this, TopicActivity::class.java)
            startActivity(intent)
        }

        binding.btnHighScore.setOnClickListener {
            val prefs = getSharedPreferences("quiz_prefs", MODE_PRIVATE)
            val highScore = prefs.getInt("high_score", 0)
            Toast.makeText(this, "Điểm cao nhất: $highScore/10", Toast.LENGTH_LONG).show()
        }
    }
}