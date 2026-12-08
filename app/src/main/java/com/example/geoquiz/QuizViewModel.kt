package com.example.geoquiz

import android.util.Log
import androidx.lifecycle.ViewModel

private const val TAG = "QuizViewModel"

class QuizViewModel : ViewModel() {

    var currentIndex = 0

    private val questionBank = listOf(
        Question(R.string.question_australia, true),
        Question(R.string.question_oceans, true),
        Question(R.string.question_mideast, false),
        Question(R.string.question_africa, false),
        Question(R.string.question_americas, true),
        Question(R.string.question_asia, true)
    )

    private val answered = BooleanArray(questionBank.size)
    private var correctCount = 0

    val currentQuestionAnswer: Boolean
        get() = questionBank[currentIndex].answer

    val currentQuestionText: Int
        get() = questionBank[currentIndex].textResId

    val isCurrentAnswered: Boolean
        get() = answered[currentIndex]

    val allAnswered: Boolean
        get() {
            for (item in answered) {
                if (!item) {
                    return false
                }
            }
            return true
        }

    val percent: Double
        get() = correctCount * 100.0 / questionBank.size

    init {
        Log.d(TAG, "ViewModel instance created")
    }

    override fun onCleared() {
        super.onCleared()
        Log.d(TAG, "ViewModel instance about to be destroyed")
    }

    fun moveToNext() {
        currentIndex = (currentIndex + 1) % questionBank.size
    }

    fun moveToPrev() {
        currentIndex = (currentIndex - 1 + questionBank.size) % questionBank.size
    }

    fun saveAnswer(userAnswer: Boolean) {
        if (answered[currentIndex]) {
            return
        }
        answered[currentIndex] = true
        if (userAnswer == currentQuestionAnswer) {
            correctCount++
        }
    }
}
