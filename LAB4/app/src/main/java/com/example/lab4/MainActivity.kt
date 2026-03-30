package com.example.lab4



import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.*

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        testCoroutines()
    }

    private fun testCoroutines() {

        println("Bắt đầu GlobalScope...")
        val job: Job = GlobalScope.launch {
            val output = getValue()
            println("Kết quả GlobalScope: $output")
        }


        println("Bắt đầu runBlocking...")
        runBlocking {
            val output = getValue()
            println("Kết quả runBlocking: $output")
        }


        GlobalScope.launch {

            val deferredResult = async {
                getValue()
            }

            val output = deferredResult.await()
            println("Kết quả Async/Await là: $output")
        }
    }


    suspend fun getValue(): Double {
        delay(1000)
        return 5.5
    }

    suspend fun processValue() {
        val value = getValue()
        println("Đã xử lý: ${value * 2}")
    }
}