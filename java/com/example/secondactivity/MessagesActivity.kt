package com.example.secondactivity

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MessagesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_messages)

        val btnBack = findViewById<Button>(R.id.buttonBackToFeed)
        btnBack.setOnClickListener {
            finish() // Алдыңғы бетке (Feed) оралу
        }
    }
}