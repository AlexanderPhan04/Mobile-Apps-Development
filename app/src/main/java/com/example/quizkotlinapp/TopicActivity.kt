package com.example.quizkotlinapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.quizkotlinapp.databinding.ActivityTopicBinding

class TopicActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTopicBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityTopicBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnKotlin.setOnClickListener {
            openQuiz("Kotlin Basics")
        }

        binding.btnAndroid.setOnClickListener {
            openQuiz("Android UI")
        }
    }

    private fun openQuiz(topic: String) {
        val intent = Intent(this, QuizActivity::class.java)
        intent.putExtra("topic", topic)
        startActivity(intent)
    }
}