package com.example.eventpracticeapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etName: EditText = findViewById(R.id.etName)
        val etAge: EditText = findViewById(R.id.etAge)
        val btnSubmit: Button = findViewById(R.id.btnSubmit)
        val tvOutput: TextView = findViewById(R.id.tvOutput)
        val root: View = findViewById(R.id.root)

        btnSubmit.setOnClickListener {
            val name = etName.text.toString().trim()
            val ageInput = etAge.text.toString().trim()

            if (name.isEmpty() || ageInput.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            try {
                val age = ageInput.toInt()
                tvOutput.text = "Hello, $name! You are $age years old."
                Snackbar.make(root, "Submitted successfully", Snackbar.LENGTH_SHORT).show()
            } catch (e: NumberFormatException) {
                Toast.makeText(this, "Invalid age. Enter a number.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
