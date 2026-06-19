package com.example.gofix

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class notification1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_notification1)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->






            val homeN = findViewById<LinearLayout>(R.id.homeN)
            homeN.setOnClickListener {
                val intent = Intent(this, home::class.java)
                startActivity(intent)
                finish()
            }



            val notificationN = findViewById<LinearLayout>(R.id.notificationN)
            notificationN.setOnClickListener {
                val intent = Intent(this, notification1::class.java)
                startActivity(intent)
                finish()
            }


            val activitiesN = findViewById<LinearLayout>(R.id.activitiesN)
            activitiesN.setOnClickListener {
                val intent = Intent(this, activities::class.java)
                startActivity(intent)
                finish()
            }



            val userN = findViewById<LinearLayout>(R.id.userN)
            userN.setOnClickListener {
                val intent = Intent(this, profile::class.java)
                startActivity(intent)
                finish()
            }



            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}