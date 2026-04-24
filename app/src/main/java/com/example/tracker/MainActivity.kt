package com.example.tracker

import data.database.AppDatabase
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
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    // global variables

    private lateinit var textView: TextView
    private lateinit var editTextTextPassword: EditText
    private lateinit var editTextText: EditText
    private lateinit var button: Button
    private lateinit var button3: Button
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        // room database
        db = AppDatabase.getDatabase(this)

        // typecasting
        textView = findViewById(R.id.textView)
        editTextTextPassword = findViewById(R.id.editTextTextPassword)
        editTextText = findViewById(R.id.editTextText)
        button = findViewById(R.id.button)
        button3 = findViewById(R.id.button3)

        button.setOnClickListener {
            loginUser()
        }

        button3.setOnClickListener {
            val intent = Intent(this, Register::class.java)
            startActivity(intent)

        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    private fun loginUser(){

        val userName = editTextText.text.toString().trim()
        val password = editTextTextPassword.text.toString().trim()

        if(userName.isEmpty() || password.isEmpty()){
            Toast.makeText(this,"please enter both username and password", Toast.LENGTH_SHORT).show()
            return


        }

        lifecycleScope.launch {
            // check if the user exists with the matching username and password
             val foundUser = db.userDao().loginUser(userName,password)

            runOnUiThread{
                if(foundUser != null) {
                    // if the user is found -> login successful
                    Toast.makeText(this@MainActivity, "Login Successful", Toast.LENGTH_SHORT).show()

                    // go to the home screen once successful
                    openHomePage(foundUser.userName)
                }else{
                    Toast.makeText(this@MainActivity,"invalid username or password.please try again",
                        Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
    private fun openHomePage(userName:String){
        val intent = Intent(this,Home::class.java)
   startActivity(intent)
        finish()
    }
}