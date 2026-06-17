package com.example.quizkotlinapp
import android.content.Intent

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.quizkotlinapp.databinding.ActivityQuizBinding
import android.os.CountDownTimer

class QuizActivity : AppCompatActivity() {

    private var countDownTimer: CountDownTimer? = null

    private var startTimeMillis: Long = 0L

    private lateinit var binding: ActivityQuizBinding

    private var questions: List<Question> = emptyList()
    private var currentIndex = 0
    private var score = 0
    private var answered = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityQuizBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val topic = intent.getStringExtra("topic") ?: "Kotlin Basics"
        startTimeMillis = System.currentTimeMillis()
        questions = QuestionRepository.getQuestionsByTopic(topic)

        showQuestion()

        binding.btnOption1.setOnClickListener { selectAnswer(0) }
        binding.btnOption2.setOnClickListener { selectAnswer(1) }
        binding.btnOption3.setOnClickListener { selectAnswer(2) }
        binding.btnOption4.setOnClickListener { selectAnswer(3) }

        binding.btnNext.setOnClickListener {
            goNext()
        }
    }

    private fun startTimer() {
        countDownTimer?.cancel()

        countDownTimer = object : CountDownTimer(30_000, 1_000) {
            override fun onTick(millisUntilFinished: Long) {
                val seconds = millisUntilFinished / 1000
                binding.tvTimer.text = "${seconds}s"
            }

            override fun onFinish() {
                binding.tvTimer.text = "0s"

                if (!answered) {
                    answered = true
                    val question = questions[currentIndex]
                    question.selectedAnswerIndex = null

                    val correctAnswer = question.options[question.correctAnswerIndex]
                    binding.tvFeedback.text = "Hết giờ. Đáp án đúng: $correctAnswer. ${question.explanation}"

                    setOptionsEnabled(false)
                }
            }
        }.start()
    }

    private fun showQuestion() {
        answered = false

        val question = questions[currentIndex]

        binding.tvQuestionProgress.text = "Câu ${currentIndex + 1}/${questions.size}"
        binding.tvScore.text = "Điểm: $score"
        binding.progressQuiz.max = questions.size
        binding.progressQuiz.progress = currentIndex + 1
        binding.btnNext.text = if (currentIndex == questions.size - 1) {
            "Xem kết quả"
        } else {
            "Câu tiếp theo"
        }

        binding.tvQuestion.text = question.question
        binding.btnOption1.text = question.options[0]
        binding.btnOption2.text = question.options[1]
        binding.btnOption3.text = question.options[2]
        binding.btnOption4.text = question.options[3]

        binding.tvFeedback.text = ""

        setOptionsEnabled(true)
        startTimer()
    }

    private fun selectAnswer(selectedIndex: Int) {
        if (answered) return

        countDownTimer?.cancel()

        answered = true

        val question = questions[currentIndex]
        question.selectedAnswerIndex = selectedIndex

        if (selectedIndex == question.correctAnswerIndex) {
            score++
            binding.tvFeedback.text = "Đúng. ${question.explanation}"
        } else {
            val correctAnswer = question.options[question.correctAnswerIndex]
            binding.tvFeedback.text = "Sai. Đáp án đúng: $correctAnswer. ${question.explanation}"
        }

        binding.tvScore.text = "Điểm: $score"
        setOptionsEnabled(false)
    }

    private fun goNext() {
        if (!answered) {
            Toast.makeText(this, "Bạn cần chọn một đáp án trước", Toast.LENGTH_SHORT).show()
            return
        }

        if (currentIndex < questions.size - 1) {
            currentIndex++
            showQuestion()
        } else {
            openResultScreen()
        }
    }

    private fun openResultScreen() {
        val timeUsed = ((System.currentTimeMillis() - startTimeMillis) / 1000).toInt()

        val intent = Intent(this, ResultActivity::class.java)
        intent.putExtra("score", score)
        intent.putExtra("total", questions.size)
        intent.putExtra("time_used", timeUsed)
        intent.putExtra("questions", ArrayList(questions))

        startActivity(intent)
        finish()
    }

    private fun setOptionsEnabled(enabled: Boolean) {
        binding.btnOption1.isEnabled = enabled
        binding.btnOption2.isEnabled = enabled
        binding.btnOption3.isEnabled = enabled
        binding.btnOption4.isEnabled = enabled
    }

    override fun onDestroy() {
        super.onDestroy()
        countDownTimer?.cancel()
    }
}