package com.example.prac


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.viewModels
import androidx.lifecycle.ViewModel

class GameViewModel : ViewModel() {
}

class MainActivity : AppCompatActivity() {

    companion object {
        const val LETTER = "letter"
    }

    private var _currentScrambledWord = "test"
    val currentScrambledWord: String
        get() = _currentScrambledWord

    private val viewModel: GameViewModel by viewModels()

    private lateinit var currentWord: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        currentWord = "Xin chào Android"

        val letterId = intent?.extras?.getString(LETTER)?.toString()

        val triple: (Int) -> Int = { a: Int -> a * 3 }

        println("Kết quả chạy thử: ${triple(5)}")
        println("Từ hiện tại: $currentWord")
    }
}