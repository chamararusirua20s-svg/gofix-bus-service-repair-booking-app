package com.example.gofix

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class forget_password2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_forget_password2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->


            val btn = findViewById<Button>(R.id.btn_next_email)
            btn.setOnClickListener {
                val intent = Intent(this, forget_password3::class.java)
                startActivity(intent)
                finish()
            }




            val btn1 = findViewById<Button>(R.id.btn_back_login)
            btn1.setOnClickListener {
                val intent = Intent(this, forget_password::class.java)
                startActivity(intent)
                finish()
            }



            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}