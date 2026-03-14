package com.example.secondactivity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val buttonLogout = findViewById<Button>(R.id.buttonLogout)

        buttonLogout.setOnClickListener {
            // MainActivity-ге қайту үшін Intent құру
            val intent = Intent(this, MainActivity::class.java)

            // Барлық алдыңғы Activity-лерді тазалау (Back stack-ті өшіру)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intent)
            finish() // Осы бетті де жабу
        }
    }
}