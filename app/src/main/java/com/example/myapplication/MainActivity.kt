package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val btnEncriptar = findViewById<Button>(R.id.btnEncriptar)
        val btnDesencriptar = findViewById<Button>(R.id.btnDesencriptar)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnEncriptar.setOnClickListener {
            startActivity(Intent(this, EncriptarActivity::class.java))
        }

        btnDesencriptar.setOnClickListener {
            startActivity(Intent(this, DesencriptarActivity::class.java))
        }
    }
}