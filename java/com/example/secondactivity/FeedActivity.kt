package com.example.secondactivity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class FeedActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_feed)

        val textWelcome = findViewById<TextView>(R.id.textWelcome)
        val buttonToProfile = findViewById<Button>(R.id.buttonToProfile)
        val buttonToMessages = findViewById<Button>(R.id.buttonToMessages)


        // 1-беттен келген "USERNAME" дерегін алу
        val userName = intent.getStringExtra("USERNAME")

        // Есімді сәлемдесу мәтініне қосу
        if (userName != null) {
            textWelcome.text = "Сәлем, $userName! 👋"
        }

        // Профиль бетіне (3-бет) өту
        buttonToProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            // Профиль бетіне де есімді жіберуге болады
            intent.putExtra("USERNAME", userName)
            startActivity(intent)
        }

        buttonToMessages.setOnClickListener {
            val intent = Intent(this, MessagesActivity::class.java)
            startActivity(intent)
        }
    }
}