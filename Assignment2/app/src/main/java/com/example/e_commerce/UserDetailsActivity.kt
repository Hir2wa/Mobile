package com.example.e_commerce

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import android.widget.TextView
import android.widget.Switch
import android.widget.SeekBar
import android.widget.ProgressBar
import android.widget.RatingBar

class UserDetailsActivity : AppCompatActivity() {
    
    private lateinit var tvWelcome: TextView
    private lateinit var tvUserInfo: TextView
    private lateinit var tvSeekBarValue: TextView
    private lateinit var tvRatingValue: TextView
    private lateinit var switchNotifications: Switch
    private lateinit var seekBarVolume: SeekBar
    private lateinit var ratingBar: RatingBar
    private lateinit var progressBar: ProgressBar
    private lateinit var btnEditProfile: MaterialButton
    private lateinit var btnLogout: MaterialButton
    private lateinit var btnViewProducts: MaterialButton
    private lateinit var btnShowCredentials: MaterialButton
    private lateinit var btnShowAllUsers: MaterialButton
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_details)
        
        initViews()
        setupClickListeners()
        setupListeners()
        loadUserData()
    }
    
    private fun initViews() {
        tvWelcome = findViewById(R.id.tvWelcome)
        tvUserInfo = findViewById(R.id.tvUserInfo)
        tvSeekBarValue = findViewById(R.id.tvSeekBarValue)
        tvRatingValue = findViewById(R.id.tvRatingValue)
        switchNotifications = findViewById(R.id.switchNotifications)
        seekBarVolume = findViewById(R.id.seekBarVolume)
        ratingBar = findViewById(R.id.ratingBar)
        progressBar = findViewById(R.id.progressBar)
        btnEditProfile = findViewById(R.id.btnEditProfile)
        btnLogout = findViewById(R.id.btnLogout)
        btnViewProducts = findViewById(R.id.btnViewProducts)
        btnShowCredentials = findViewById(R.id.btnShowCredentials)
        btnShowAllUsers = findViewById(R.id.btnShowAllUsers)
    }
    
    private fun setupClickListeners() {
        btnEditProfile.setOnClickListener {
            updateUserProfile()
        }
        
        btnLogout.setOnClickListener {
            val currentUser = UserManager.getCurrentUser()
            Toast.makeText(this, "Logging out ${currentUser?.getFirstName() ?: "User"}...", Toast.LENGTH_SHORT).show()
            
            UserManager.logout()
            
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
        
        btnViewProducts.setOnClickListener {
            Toast.makeText(this, "Products feature not available in this demo", Toast.LENGTH_SHORT).show()
        }
        
        btnShowCredentials.setOnClickListener {
            showCurrentUserCredentials()
        }
        
        btnShowAllUsers.setOnClickListener {
            showAllRegisteredUsers()
        }
    }
    
    private fun setupListeners() {
        switchNotifications.setOnCheckedChangeListener { _, isChecked ->
            val message = if (isChecked) "Notifications enabled" else "Notifications disabled"
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        }
        
        seekBarVolume.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                tvSeekBarValue.text = "Volume: $progress%"
            }
            
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            
            override fun onStopTrackingTouch(seekBar: SeekBar?) {
                Toast.makeText(this@UserDetailsActivity, "Volume set to ${seekBar?.progress}%", Toast.LENGTH_SHORT).show()
            }
        })
        
        ratingBar.setOnRatingBarChangeListener { _, rating, fromUser ->
            if (fromUser) {
                tvRatingValue.text = "Rating: $rating/5"
                Toast.makeText(this, "Thank you for rating: $rating stars!", Toast.LENGTH_SHORT).show()
            }
        }
    }
    
    private fun loadUserData() {
        val currentUser = UserManager.getCurrentUser()
        
        if (currentUser != null) {
            tvWelcome.text = "Welcome, ${currentUser.getFirstName()}!"
            tvUserInfo.text = """
                Name: ${currentUser.getFirstName()} ${currentUser.getLastName()}
                Email: ${currentUser.getEmail()}
                Phone: ${currentUser.getPhone()}
                Gender: ${currentUser.getGender()}
            """.trimIndent()
        } else {
            tvWelcome.text = "Welcome, User!"
            tvUserInfo.text = "No user data available"
        }
        
        progressBar.progress = 0
        Thread {
            for (i in 0..100) {
                Thread.sleep(20)
                runOnUiThread {
                    progressBar.progress = i
                }
            }
            runOnUiThread {
                Toast.makeText(this, "Profile loaded successfully!", Toast.LENGTH_SHORT).show()
            }
        }.start()
    }
    
    private fun showCurrentUserCredentials() {
        val currentUser = UserManager.getCurrentUser()
        if (currentUser != null) {
            val credentials = """
                Your Credentials:
                Email: ${currentUser.getEmail()}
                Password: ${currentUser.getPassword()}
                ID: ${currentUser.getId()}
                
                User toString():
                ${currentUser.toString()}
            """.trimIndent()
            
            Toast.makeText(this, credentials, Toast.LENGTH_LONG).show()
        } else {
            Toast.makeText(this, "No user logged in", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun showAllRegisteredUsers() {
        val allUsers = UserManager.getAllUsers()
        if (allUsers.isNotEmpty()) {
            val userList = allUsers.joinToString("\n") { user ->
                "${user.getFirstName()} ${user.getLastName()} (${user.getEmail()})"
            }
            
            val message = "Registered Users:\n$userList"
            Toast.makeText(this, message, Toast.LENGTH_LONG).show()
        } else {
            Toast.makeText(this, "No users registered", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun updateUserProfile() {
        val currentUser = UserManager.getCurrentUser()
        if (currentUser != null) {
            currentUser.updateProfile(
                newFirstName = currentUser.getFirstName() + " (Updated)",
                newLastName = currentUser.getLastName(),
                newPhone = "+1234567890"
            )
            
            val success = UserManager.updateUser(currentUser)
            if (success) {
                Toast.makeText(this, "Profile updated successfully!", Toast.LENGTH_SHORT).show()
                loadUserData()
            } else {
                Toast.makeText(this, "Failed to update profile", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this, "No user logged in", Toast.LENGTH_SHORT).show()
        }
    }
}
