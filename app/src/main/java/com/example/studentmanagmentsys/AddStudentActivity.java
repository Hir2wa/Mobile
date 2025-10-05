package com.example.studentmanagmentsys;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddStudentActivity extends AppCompatActivity {
    private EditText editTextId, editTextName, editTextEmail, editTextPhone;
    private RadioGroup radioGroupGender;
    private RadioButton radioButtonMale, radioButtonFemale;
    private Button buttonAddStudent, buttonCancel;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_student);

        // Initialize views
        editTextId = findViewById(R.id.editTextId);
        editTextName = findViewById(R.id.editTextName);
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPhone = findViewById(R.id.editTextPhone);
        radioGroupGender = findViewById(R.id.radioGroupGender);
        radioButtonMale = findViewById(R.id.radioButtonMale);
        radioButtonFemale = findViewById(R.id.radioButtonFemale);
        buttonAddStudent = findViewById(R.id.buttonAddStudent);
        buttonCancel = findViewById(R.id.buttonCancel);

        // Initialize database
        dbHelper = new DatabaseHelper(this);

        // Set up click listeners
        buttonAddStudent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addStudent();
            }
        });

        buttonCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Go back to previous activity
            }
        });
    }

    private void addStudent() {
        String idStr = editTextId.getText().toString().trim();
        String name = editTextName.getText().toString().trim();
        String email = editTextEmail.getText().toString().trim();
        String phone = editTextPhone.getText().toString().trim();

        // Validation
        if (idStr.isEmpty() || name.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Please fill in ID, Name, and Email fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int id;
        try {
            id = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter a valid student ID (numbers only)", Toast.LENGTH_SHORT).show();
            return;
        }

        if (id <= 0) {
            Toast.makeText(this, "Student ID must be a positive number", Toast.LENGTH_SHORT).show();
            return;
        }

        if (name.length() < 2) {
            Toast.makeText(this, "Name must be at least 2 characters", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Please enter a valid email address", Toast.LENGTH_SHORT).show();
            return;
        }

        // Get selected gender
        String gender = "";
        int selectedGenderId = radioGroupGender.getCheckedRadioButtonId();
        if (selectedGenderId == R.id.radioButtonMale) {
            gender = "Male";
        } else if (selectedGenderId == R.id.radioButtonFemale) {
            gender = "Female";
        } else {
            Toast.makeText(this, "Please select a gender", Toast.LENGTH_SHORT).show();
            return;
        }

        // Check if student ID already exists
        if (dbHelper.getStudentById(id) != null) {
            Toast.makeText(this, "Student ID already exists. Please use a different ID.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Create new student
        Student newStudent = new Student(id, name, email, phone, gender);
        if (dbHelper.addStudent(newStudent)) {
            Toast.makeText(this, "Student added successfully!", Toast.LENGTH_SHORT).show();
            
            // Return to StudentListActivity with success result
            Intent resultIntent = new Intent();
            resultIntent.putExtra("studentAdded", true);
            setResult(RESULT_OK, resultIntent);
            finish();
        } else {
            Toast.makeText(this, "Failed to add student", Toast.LENGTH_SHORT).show();
        }
    }
}
