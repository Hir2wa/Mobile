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
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AttendanceActivity extends AppCompatActivity {
    private ListView listViewStudents;
    private TextView textViewDate, textViewStats;
    private Button buttonMarkAllPresent, buttonMarkAllAbsent, buttonSaveAttendance;
    private DatabaseHelper dbHelper;
    private List<Student> allStudents;
    private List<Attendance> todayAttendance;
    private String todayDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance);

        // Initialize views
        listViewStudents = findViewById(R.id.listViewStudents);
        textViewDate = findViewById(R.id.textViewDate);
        textViewStats = findViewById(R.id.textViewStats);
        buttonMarkAllPresent = findViewById(R.id.buttonMarkAllPresent);
        buttonMarkAllAbsent = findViewById(R.id.buttonMarkAllAbsent);
        buttonSaveAttendance = findViewById(R.id.buttonSaveAttendance);

        // Initialize database
        dbHelper = new DatabaseHelper(this);
        
        // Get today's date
        todayDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        textViewDate.setText("Date: " + todayDate);

        // Load students and attendance
        loadTodayAttendance();
        loadStudents();
        updateStats();

        // Set up click listeners
        setupClickListeners();
    }

    private void loadStudents() {
        AttendanceAdapter adapter = new AttendanceAdapter(this, allStudents, todayAttendance);
        listViewStudents.setAdapter(adapter);
    }

    private void loadTodayAttendance() {
        allStudents = dbHelper.getAllStudents(); // Load students first
        todayAttendance = new ArrayList<>();
        for (Student student : allStudents) {
            Attendance attendance = dbHelper.getAttendanceByStudentAndDate(student.getId(), todayDate);
            if (attendance == null) {
                attendance = new Attendance(student.getId(), todayDate, "Present", "");
            }
            todayAttendance.add(attendance);
        }
    }

    private void setupClickListeners() {
        buttonMarkAllPresent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                markAllStudents("Present");
            }
        });

        buttonMarkAllAbsent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                markAllStudents("Absent");
            }
        });

        buttonSaveAttendance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveAttendance();
            }
        });

        listViewStudents.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                toggleAttendance(position);
            }
        });
    }

    private void markAllStudents(String status) {
        for (Attendance attendance : todayAttendance) {
            attendance.setStatus(status);
        }
        loadStudents(); // Refresh the list
        updateStats();
    }

    private void toggleAttendance(int position) {
        if (position >= 0 && position < todayAttendance.size()) {
            Attendance attendance = todayAttendance.get(position);
            if (attendance != null) {
                String currentStatus = attendance.getStatus();
                String newStatus = "Present".equals(currentStatus) ? "Absent" : "Present";
                attendance.setStatus(newStatus);
                loadStudents(); // Refresh the list
                updateStats();
            }
        }
    }

    private void saveAttendance() {
        int savedCount = 0;
        for (Attendance attendance : todayAttendance) {
            if (dbHelper.saveAttendance(attendance)) {
                savedCount++;
            }
        }
        
        Toast.makeText(this, "Attendance saved for " + savedCount + " students", Toast.LENGTH_SHORT).show();
        updateStats();
    }

    private void updateStats() {
        int presentCount = 0, absentCount = 0;
        for (Attendance attendance : todayAttendance) {
            if ("Present".equals(attendance.getStatus())) {
                presentCount++;
            } else {
                absentCount++;
            }
        }
        
        textViewStats.setText("Present: " + presentCount + " | Absent: " + absentCount + " | Total: " + allStudents.size());
    }
}
