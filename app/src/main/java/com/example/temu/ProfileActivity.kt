package com.example.temu

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    private lateinit var tvUserName: TextView
    private lateinit var tvUserEmail: TextView
    private lateinit var cardYourOrders: LinearLayout
    private lateinit var cardPersonalInfo: LinearLayout
    private lateinit var cardAddress: LinearLayout
    private lateinit var cardEmailComms: LinearLayout
    private lateinit var cardTemuPoints: LinearLayout
    private lateinit var btnSignOut: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Initialize views
        tvUserName = findViewById(R.id.tvUserName)
        tvUserEmail = findViewById(R.id.tvUserEmail)
        cardYourOrders = findViewById(R.id.cardYourOrders)
        cardPersonalInfo = findViewById(R.id.cardPersonalInfo)
        cardAddress = findViewById(R.id.cardAddress)
        cardEmailComms = findViewById(R.id.cardEmailComms)
        cardTemuPoints = findViewById(R.id.cardTemuPoints)
        btnSignOut = findViewById(R.id.btnSignOut)

        // Get user data from intent
        val userName = intent.getStringExtra("USER_NAME") ?: "John"
        val userEmail = intent.getStringExtra("USER_EMAIL") ?: "john.wick@gmail.com"

        tvUserName.text = "Hi $userName"
        tvUserEmail.text = userEmail

        // Set click listeners
        setupClickListeners()
    }

    private fun setupClickListeners() {
        cardYourOrders.setOnClickListener {
            Toast.makeText(this, "Your Orders - Coming soon", Toast.LENGTH_SHORT).show()
            // Navigate to Orders Activity
        }

        cardPersonalInfo.setOnClickListener {
            Toast.makeText(this, "Personal Information - Coming soon", Toast.LENGTH_SHORT).show()
            // Navigate to Personal Info Activity
        }

        cardAddress.setOnClickListener {
            Toast.makeText(this, "Address - Coming soon", Toast.LENGTH_SHORT).show()
            // Navigate to Address Activity
        }

        cardEmailComms.setOnClickListener {
            Toast.makeText(this, "Email & Communications - Coming soon", Toast.LENGTH_SHORT).show()
            // Navigate to Email Settings Activity
        }

        cardTemuPoints.setOnClickListener {
            Toast.makeText(this, "Temu Points: 1,250 points", Toast.LENGTH_SHORT).show()
            // Navigate to Points Activity
        }

        btnSignOut.setOnClickListener {
            showSignOutDialog()
        }
    }

    private fun showSignOutDialog() {
        AlertDialog.Builder(this)
            .setTitle("Sign Out")
            .setMessage("Are you sure you want to sign out?")
            .setPositiveButton("Yes") { _, _ ->
                performSignOut()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun performSignOut() {
        // Clear any saved user data/preferences here

        Toast.makeText(this, "Signed out successfully", Toast.LENGTH_SHORT).show()

        // Navigate back to Login Activity
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}