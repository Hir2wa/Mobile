package com.example.studentmanagmentsys;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class GradesActivity extends AppCompatActivity {
    private ListView listViewStudents;
    private Spinner spinnerSubject, spinnerSemester;
    private EditText editTextGrade;
    private Button buttonAddGrade, buttonViewGrades;
    private TextView textViewSelectedStudent;
    private DatabaseHelper dbHelper;
    private List<Student> allStudents;
    private Student selectedStudent;
    private ArrayAdapter<Student> studentAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grades);

        // Initialize views
        listViewStudents = findViewById(R.id.listViewStudents);
        spinnerSubject = findViewById(R.id.spinnerSubject);
        spinnerSemester = findViewById(R.id.spinnerSemester);
        editTextGrade = findViewById(R.id.editTextGrade);
        buttonAddGrade = findViewById(R.id.buttonAddGrade);
        buttonViewGrades = findViewById(R.id.buttonViewGrades);
        textViewSelectedStudent = findViewById(R.id.textViewSelectedStudent);

        // Initialize database
        dbHelper = new DatabaseHelper(this);
        allStudents = dbHelper.getAllStudents();

        setupSpinners();
        setupListView();
        setupClickListeners();
    }

    private void setupSpinners() {
        // Subject spinner
        String[] subjects = {"Mathematics", "Physics", "Chemistry", "Biology", "English", "Computer Science", "History", "Geography"};
        ArrayAdapter<String> subjectAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, subjects);
        subjectAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSubject.setAdapter(subjectAdapter);

        // Semester spinner
        String[] semesters = {"Semester 1", "Semester 2", "Semester 3", "Semester 4", "Semester 5", "Semester 6"};
        ArrayAdapter<String> semesterAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, semesters);
        semesterAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSemester.setAdapter(semesterAdapter);
    }

    private void setupListView() {
        studentAdapter = new ArrayAdapter<Student>(this, android.R.layout.simple_list_item_1, allStudents) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                View view = super.getView(position, convertView, parent);
                TextView textView = (TextView) view.findViewById(android.R.id.text1);
                textView.setTextSize(16);
                textView.setPadding(16, 16, 16, 16);
                return view;
            }
        };
        listViewStudents.setAdapter(studentAdapter);
    }

    private void setupClickListeners() {
        listViewStudents.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                selectedStudent = allStudents.get(position);
                textViewSelectedStudent.setText("Selected: " + selectedStudent.getName() + " (ID: " + selectedStudent.getId() + ")");
            }
        });

        buttonAddGrade.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addGrade();
            }
        });

        buttonViewGrades.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewGrades();
            }
        });
    }

    private void addGrade() {
        if (selectedStudent == null) {
            Toast.makeText(this, "Please select a student first", Toast.LENGTH_SHORT).show();
            return;
        }

        String gradeText = editTextGrade.getText().toString().trim();
        if (gradeText.isEmpty()) {
            Toast.makeText(this, "Please enter a grade", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double grade = Double.parseDouble(gradeText);
            if (grade < 0 || grade > 100) {
                Toast.makeText(this, "Grade must be between 0 and 100", Toast.LENGTH_SHORT).show();
                return;
            }

            String subject = spinnerSubject.getSelectedItem().toString();
            String semester = spinnerSemester.getSelectedItem().toString();
            String year = "2024"; // You can make this dynamic

            StudentPerformance performance = new StudentPerformance(
                    selectedStudent.getId(), subject, grade, semester, year
            );

            if (dbHelper.addStudentPerformance(performance)) {
                Toast.makeText(this, "Grade added successfully!", Toast.LENGTH_SHORT).show();
                editTextGrade.setText("");
                showGradeDetails(performance);
            } else {
                Toast.makeText(this, "Failed to add grade", Toast.LENGTH_SHORT).show();
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter a valid number", Toast.LENGTH_SHORT).show();
        }
    }

    private void showGradeDetails(StudentPerformance performance) {
        String details = "Grade Details:\n" +
                "Student: " + selectedStudent.getName() + "\n" +
                "Subject: " + performance.getSubject() + "\n" +
                "Grade: " + performance.getGrade() + "\n" +
                "Letter: " + performance.getGradeLetter() + "\n" +
                "Status: " + performance.getGradeStatus() + "\n" +
                "Semester: " + performance.getSemester();
        
        Toast.makeText(this, details, Toast.LENGTH_LONG).show();
    }

    private void viewGrades() {
        if (selectedStudent == null) {
            Toast.makeText(this, "Please select a student first", Toast.LENGTH_SHORT).show();
            return;
        }

        List<StudentPerformance> grades = dbHelper.getStudentPerformance(selectedStudent.getId());
        if (grades.isEmpty()) {
            Toast.makeText(this, "No grades found for " + selectedStudent.getName(), Toast.LENGTH_SHORT).show();
            return;
        }

        StringBuilder gradeReport = new StringBuilder();
        gradeReport.append("Grade Report for ").append(selectedStudent.getName()).append(":\n\n");
        
        double totalGrade = 0;
        int count = 0;
        
        for (StudentPerformance grade : grades) {
            gradeReport.append(grade.getSubject()).append(": ")
                      .append(grade.getGrade()).append(" (")
                      .append(grade.getGradeLetter()).append(")\n");
            totalGrade += grade.getGrade();
            count++;
        }
        
        if (count > 0) {
            double average = totalGrade / count;
            gradeReport.append("\nAverage: ").append(String.format("%.2f", average));
        }
        
        Toast.makeText(this, gradeReport.toString(), Toast.LENGTH_LONG).show();
    }
}
