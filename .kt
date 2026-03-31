package com.example.studentregistrationapplication

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etStudentName: EditText
    private lateinit var etAge: EditText
    private lateinit var radioGroupGender: RadioGroup
    private lateinit var actvCourse: AutoCompleteTextView
    private lateinit var btnSubmit: Button
    private lateinit var tvDisplay: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        etStudentName = findViewById(R.id.etStudentName)
        etAge = findViewById(R.id.etAge)
        radioGroupGender = findViewById(R.id.radioGroupGender)
        actvCourse = findViewById(R.id.actvCourse)
        btnSubmit = findViewById(R.id.btnSubmit)
        tvDisplay = findViewById(R.id.tvDisplay)

        // Set up AutoCompleteTextView with course options
        val courses = arrayOf(
            "Computer Science",
            "Information Technology",
            "Business Administration",
            "Engineering",
            "Mathematics",
            "Physics",
            "Chemistry",
            "Biology",
            "Psychology",
            "Economics"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, courses)
        actvCourse.setAdapter(adapter)

        // Set submit button click listener
        btnSubmit.setOnClickListener {
            submitForm()
        }
    }

    private fun submitForm() {
        // Get student name
        val studentName = etStudentName.text.toString().trim()

        // Get age
        val age = etAge.text.toString().trim()

        // Get gender
        val selectedGenderId = radioGroupGender.checkedRadioButtonId
        val gender = if (selectedGenderId != -1) {
            findViewById<RadioButton>(selectedGenderId).text.toString()
        } else {
            "Not specified"
        }

        // Get course
        val course = actvCourse.text.toString().trim()

        // Validate inputs
        if (studentName.isEmpty()) {
            etStudentName.error = "Name is required"
            etStudentName.requestFocus()
            return
        }

        if (age.isEmpty()) {
            etAge.error = "Age is required"
            etAge.requestFocus()
            return
        }

        if (selectedGenderId == -1) {
            Toast.makeText(this, "Please select gender", Toast.LENGTH_SHORT).show()
            return
        }

        if (course.isEmpty()) {
            actvCourse.error = "Course is required"
            actvCourse.requestFocus()
            return
        }

        // Prepare display text
        val displayText = """
            Student Information:
            
            Name: $studentName
            Age: $age
            Gender: $gender
            Course: $course
        """.trimIndent()

        // Show in TextView
        tvDisplay.text = displayText
        tvDisplay.visibility = View.VISIBLE

        // Show in Toast
        Toast.makeText(this, "Registration Successful!\n$displayText", Toast.LENGTH_LONG).show()

        // Clear form (optional)
        // clearForm()
    }

    private fun clearForm() {
        etStudentName.text?.clear()
        etAge.text?.clear()
        radioGroupGender.clearCheck()
        actvCourse.text?.clear()
        tvDisplay.visibility = View.GONE
    }
}
