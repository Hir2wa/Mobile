package com.example.studentmanagmentsys;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    private EditText editTextUsername, editTextPassword;
    private Button buttonLogin, buttonSignUp;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Initialize views
        editTextUsername = findViewById(R.id.editTextUsername);
        editTextPassword = findViewById(R.id.editTextPassword);
        buttonLogin = findViewById(R.id.buttonLogin);
        buttonSignUp = findViewById(R.id.buttonSignUp);

        // Initialize database
        dbHelper = new DatabaseHelper(this);
        dbHelper.createDefaultAdmin(); // Create default admin user

        // Set up click listeners
        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loginUser();
            }
        });

        buttonSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, SignUpActivity.class);
                startActivity(intent);
            }
        });
    }

    private void loginUser() {
        String username = editTextUsername.getText().toString().trim();
        String password = editTextPassword.getText().toString().trim();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (dbHelper.checkUser(username, password)) {
            // Get user information from database
            User loggedInUser = dbHelper.getUserByUsername(username);
            
            // Display login information
            String loginInfo = "Welcome, " + loggedInUser.getUsername() + "!\n" +
                             "Email: " + loggedInUser.getEmail() + "\n" +
                             "Login successful!";
            
            Toast.makeText(this, loginInfo, Toast.LENGTH_LONG).show();
            
            // Navigate to StudentListActivity with user info
            Intent intent = new Intent(LoginActivity.this, StudentListActivity.class);
            intent.putExtra("loggedInUsername", loggedInUser.getUsername());
            intent.putExtra("loggedInEmail", loggedInUser.getEmail());
            startActivity(intent);
            finish(); // Close login activity
        } else {
            Toast.makeText(this, "Invalid username or password", Toast.LENGTH_SHORT).show();
        }
    }
}
