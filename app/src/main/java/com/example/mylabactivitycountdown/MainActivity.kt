package com.example.mylabactivitycountdown

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private val TAG = "MAIN"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val input = findViewById<EditText>(R.id.editTextNumber)
        val button = findViewById<Button>(R.id.button)
        button.setOnClickListener{
            val text = input.text?.toString()?.trim()
            val seconds = text?.toIntOrNull()
            if (seconds == null || seconds < 0){
                Log.w(TAG, "Invalid seconds")
                input.error = "Enter a non-negative integer"
                return@setOnClickListener
            }
            val intent = Intent(this, myService::class.java)
                .putExtra(myService.EXTRA_SECONDS,seconds)
            startService(intent)
        }

    }
}