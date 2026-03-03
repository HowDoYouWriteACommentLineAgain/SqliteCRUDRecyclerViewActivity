package com.example.genson

import android.database.Cursor
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHelper = DatabaseHelper(this)

        val etFirstName = findViewById<EditText>(R.id.etFirstName)
        val etLastName = findViewById<EditText>(R.id.etLastName)
        val etAge = findViewById<EditText>(R.id.etAge)
        val etGender = findViewById<EditText>(R.id.etGender)
        val etCourse = findViewById<EditText>(R.id.etCourse)
        val etYearLevel = findViewById<EditText>(R.id.etYearLevel)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val etAddress = findViewById<EditText>(R.id.etAddress)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnView = findViewById<Button>(R.id.btnView)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        // Add User
        btnAdd.setOnClickListener {
            val firstName = etFirstName.text.toString()
            val lastName = etLastName.text.toString();
            val age = etAge.text.toString();
            val gender = etGender.text.toString();
            val course = etCourse.text.toString();
            val yearLevel = etYearLevel.text.toString();
            val email = etEmail.text.toString();
            val phone = etPhone.text.toString();
            val address = etAddress.text.toString();

            if (firstName.isNotEmpty() && email.isNotEmpty()) {
                val result = dbHelper.insertUser(firstName, lastName, age, gender, course, yearLevel, email, phone, address)
                if (result != -1L) {
                    Toast.makeText(this, "User Added", Toast.LENGTH_SHORT).show()
                    etFirstName.text.clear()
                    etEmail.text.clear()
                } else {
                    Toast.makeText(this, "Error Adding User", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show()
            }
        }

        // View Users
        btnView.setOnClickListener {
            val cursor: Cursor = dbHelper.getAllUsers()
            val stringBuilder = StringBuilder()
            if (cursor.count > 0) {
                while (cursor.moveToNext()) {
//                    val id = cursor.getInt(0)
//                    val name = cursor.getString(1)
//                    val email = cursor.getString(2)
//                    stringBuilder.append("ID: $id\nName: $name\nEmail: $email\n\n")

                    val id = cursor.getInt(0)
                    val firstName = cursor.getString(1)
                    val lastName = cursor.getString(2)
                    val age = cursor.getString(3)
                    val gender = cursor.getString(4)
                    val course = cursor.getString(5)
                    val yearLevel = cursor.getString(6)
                    val email = cursor.getString(7)
                    val phone = cursor.getString(8)
                    val address = cursor.getString(9)

                    stringBuilder.append("ID: $id\n -- Name: $firstName $lastName\n -- Age: $age\n -- Gender: $gender\n -- Course: $course\n -- Year Level: $yearLevel\n -- Email: $email\n -- Phone: $phone\n -- Address: $address\n\n")
                }
                tvResult.text = stringBuilder.toString()
            } else {
                tvResult.text = "No users found"
            }
            cursor.close()
        }
    }
}
