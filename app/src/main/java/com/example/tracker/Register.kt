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
import com.example.tracker.data.User
import kotlinx.coroutines.launch

class Register : AppCompatActivity() {


    // global declarations
    // these variables are declared globally so we can use them in multiple functions

    private lateinit var textView2: TextView
    private lateinit var editTextText2: EditText
    private lateinit var editTextTextPassword2: EditText
    private lateinit var editTextTextPassword3: EditText
    private lateinit var button2: Button
    private lateinit var button4: Button
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_page2)


        // typecasting [ connecting to XML document to kotlin]
        textView2 = findViewById(R.id.textView2)
        editTextTextPassword2 = findViewById(R.id.editTextTextPassword2)
        editTextText2 = findViewById(R.id.editTextText2)
        editTextTextPassword3 = findViewById(R.id.editTextTextPassword3)
        button2 = findViewById(R.id.button2)
        button4 = findViewById(R.id.button4)

        // initialize the database
        db = AppDatabase.getDatabase(this) // initializing the database


        addDefaultUser() //function to add a default user

        // button click event
        // when the user clicks the register button, it will activate the code within

        button2.setOnClickListener {
            registerUser()
        }
        button4.setOnClickListener {
            openLoginScreen()
       }


        // button for when the users already have an account

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }


    // function to handle the logic when a user registers
    private fun registerUser() {
        // get the input fields and remove extra spaces
        val userName = editTextText2.text.toString().trim()
        val password = editTextTextPassword2.text.toString().trim()
        val confirmPassword = editTextTextPassword3.text.toString().trim()

        if (userName.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            Toast.makeText(this, "please fill in all the fields", Toast.LENGTH_SHORT).show()
            return // stops function if the validation fails

        }

        // checks if password returns
        if (password != confirmPassword) {
            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()

        }

        lifecycleScope.launch {

           val existingUser = db.userDao().getUserByUsername(userName)


            if (existingUser != null) {
                //if user exists,show message on screen
                runOnUiThread {
                    Toast.makeText(this@Register, "Username already exists", Toast.LENGTH_SHORT)
                        .show()
                }
            }
            else{
                //if user does not exist, create a new user object

                val newUser = User(
                    userName = userName,
                    password = password
                )

                //insert new user into the database
                db.userDao().insertUser(newUser)

                //show success message and move to login page
                runOnUiThread {
                    Toast.makeText(this@Register, "Registration successful", Toast.LENGTH_SHORT).show()

                    clearFields()
                    openLoginScreen()
                }
            }


        }
    }
    // this function ensures that there is always an admin user
    private fun addDefaultUser(){
        lifecycleScope.launch {
            //check if admin already exists
            var existingUser = db.userDao().getUserByUsername("admin")
            if(existingUser == null){
                // if not, insert the default admin user
                db.userDao().insertUser(
                    User(userName = "admin", password= "1234")
                )
            }
        }
    }
    private fun clearFields(){

val intent = Intent(this, MainActivity::class.java)
startActivity(intent)
        finish() // closes the current screen
    }

    private fun openLoginScreen(){
        editTextText2.text.clear()
        editTextTextPassword2.text.clear()
        editTextTextPassword3.text.clear()
    }
}