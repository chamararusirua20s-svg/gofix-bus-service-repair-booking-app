package com.example.gofix

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ask_login_signup : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ask_login_signup)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->





            val button2 = findViewById<Button>(R.id.button2)
            button2.setOnClickListener {
                val intent = Intent(this, login::class.java)
                startActivity(intent)
                finish()
            }


            val button = findViewById<Button>(R.id.button)
            button.setOnClickListener {
                val intent = Intent(this, signup::class.java)
                startActivity(intent)
                finish()
            }




            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}