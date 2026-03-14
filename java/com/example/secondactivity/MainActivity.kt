package com.example.secondactivity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editUsername = findViewById<EditText>(R.id.editUsername)
        val editPassword = findViewById<EditText>(R.id.editPassword)
        val buttonLogin = findViewById<Button>(R.id.buttonLogin)

        buttonLogin.setOnClickListener {
            val username = editUsername.text.toString()
            val password = editPassword.text.toString()

            // Егер логин мен құпия сөз бос болмаса ғана келесі бетке өткіземіз
            if (username.isNotEmpty() && password.isNotEmpty()) {
                val intent = Intent(this, FeedActivity::class.java)
                intent.putExtra("USERNAME", username) // Есімді сақтап аламыз
                startActivity(intent)
            } else {
                // Қатенің алдын алу: Бос болса, экранның астынан ескерту шығады
                Toast.makeText(this, "Барлық өрістерді толтырыңыз!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}