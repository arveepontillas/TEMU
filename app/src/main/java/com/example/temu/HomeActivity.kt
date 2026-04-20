package com.example.temu

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var tvUserGreeting: TextView
    private lateinit var tvLocation: TextView
    private lateinit var btnShopNowFestive: Button
    private lateinit var btnViewMoreFashion: Button
    private lateinit var btnViewAll: Button
    private lateinit var btnViewTrousers: Button
    private lateinit var btnViewJoggers: Button
    private lateinit var btnShopNowBike: Button

    // Navigation items
    private lateinit var navHome: LinearLayout
    private lateinit var navSearch: LinearLayout
    private lateinit var navCategories: LinearLayout
    private lateinit var navWishlist: LinearLayout
    private lateinit var navProfile: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Initialize views
        tvUserGreeting = findViewById(R.id.tvUserGreeting)
        tvLocation = findViewById(R.id.tvLocation)
        btnShopNowFestive = findViewById(R.id.btnShopNowFestive)
        btnViewMoreFashion = findViewById(R.id.btnViewMoreFashion)
        btnViewAll = findViewById(R.id.btnViewAll)
        btnViewTrousers = findViewById(R.id.btnViewTrousers)
        btnViewJoggers = findViewById(R.id.btnViewJoggers)
        btnShopNowBike = findViewById(R.id.btnShopNowBike)

        // Initialize navigation items
        navHome = findViewById(R.id.nav_home)
        navSearch = findViewById(R.id.nav_search)
        navCategories = findViewById(R.id.nav_categories)
        navWishlist = findViewById(R.id.nav_wishlist)
        navProfile = findViewById(R.id.nav_profile)

        // Get user data from intent
        val userName = intent.getStringExtra("USER_NAME") ?: "John"
        val userEmail = intent.getStringExtra("USER_EMAIL") ?: "john.wick@gmail.com"

        tvUserGreeting.text = "Hi $userName"

        // Set click listeners
        setupClickListeners()
        setupNavigationListeners()
    }

    private fun setupClickListeners() {
        btnShopNowFestive.setOnClickListener {
            Toast.makeText(this, "Festive collection coming soon!", Toast.LENGTH_SHORT).show()
        }

        btnViewMoreFashion.setOnClickListener {
            Toast.makeText(this, "View more fashion items", Toast.LENGTH_SHORT).show()
        }

        btnViewAll.setOnClickListener {
            Toast.makeText(this, "View all products", Toast.LENGTH_SHORT).show()
        }

        btnViewTrousers.setOnClickListener {
            Toast.makeText(this, "View Men's Trousers - \$14.99", Toast.LENGTH_SHORT).show()
        }

        btnViewJoggers.setOnClickListener {
            Toast.makeText(this, "View Joggers - \$19.99", Toast.LENGTH_SHORT).show()
        }

        btnShopNowBike.setOnClickListener {
            Toast.makeText(this, "BikeLife collection - Get outside and ride!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupNavigationListeners() {
        navHome.setOnClickListener {
            Toast.makeText(this, "Home", Toast.LENGTH_SHORT).show()
            // Already on home
        }

        navSearch.setOnClickListener {
            Toast.makeText(this, "Search - Coming soon", Toast.LENGTH_SHORT).show()
            // Navigate to Search Activity
        }

        navCategories.setOnClickListener {
            Toast.makeText(this, "Categories - Coming soon", Toast.LENGTH_SHORT).show()
            // Navigate to Categories Activity
        }

        navWishlist.setOnClickListener {
            Toast.makeText(this, "Wishlist - Coming soon", Toast.LENGTH_SHORT).show()
            // Navigate to Wishlist Activity
        }

        navProfile.setOnClickListener {
            // Navigate to Profile Activity
            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("USER_NAME", tvUserGreeting.text.toString().replace("Hi ", ""))
            intent.putExtra("USER_EMAIL", intent.getStringExtra("USER_EMAIL") ?: "john.wick@gmail.com")
            startActivity(intent)
        }
    }

    // Optional: Method to update selected navigation item styling
    private fun setSelectedNavItem(selectedItem: LinearLayout) {
        val navItems = listOf(navHome, navSearch, navCategories, navWishlist, navProfile)

        for (item in navItems) {
            val icon = item.getChildAt(0) as TextView
            val label = item.getChildAt(1) as TextView

            if (item == selectedItem) {
                // Selected item - Orange color
                icon.setTextColor(resources.getColor(android.R.color.black))
                label.setTextColor(resources.getColor(R.color.orange)) // You'll need to add this color
            } else {
                // Unselected item - Gray color
                icon.setTextColor(resources.getColor(android.R.color.darker_gray))
                label.setTextColor(resources.getColor(android.R.color.darker_gray))
            }
        }
    }
}