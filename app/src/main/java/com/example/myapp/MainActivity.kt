package com.example.myapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var clickCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val messageText = findViewById<TextView>(R.id.messageText)
        val clickButton = findViewById<Button>(R.id.clickButton)

        clickButton.setOnClickListener {
            clickCount++
            messageText.text = "Você clicou $clickCount vez(es)!"
        }
    }
}
