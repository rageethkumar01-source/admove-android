
package com.admove.app

import android.os.Bundle
import android.content.Intent
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import android.text.method.PasswordTransformationMethod
import android.text.method.HideReturnsTransformationMethod
import androidx.appcompat.app.AppCompatActivity
import com.example.admovee.R

class LoginActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var tvShowPassword: TextView
    private lateinit var tvForgotPassword: TextView
    private lateinit var tvRegister: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_login)

        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        tvShowPassword = findViewById(R.id.tvShowPassword)
        tvForgotPassword = findViewById(R.id.tvForgotPassword)
        tvRegister = findViewById(R.id.tvRegister)

        openRegistration()
        setupPasswordVisibility()
        setupLogin()
        setupForgotPassword()
    }

    // Open Registration Page
    private fun openRegistration() {

        tvRegister.setOnClickListener {

            val intent = Intent(
                this,
                RegisterActivity::class.java
            )

            startActivity(intent)
        }
    }

    // Show and Hide Password
    private fun setupPasswordVisibility() {

        tvShowPassword.setOnClickListener {

            if (etPassword.transformationMethod
                        is PasswordTransformationMethod) {

                etPassword.transformationMethod =
                    HideReturnsTransformationMethod.getInstance()

                tvShowPassword.text = "Hide Password"

            } else {

                etPassword.transformationMethod =
                    PasswordTransformationMethod.getInstance()

                tvShowPassword.text = "Show Password"
            }

            etPassword.setSelection(etPassword.text.length)
        }
    }

    // Login Validation
    private fun setupLogin() {

        btnLogin.setOnClickListener {

            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()

            if (email.isEmpty()) {

                etEmail.error = "Enter email address"

            } else if (!android.util.Patterns.EMAIL_ADDRESS
                    .matcher(email).matches()) {

                etEmail.error = "Enter valid email address"

            } else if (password.isEmpty()) {

                etPassword.error = "Enter password"

            } else {

                Toast.makeText(
                    this,
                    "Login API integration pending",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    // Forgot Password
    private fun setupForgotPassword() {

        tvForgotPassword.setOnClickListener {

            Toast.makeText(
                this,
                "Forgot password feature coming soon",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
