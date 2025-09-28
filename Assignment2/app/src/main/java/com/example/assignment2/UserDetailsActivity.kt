package com.example.assignment2

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class UserDetailsActivity : AppCompatActivity() {
    
    private lateinit var tvWelcome: TextView
    private lateinit var tvName: TextView
    private lateinit var tvEmail: TextView
    private lateinit var tvPhone: TextView
    private lateinit var tvGender: TextView
    private lateinit var tvNewsletter: TextView
    private lateinit var btnLogout: Button
    private lateinit var btnEditProfile: Button
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_user_details)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        
        initializeViews()
        displayUserDetails()
        setupClickListeners()
    }
    
    private fun initializeViews() {
        tvWelcome = findViewById(R.id.tvWelcome)
        tvName = findViewById(R.id.tvName)
        tvEmail = findViewById(R.id.tvEmail)
        tvPhone = findViewById(R.id.tvPhone)
        tvGender = findViewById(R.id.tvGender)
        tvNewsletter = findViewById(R.id.tvNewsletter)
        btnLogout = findViewById(R.id.btnLogout)
        btnEditProfile = findViewById(R.id.btnEditProfile)
    }
    
    private fun displayUserDetails() {
        val intent = intent
        
        // Get data from intent
        val firstName = intent.getStringExtra("firstName") ?: ""
        val lastName = intent.getStringExtra("lastName") ?: ""
        val email = intent.getStringExtra("email") ?: ""
        val phone = intent.getStringExtra("phone") ?: ""
        val gender = intent.getStringExtra("gender") ?: ""
        val newsletter = intent.getBooleanExtra("newsletter", false)
        
        // Display user information
        val fullName = if (firstName.isNotEmpty() && lastName.isNotEmpty()) {
            "$firstName $lastName"
        } else if (firstName.isNotEmpty()) {
            firstName
        } else {
            "User"
        }
        
        tvWelcome.text = "Welcome, $firstName!"
        tvName.text = fullName
        tvEmail.text = email.ifEmpty { "Not provided" }
        tvPhone.text = phone.ifEmpty { "Not provided" }
        tvGender.text = gender.ifEmpty { "Not specified" }
        tvNewsletter.text = if (newsletter) "Subscribed" else "Not subscribed"
        
        // Set appropriate colors for newsletter status
        if (newsletter) {
            tvNewsletter.setTextColor(resources.getColor(R.color.success_green, null))
        } else {
            tvNewsletter.setTextColor(resources.getColor(R.color.text_secondary, null))
        }
    }
    
    private fun setupClickListeners() {
        btnLogout.setOnClickListener {
            Toast.makeText(this, "Logged out successfully!", Toast.LENGTH_SHORT).show()
            navigateToLogin()
        }
        
        btnEditProfile.setOnClickListener {
            Toast.makeText(this, "Edit profile feature coming soon!", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun navigateToLogin() {
        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
        startActivity(intent)
        finish()
    }
}
