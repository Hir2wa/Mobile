package com.example.studentmanagmentsys;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class StudentGridActivity extends AppCompatActivity {
    private GridView gridViewStudents;
    private TextView textViewTitle;
    private DatabaseHelper dbHelper;
    private List<Student> studentList;
    private StudentGridAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_grid);

        // Initialize views
        gridViewStudents = findViewById(R.id.gridViewStudents);
        textViewTitle = findViewById(R.id.textViewTitle);

        // Initialize database
        dbHelper = new DatabaseHelper(this);
        
        // Load students
        loadStudents();
        
        // Set up click listener
        gridViewStudents.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Student selectedStudent = studentList.get(position);
                
                Intent intent = new Intent(StudentGridActivity.this, StudentDetailActivity.class);
                intent.putExtra("studentId", selectedStudent.getId());
                intent.putExtra("studentName", selectedStudent.getName());
                intent.putExtra("studentEmail", selectedStudent.getEmail());
                intent.putExtra("studentPhone", selectedStudent.getPhone());
                intent.putExtra("studentGender", selectedStudent.getGender());
                
                startActivity(intent);
            }
        });
    }

    private void loadStudents() {
        studentList = dbHelper.getAllStudents();
        adapter = new StudentGridAdapter(this, studentList);
        gridViewStudents.setAdapter(adapter);
        
        textViewTitle.setText("Student Grid View (" + studentList.size() + " students)");
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh the grid when returning to this activity
        loadStudents();
    }
}
