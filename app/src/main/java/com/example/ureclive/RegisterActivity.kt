package com.example.ureclive

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val registerButton: Button = findViewById(R.id.registerButton)

        registerButton.setOnClickListener {
            // TODO: Here you would save the user's details (name, email, etc.)

            // 1. Mark the user as registered
            val sharedPrefs = getSharedPreferences("AppPrefs", Context.MODE_PRIVATE)
            with(sharedPrefs.edit()) {
                putBoolean("isUserRegistered", true)
                apply() // Use apply() for asynchronous saving
            }

            // 2. Go to MainActivity
            val intent = Intent(this, MainActivity::class.java)
            // Add flags to clear the back stack so the user can't go back to the register screen
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}
