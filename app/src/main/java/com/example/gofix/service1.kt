package com.example.gofix

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class service1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_service1)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->

            val la1 = findViewById<LinearLayout>(R.id.la1)
            la1.setOnClickListener {
                val intent = Intent(this, service2::class.java)
                startActivity(intent)
                finish()
            }


            val la2 = findViewById<LinearLayout>(R.id.la2)
            la1.setOnClickListener {
                val intent = Intent(this, service2::class.java)
                startActivity(intent)
                finish()
            }





            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}