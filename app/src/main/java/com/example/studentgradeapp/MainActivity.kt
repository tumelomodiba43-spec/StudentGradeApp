package com.example.studentgradeapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    lateinit var txtStudentNo : EditText
    lateinit var txtName: EditText
    lateinit var txtAge: EditText
    lateinit var txtSubject: EditText
    lateinit var txtMarks: EditText
    lateinit var btnEvaluate : Button
    lateinit var txtResult: TextView
    lateinit var btnClear: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        txtStudentNo = findViewById(R.id.txtStudentNo)
        txtName = findViewById(R.id.txtName)
        txtAge = findViewById(R.id.txtAge)
        txtSubject = findViewById(R.id.txtSubject)
        txtMarks = findViewById(R.id.txtMarks)
        txtResult = findViewById(R.id.txtResult)

        btnClear=findViewById(R.id.btnClear)
        btnEvaluate = findViewById(R.id.btnEvaluate)

        btnClear.setOnClickListener{
            txtSubject.text.clear()
            txtStudentNo.text.clear()
            txtAge.text.clear()
            txtMarks.text.clear()
            txtName.text.clear()
            txtResult.text = ""
        }


        btnEvaluate.setOnClickListener {
            val studentNo = txtStudentNo.text.toString()
            val name = txtName.text.toString()
            val ageText = txtAge.text.toString()
            val subject = txtSubject.text.toString()
            val markText = txtMarks.text.toString()

            if (studentNo.isEmpty() || name.isEmpty() || ageText.isEmpty() || subject.isEmpty() || markText.isEmpty()) {
                txtResult.text = "Please fill all fields"
            } else {
                val age = ageText.toIntOrNull()
                if (age == null || age <= 0) {
                    txtResult.text = "Enter a valid age"
                } else {
                    val mark = markText.toIntOrNull()
                    if (mark == null || mark < 0.0 || mark > 100.0) {
                        txtResult.text = "Enter a valid mark between 0 and 100"
                    } else {
                        val grade: String
                        if (mark >= 90.0) {
                            grade = "A"
                        } else if (mark >= 80.0) {
                            grade = "B"
                        } else if (mark >= 70.0) {
                            grade = "C"
                        } else if (mark >= 60.0) {
                            grade = "D"
                        } else if (mark >= 50.0) {
                            grade = "E"
                        } else {
                            grade = "F"
                        }

                        txtResult.text =
                                "Student No: " + studentNo + "\n" +
                                "Name: " + name + "\n" +
                                "Age: " + ageText + "\n" +
                                        "Subject:" + subject + "\n" +
                                        "Mark obtained :" + markText + "\n" +
                            "Grade:" + grade
                    }
                }
            }
        }




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}