package com.example.studentmanagmentsys;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class StudentListActivity extends AppCompatActivity {
    private ListView listView;
    private DatabaseHelper dbHelper;
    private List<Student> studentList;
    private TextView textViewUserInfo;
    private Button buttonAddStudent, buttonSearch, buttonStats, buttonAttendance, buttonPerformance, buttonTheme, buttonGridView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_list);

        listView = findViewById(R.id.listView);
        textViewUserInfo = findViewById(R.id.textViewUserInfo);
        buttonAddStudent = findViewById(R.id.buttonAddStudent);
        buttonSearch = findViewById(R.id.buttonSearch);
        buttonStats = findViewById(R.id.buttonStats);
        buttonAttendance = findViewById(R.id.buttonAttendance);
        buttonPerformance = findViewById(R.id.buttonPerformance);
        buttonTheme = findViewById(R.id.buttonTheme);
        buttonGridView = findViewById(R.id.buttonGridView);
        dbHelper = new DatabaseHelper(this);
        
        // Get logged-in user information
        Intent intent = getIntent();
        if (intent != null) {
            String loggedInUsername = intent.getStringExtra("loggedInUsername");
            String loggedInEmail = intent.getStringExtra("loggedInEmail");
            
            if (loggedInUsername != null) {
                // Display user information in TextView
                String userInfo = "Welcome, " + loggedInUsername;
                if (loggedInEmail != null) {
                    userInfo += " (" + loggedInEmail + ")";
                }
                textViewUserInfo.setText(userInfo);
                
                // Also show toast
                Toast.makeText(this, "Login successful! Welcome, " + loggedInUsername, Toast.LENGTH_LONG).show();
            }
        }
        
        // Populate initial data if needed
        dbHelper.populateInitialData();
        
        // Load students from database
        loadStudents();
        
        // Set up click listeners
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Student selectedStudent = studentList.get(position);
                
                // Create intent to open StudentDetailActivity
                Intent intent = new Intent(StudentListActivity.this, StudentDetailActivity.class);
                intent.putExtra("studentId", selectedStudent.getId());
                intent.putExtra("studentName", selectedStudent.getName());
                intent.putExtra("studentEmail", selectedStudent.getEmail());
                intent.putExtra("studentPhone", selectedStudent.getPhone());
                intent.putExtra("studentGender", selectedStudent.getGender());
                
                startActivity(intent);
            }
        });

        // Set up all button click listeners
        buttonAddStudent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(StudentListActivity.this, AddStudentActivity.class);
                startActivityForResult(intent, 1);
            }
        });

        buttonSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(StudentListActivity.this, SearchActivity.class);
                startActivity(intent);
            }
        });

        buttonStats.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(StudentListActivity.this, StatisticsActivity.class);
                startActivity(intent);
            }
        });

        buttonAttendance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(StudentListActivity.this, AttendanceActivity.class);
                startActivity(intent);
            }
        });

        buttonPerformance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(StudentListActivity.this, GradesActivity.class);
                startActivity(intent);
            }
        });

        buttonTheme.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(StudentListActivity.this, ThemeActivity.class);
                startActivity(intent);
            }
        });

        buttonGridView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(StudentListActivity.this, StudentGridActivity.class);
                startActivity(intent);
            }
        });
    }

    private void loadStudents() {
        studentList = dbHelper.getAllStudents();
        
        // Create adapter for ListView with custom layout
        ArrayAdapter<Student> adapter = new ArrayAdapter<Student>(this, 
                android.R.layout.simple_list_item_1, studentList) {
            @Override
            public android.view.View getView(int position, android.view.View convertView, android.view.ViewGroup parent) {
                android.view.View view = super.getView(position, convertView, parent);
                TextView textView = (TextView) view.findViewById(android.R.id.text1);
                textView.setTextSize(16);
                textView.setPadding(16, 16, 16, 16);
                return view;
            }
        };
        listView.setAdapter(adapter);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        
        if (requestCode == 1 && resultCode == RESULT_OK) {
            // Student was added successfully, refresh the list
            loadStudents();
            Toast.makeText(this, "Student list updated!", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh the list when returning to this activity
        loadStudents();
    }
}
