package com.example.e_commerce

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import android.widget.TextView

class LoginActivity : AppCompatActivity() {
    
    private lateinit var etEmail: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var btnLogin: MaterialButton
    private lateinit var btnSignUp: MaterialButton
    private lateinit var tvWebsiteLink: TextView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        
        initViews()
        setupClickListeners()
    }


    
    private fun initViews() {
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        btnSignUp = findViewById(R.id.btnSignUp)
        tvWebsiteLink = findViewById(R.id.tvWebsiteLink)
    }
    
    private fun setupClickListeners() {
        btnLogin.setOnClickListener {
            if (validateInput()) {
                performLogin()
            }
        }
        
        btnSignUp.setOnClickListener {
            Toast.makeText(this, "Navigating to Sign-Up", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, SignUpActivity::class.java))
        }
        
        tvWebsiteLink.setOnClickListener {
            openWebsite()
        }
    }
    
    private fun validateInput(): Boolean {
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()
        
        if (email.isEmpty()) {
            etEmail.error = "Email is required"
            return false
        }
        
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.error = "Please enter a valid email"
            return false
        }
        
        if (password.isEmpty()) {
            etPassword.error = "Password is required"
            return false
        }
        
        if (password.length < 6) {
            etPassword.error = "Password must be at least 6 characters"
            return false
        }
        
        return true
    }
    
    private fun performLogin() {
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()
        
        val user = UserManager.authenticateUser(email, password)
        
        if (user != null) {
            Toast.makeText(this, "Login successful! Welcome ${user.getFirstName()}", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, UserDetailsActivity::class.java))
            finish()
        } else {
            Toast.makeText(this, "Invalid credentials. Please check your email and password.", Toast.LENGTH_LONG).show()
        }
    }
    
    private fun openWebsite() {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://acuca.ca.rw"))
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "Cannot open website", Toast.LENGTH_SHORT).show()
        }
    }
}
