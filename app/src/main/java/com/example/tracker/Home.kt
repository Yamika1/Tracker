package com.example.tracker

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Home : AppCompatActivity() {

    // global declarations

    private lateinit var textView3: TextView
    private lateinit var textView4: EditText
    private lateinit var button5: EditText
    private lateinit var button7: Button
    private lateinit var button6: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        // typecasting

        button5 = findViewById(R.id.button5)
        button7 = findViewById(R.id.button7)
        button6 = findViewById(R.id.button6)

        button5.setOnClickListener {
            Toast.makeText(this,"Open the expense screen", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, Expenses::class.java)
            startActivity(intent)
        }
        button7.setOnClickListener {
            Toast.makeText(this,"Open the expense screen", Toast.LENGTH_SHORT).show()
            val intent = Intent(this,Reports::class.java)
            startActivity(intent)
        }
        button6.setOnClickListener {
            Toast.makeText(this,"Open the expense screen", Toast.LENGTH_SHORT).show()

        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}