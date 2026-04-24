package com.example.tracker

import android.app.DatePickerDialog
import android.icu.util.Calendar
import data.database.AppDatabase
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.tracker.data.Expense
import com.example.tracker.data.MonthlyGoal
import kotlinx.coroutines.launch

class Expenses : AppCompatActivity() {

    // global declarations


    private lateinit var editTextText3: EditText
    private lateinit var editTextNumber: EditText
    private lateinit var editTextDate: EditText
    private lateinit var editTextText4: EditText
    private lateinit var button8: Button
    private lateinit var button9: Button

    private lateinit var editTextNumber2: EditText
    private lateinit var editTextNumber3: EditText
    private lateinit var button10: Button
    private lateinit var db: AppDatabase
    private var selectedPhotoUri: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_expenses)
        // room database
        db = AppDatabase.getDatabase(this)

        // typecasting

        editTextText3 = findViewById(R.id.editTextText3)
        editTextNumber = findViewById(R.id.editTextNumber)
        editTextDate = findViewById(R.id.editTextDate)
        editTextText4 = findViewById(R.id.editTextText4)
        button8 = findViewById(R.id.button8)
        button9 = findViewById(R.id.button9)

        editTextNumber2 = findViewById(R.id.editTextNumber2)
        editTextNumber3 = findViewById(R.id.editTextNumber3)
        button10 = findViewById(R.id.button10)

        editTextDate.setOnClickListener {
            showDatePicker()
        }
        button8.setOnClickListener {

        }
        button9.setOnClickListener {
            saveExpense()
        }
        button10.setOnClickListener {
            saveGoals()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun saveExpense() {
        val category = editTextText3.text.toString().trim()
        val amountText = editTextNumber.text.toString().trim()
        val date = editTextDate.text.toString().trim()
        val description = editTextText4.text.toString().trim()

        if (category.isEmpty() || amountText.isEmpty() || date.isEmpty() || description.isEmpty()) {
            Toast.makeText(this, "please fill in all the required fields", Toast.LENGTH_SHORT)
                .show()
            return
        }
        val amount = amountText.toDoubleOrNull()

        if (amount == null) {
            Toast.makeText(this, "please fill in all the required fields", Toast.LENGTH_SHORT)
                .show()
            return
        }
        val expense = Expense(
            category = category,
            amount = amount,
            date = date,
            description = description,
            photoUri = selectedPhotoUri


        )
        lifecycleScope.launch {
            db.expenseDao().insertExpense(expense)

            runOnUiThread {
                Toast.makeText(this@Expenses, "expenses saved sucessfully", Toast.LENGTH_SHORT).show()

                editTextText3.text.clear()
                editTextNumber.text.clear()
                editTextDate.text.clear()
                editTextText4.text.clear()
                selectedPhotoUri = null
            }


        }
    }
    private fun saveGoals()
    {
val minText = editTextNumber2.text.toString().trim()
        val maxText = editTextNumber3.text.toString().trim()

        if(minText.isEmpty()|| maxText.isEmpty()){
            Toast.makeText(this,"please enter both min and max goals", Toast.LENGTH_SHORT).show()
            return
        }

        val minGoal = minText.toDoubleOrNull()
        val maxGoal= maxText.toDoubleOrNull()

        if (minGoal == null || maxGoal == null)
        {
            Toast.makeText(this,"please enter valid goal amounts", Toast.LENGTH_SHORT).show()
            return
        }

        if(minGoal > maxGoal){
            Toast.makeText(this,"minimum goal cannot be greater than maximum goal", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch {

            val existingGoal = db.monthlyGoal().getGoal()

            if(existingGoal == null) {
                val newGoal = MonthlyGoal(
                    minGoal = minGoal,
                    maxGoal = maxGoal
                )
                db.monthlyGoal().insertGoal(newGoal)
            }else{
                val updatedGoal = existingGoal.copy(
                    minGoal = minGoal,
                    maxGoal = maxGoal
                )
           db.monthlyGoal().updateGoal(updatedGoal)
            }

            runOnUiThread {
                Toast.makeText(this@Expenses, "goals saved successfully", Toast.LENGTH_SHORT).show()
                editTextNumber2.text.clear()
                editTextNumber3.text.clear()
            }
        }
    }
    private fun showDatePicker(){
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(
            this,
            {_, selectedYear, selectedMonth, selectedDay ->

                val formattedMonth = String.format("%02d", selectedMonth + 1)
                val formattedDay = String.format("%02d", selectedDay)

                val selectedDate = "$selectedYear - $formattedMonth - $formattedDay"
                editTextDate.setText(selectedDate)

            },
            year,
            month,
            day

        )
        datePickerDialog.show()
    }

}