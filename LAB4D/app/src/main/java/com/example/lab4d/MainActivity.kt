package com.example.lab4d


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

enum class Direction {
    NORTH, SOUTH, WEST, EAST
}

object DataProviderManager {
    fun getAppName(): String {
        return "Ứng dụng Lab 4"
    }
}

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        testEnum()
        testObject()
        testException()
    }

    private fun testEnum() {
        println("--- Bắt đầu Test Enum ---")

        val currentDirection = Direction.NORTH
        println("Hướng hiện tại là: $currentDirection")

        when (currentDirection) {
            Direction.NORTH -> println("Bạn đang đi về phía Bắc")
            Direction.SOUTH -> println("Bạn đang đi về phía Nam")
            Direction.WEST -> println("Bạn đang đi về phía Tây")
            Direction.EAST -> println("Bạn đang đi về phía Đông")
        }
    }

    private fun testObject() {
        println("--- Bắt đầu Test Object ---")

        val name = DataProviderManager.getAppName()
        println("Tên App lấy từ Object: $name")
    }

    private fun testException() {
        println("--- Bắt đầu Test Exception ---")

        try {
            val tuSo = 10
            val mauSo = 0
            val ketQua = tuSo / mauSo

            println("Kết quả là: $ketQua")

        } catch (e: Exception) {
            println("Đã bắt được lỗi ngoại lệ: ${e.message}")
            println("Lỗi: Không thể chia một số cho 0!")
        }
    }
}