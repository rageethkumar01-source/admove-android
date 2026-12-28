
package com.admove.app

import android.os.Bundle
import android.util.Patterns
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.admovee.R

class RegisterActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPhone: EditText
    private lateinit var etPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var spAccountType: Spinner
    private lateinit var btnRegister: Button
    private lateinit var tvLogin: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etPhone = findViewById(R.id.etPhone)
        etPassword = findViewById(R.id.etPassword)
        etConfirmPassword = findViewById(R.id.etConfirmPassword)
        spAccountType = findViewById(R.id.spAccountType)
        btnRegister = findViewById(R.id.btnRegister)
        tvLogin = findViewById(R.id.tvLogin)

        // Account types

        val accountTypes = arrayOf(
            "Select Account Type",
            "Advertiser",
            "Customer"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            accountTypes
        )

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spAccountType.adapter = adapter

        // Registration button

        btnRegister.setOnClickListener {
            validateRegistration()
        }

        // Navigate to login

        tvLogin.setOnClickListener {
            finish()
        }
    }

    private fun validateRegistration() {

        val name = etName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val phone = etPhone.text.toString().trim()
        val password = etPassword.text.toString()
        val confirmPassword = etConfirmPassword.text.toString()

        val accountType = spAccountType.selectedItem.toString()

        if (name.isEmpty()) {
            etName.error = "Enter your full name"
            return
        }

        if (email.isEmpty() ||
            !Patterns.EMAIL_ADDRESS.matcher(email).matches()
        ) {
            etEmail.error = "Enter a valid email address"
            return
        }

        if (phone.isEmpty() ||
            !android.util.Patterns.PHONE.matcher(phone).matches()
        ) {
            etPhone.error = "Enter a valid phone number"
            return
        }

        if (accountType == "Select Account Type") {
            Toast.makeText(
                this,
                "Select your account type",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        if (password.length < 8) {
            etPassword.error = "Password must have at least 8 characters"
            return
        }

        if (password != confirmPassword) {
            etConfirmPassword.error = "Passwords do not match"
            return
        }

        Toast.makeText(
            this,
            "Registration form validated. API integration pending.",
            Toast.LENGTH_LONG
        ).show()
    }
}
