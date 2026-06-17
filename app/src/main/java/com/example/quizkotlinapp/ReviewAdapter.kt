package com.example.quizkotlinapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.quizkotlinapp.databinding.ItemReviewQuestionBinding

class ReviewAdapter(
    private val questions: List<Question>
) : RecyclerView.Adapter<ReviewAdapter.ReviewViewHolder>() {

    inner class ReviewViewHolder(
        private val binding: ItemReviewQuestionBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(question: Question, position: Int) {
            val selectedIndex = question.selectedAnswerIndex

            val userAnswer = if (selectedIndex != null && selectedIndex in question.options.indices) {
                question.options[selectedIndex]
            } else {
                "Không trả lời"
            }

            val correctAnswer = question.options[question.correctAnswerIndex]
            val isCorrect = selectedIndex == question.correctAnswerIndex

            binding.tvReviewQuestion.text = "Câu ${position + 1}: ${question.question}"
            binding.tvReviewUserAnswer.text = "Bạn chọn: $userAnswer ${if (isCorrect) "✅" else "❌"}"
            binding.tvReviewCorrectAnswer.text = "Đáp án đúng: $correctAnswer"
            binding.tvReviewExplanation.text = "Giải thích: ${question.explanation}"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReviewViewHolder {
        val binding = ItemReviewQuestionBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ReviewViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ReviewViewHolder, position: Int) {
        holder.bind(questions[position], position)
    }

    override fun getItemCount(): Int = questions.size
}