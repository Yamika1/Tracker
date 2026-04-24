package com.example.tracker

import android.app.DatePickerDialog
import android.icu.util.Calendar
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
import data.database.AppDatabase
import kotlinx.coroutines.launch
import kotlin.toString

class Reports : AppCompatActivity() {

    // global declarations

    private lateinit var editTextDate2: EditText
    private lateinit var editTextDate3: EditText
    private lateinit var button11: Button
    private lateinit var textView8: TextView
    private lateinit var textView9: TextView
    private lateinit var db : AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_reports)

        db = AppDatabase.getDatabase(this)

        editTextDate2= findViewById(R.id.editTextDate2)
        editTextDate3 = findViewById(R.id.editTextDate3)
        button11 = findViewById(R.id.button11)
        textView8= findViewById(R.id.textView8)
        textView9= findViewById(R.id.textView9)


        editTextDate2.setOnClickListener {
            showStartDatePicker()
        }
        editTextDate3.setOnClickListener {
            showEndDatePicker()
        }
        button11.setOnClickListener {
            FilterExpenses()
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    private fun FilterExpenses() {
        val startDate = editTextDate2.text.toString()
        val endDate = editTextDate3.text.toString()

        if(startDate.isEmpty() || endDate.isEmpty()){
            Toast.makeText(this,"please enter both start and end dates", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch{
            val filteredExpenses = db.expenseDao().getExpensesBetweenDates(startDate,endDate)
            if(filteredExpenses.isEmpty()){

                runOnUiThread{
                    textView8.text = "no expenses found for the selected period"
                    textView9.text= "Total: R0.00"


                }
                return@launch
            }
            var resultsText = " "
            var totalAmount = 0.0

            for (expense in filteredExpenses)
            {
                resultsText += "Category: ${expense.category}\n"
                resultsText += "Amount: ${expense.amount}\n"
                resultsText += "Date: ${expense.amount}\n"
                resultsText += "Description: ${expense.amount}\n"

            }
            textView8.text = resultsText
            textView9.text = "Toatl: R%.2f".format(totalAmount)
        }
    }
    private fun showStartDatePicker()
    {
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
                editTextDate2.setText(selectedDate)

            },
            year,
            month,
            day

        )
        datePickerDialog.show()
    }


    private fun showEndDatePicker()
    {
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
                editTextDate3.setText(selectedDate)

            },
            year,
            month,
            day

        )
        datePickerDialog.show()
    }
    }

