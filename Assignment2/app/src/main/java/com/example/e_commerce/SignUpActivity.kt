package com.example.e_commerce

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import android.widget.RadioButton
import android.widget.CheckBox

class SignUpActivity : AppCompatActivity() {
    
    private lateinit var etFirstName: TextInputEditText
    private lateinit var etLastName: TextInputEditText
    private lateinit var etEmail: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var etConfirmPassword: TextInputEditText
    private lateinit var etPhone: TextInputEditText
    private lateinit var rbMale: RadioButton
    private lateinit var rbFemale: RadioButton
    private lateinit var cbTerms: CheckBox
    private lateinit var btnSignUp: MaterialButton
    private lateinit var btnBackToLogin: MaterialButton
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)
        
        initViews()
        setupClickListeners()
    }
    
    private fun initViews() {
        etFirstName = findViewById(R.id.etFirstName)
        etLastName = findViewById(R.id.etLastName)
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        etConfirmPassword = findViewById(R.id.etConfirmPassword)
        etPhone = findViewById(R.id.etPhone)
        rbMale = findViewById(R.id.rbMale)
        rbFemale = findViewById(R.id.rbFemale)
        cbTerms = findViewById(R.id.cbTerms)
        btnSignUp = findViewById(R.id.btnSignUp)
        btnBackToLogin = findViewById(R.id.btnBackToLogin)
    }
    
    private fun setupClickListeners() {
        btnSignUp.setOnClickListener {
            if (validateInput()) {
                performSignUp()
            }
        }
        
        btnBackToLogin.setOnClickListener {
            Toast.makeText(this, "Returning to Login", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
    
    private fun validateInput(): Boolean {
        val firstName = etFirstName.text.toString().trim()
        val lastName = etLastName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()
        val confirmPassword = etConfirmPassword.text.toString().trim()
        val phone = etPhone.text.toString().trim()
        
        if (firstName.isEmpty()) {
            etFirstName.error = "First name is required"
            return false
        }
        
        if (lastName.isEmpty()) {
            etLastName.error = "Last name is required"
            return false
        }
        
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
        
        if (confirmPassword.isEmpty()) {
            etConfirmPassword.error = "Please confirm your password"
            return false
        }
        
        if (password != confirmPassword) {
            etConfirmPassword.error = "Passwords do not match"
            return false
        }
        
        if (phone.isEmpty()) {
            etPhone.error = "Phone number is required"
            return false
        }
        
        if (!rbMale.isChecked && !rbFemale.isChecked) {
            Toast.makeText(this, "Please select your gender", Toast.LENGTH_SHORT).show()
            return false
        }
        
        if (!cbTerms.isChecked) {
            Toast.makeText(this, "Please accept the terms and conditions", Toast.LENGTH_SHORT).show()
            return false
        }
        
        return true
    }
    
    private fun performSignUp() {
        val firstName = etFirstName.text.toString().trim()
        val lastName = etLastName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()
        val phone = etPhone.text.toString().trim()
        val gender = if (rbMale.isChecked) "Male" else "Female"
        
        // Create new user
        val newUser = User(
            id = UserManager.getNextUserId(),
            firstName = firstName,
            lastName = lastName,
            email = email,
            password = password,
            phone = phone,
            gender = gender
        )
        
        // Add user to collection
        val success = UserManager.addUser(newUser)
        
        if (success) {
            Toast.makeText(this, "Sign up successful! Welcome $firstName $lastName", Toast.LENGTH_LONG).show()
            
            // Set as current user and navigate to User Details screen
            UserManager.authenticateUser(email, password)
            startActivity(Intent(this, UserDetailsActivity::class.java))
            finish()
        } else {
            Toast.makeText(this, "Email already exists. Please use a different email.", Toast.LENGTH_LONG).show()
        }
    }
}
