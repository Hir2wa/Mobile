package com.example.studentmanagmentsys;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class StudentDetailActivity extends AppCompatActivity {
    private TextView textViewId, textViewName, textViewEmail, textViewPhone, textViewGender;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_detail);

        // Initialize views
        textViewId = findViewById(R.id.textViewId);
        textViewName = findViewById(R.id.textViewName);
        textViewEmail = findViewById(R.id.textViewEmail);
        textViewPhone = findViewById(R.id.textViewPhone);
        textViewGender = findViewById(R.id.textViewGender);

        // Get data from intent
        Intent intent = getIntent();
        if (intent != null) {
            int studentId = intent.getIntExtra("studentId", 0);
            String studentName = intent.getStringExtra("studentName");
            String studentEmail = intent.getStringExtra("studentEmail");
            String studentPhone = intent.getStringExtra("studentPhone");
            String studentGender = intent.getStringExtra("studentGender");

            // Display student information
            textViewId.setText("ID: " + studentId);
            textViewName.setText("Name: " + studentName);
            textViewEmail.setText("Email: " + (studentEmail != null ? studentEmail : "N/A"));
            textViewPhone.setText("Phone: " + (studentPhone != null && !studentPhone.isEmpty() ? studentPhone : "N/A"));
            textViewGender.setText("Gender: " + (studentGender != null ? studentGender : "N/A"));

            // Set up click listeners for phone and email
            setupClickListeners(studentPhone, studentEmail);
        }
    }

    private void setupClickListeners(String phone, String email) {
        // Phone click listener
        textViewPhone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (phone != null && !phone.isEmpty()) {
                    Intent callIntent = new Intent(Intent.ACTION_DIAL);
                    callIntent.setData(Uri.parse("tel:" + phone));
                    if (callIntent.resolveActivity(getPackageManager()) != null) {
                        startActivity(callIntent);
                    } else {
                        Toast.makeText(StudentDetailActivity.this, "No dialer app found", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(StudentDetailActivity.this, "No phone number available", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Email click listener
        textViewEmail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (email != null && !email.isEmpty()) {
                    Intent emailIntent = new Intent(Intent.ACTION_SEND);
                    emailIntent.setType("message/rfc822");
                    emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{email});
                    emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Hello from Student Management System");
                    emailIntent.putExtra(Intent.EXTRA_TEXT, "Hello " + textViewName.getText().toString().replace("Name: ", "") + ",\n\nThis email was sent from the Student Management System.");
                    
                    if (emailIntent.resolveActivity(getPackageManager()) != null) {
                        startActivity(Intent.createChooser(emailIntent, "Send Email"));
                    } else {
                        Toast.makeText(StudentDetailActivity.this, "No email app found", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(StudentDetailActivity.this, "No email address available", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
