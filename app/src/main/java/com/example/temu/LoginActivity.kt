package com.example.temu

import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var tvForgotPassword: TextView
    private lateinit var btnLogin: Button
    private lateinit var btnCreateAccount: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Initialize views
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        tvForgotPassword = findViewById(R.id.tvForgotPassword)
        btnLogin = findViewById(R.id.btnLogin)
        btnCreateAccount = findViewById(R.id.btnCreateAccount)

        // Set click listeners
        btnLogin.setOnClickListener {
            performLogin()
        }

        tvForgotPassword.setOnClickListener {
            handleForgotPassword()
        }

        btnCreateAccount.setOnClickListener {
            navigateToSignUp()
        }
    }

    private fun performLogin() {
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()

        // Validate email
        if (TextUtils.isEmpty(email)) {
            etEmail.error = "Email is required"
            etEmail.requestFocus()
            return
        }

        if (!isValidEmail(email)) {
            etEmail.error = "Please enter a valid email address"
            etEmail.requestFocus()
            return
        }

        // Validate password
        if (TextUtils.isEmpty(password)) {
            etPassword.error = "Password is required"
            etPassword.requestFocus()
            return
        }

        if (password.length < 6) {
            etPassword.error = "Password must be at least 6 characters"
            etPassword.requestFocus()
            return
        }

        // For demo purposes, extract name from email for greeting
        val userName = email.substringBefore("@")
        val formattedName = userName.split(".").joinToString(" ") { it.capitalize() }

        // Show success message
        Toast.makeText(this, "Login successful! Welcome back!", Toast.LENGTH_SHORT).show()

        // Navigate to Home Activity
        val intent = Intent(this, HomeActivity::class.java)
        intent.putExtra("USER_NAME", formattedName)
        intent.putExtra("USER_EMAIL", email)
        startActivity(intent)
        finish() // Close LoginActivity so user can't go back
    }

    private fun handleForgotPassword() {
        val email = etEmail.text.toString().trim()

        if (TextUtils.isEmpty(email)) {
            Toast.makeText(this, "Please enter your email address first", Toast.LENGTH_SHORT).show()
            etEmail.requestFocus()
            return
        }

        if (!isValidEmail(email)) {
            Toast.makeText(this, "Please enter a valid email address", Toast.LENGTH_SHORT).show()
            return
        }

        // TODO: Implement actual forgot password logic with backend
        Toast.makeText(this, "Password reset link will be sent to $email", Toast.LENGTH_LONG).show()
    }

    private fun navigateToSignUp() {
        // Navigate to Sign Up Activity
        val intent = Intent(this, SignUpActivity::class.java)
        startActivity(intent)
    }

    private fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}