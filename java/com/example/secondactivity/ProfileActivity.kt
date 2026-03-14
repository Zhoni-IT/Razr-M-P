package com.example.secondactivity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val textProfileName = findViewById<TextView>(R.id.textProfileName)
        val buttonToSettings = findViewById<Button>(R.id.buttonToSettings)

        // Алдыңғы беттен келген есімді алу
        val userName = intent.getStringExtra("USERNAME")
        if (userName != null) {
            textProfileName.text = userName
        }

        // 4-ші бетке (Баптаулар) өту
        buttonToSettings.setOnClickListener {
            val intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
        }
    }
}