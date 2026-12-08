package com.example.testingapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val inputName = findViewById<EditText>(R.id.input_name)
        val submitButton = findViewById<Button>(R.id.submit_button)
        val messageText = findViewById<TextView>(R.id.message)
        submitButton.setOnClickListener {
            val name = inputName.text.toString().trim()
            if (name.isEmpty()) {
                messageText.text = "Success!"
            } else {
                messageText.text = "Success! Halo, $name"
            }
        }
    }
}