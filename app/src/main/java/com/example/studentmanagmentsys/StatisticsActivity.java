package com.example.studentmanagmentsys;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class StatisticsActivity extends AppCompatActivity {
    private DatabaseHelper dbHelper;
    private LinearLayout statsContainer;
    private Button buttonBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_statistics);

        dbHelper = new DatabaseHelper(this);
        statsContainer = findViewById(R.id.statsContainer);
        buttonBack = findViewById(R.id.buttonBack);

        // Generate and display statistics
        generateStatistics();

        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void generateStatistics() {
        List<Student> allStudents = dbHelper.getAllStudents();
        
        // Total Students
        int totalStudents = allStudents.size();
        addStatCard("Total Students", String.valueOf(totalStudents), Color.parseColor("#4CAF50"));

        // Gender Distribution
        int maleCount = 0, femaleCount = 0;
        for (Student student : allStudents) {
            if ("Male".equals(student.getGender())) {
                maleCount++;
            } else if ("Female".equals(student.getGender())) {
                femaleCount++;
            }
        }
        
        addStatCard("Male Students", String.valueOf(maleCount), Color.parseColor("#2196F3"));
        addStatCard("Female Students", String.valueOf(femaleCount), Color.parseColor("#E91E63"));

        // ID Range Analysis
        if (!allStudents.isEmpty()) {
            int minId = allStudents.get(0).getId();
            int maxId = allStudents.get(0).getId();
            for (Student student : allStudents) {
                if (student.getId() < minId) minId = student.getId();
                if (student.getId() > maxId) maxId = student.getId();
            }
            addStatCard("ID Range", minId + " - " + maxId, Color.parseColor("#FF9800"));
        }

        // Students with Email
        int studentsWithEmail = 0;
        int studentsWithPhone = 0;
        for (Student student : allStudents) {
            if (student.getEmail() != null && !student.getEmail().isEmpty()) {
                studentsWithEmail++;
            }
            if (student.getPhone() != null && !student.getPhone().isEmpty()) {
                studentsWithPhone++;
            }
        }
        
        addStatCard("Students with Email", String.valueOf(studentsWithEmail), Color.parseColor("#9C27B0"));
        addStatCard("Students with Phone", String.valueOf(studentsWithPhone), Color.parseColor("#607D8B"));

        // Recent Additions (last 5 students)
        int recentAdditions = Math.min(5, totalStudents);
        addStatCard("Recent Additions", String.valueOf(recentAdditions), Color.parseColor("#795548"));
    }

    private void addStatCard(String title, String value, int color) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(32, 24, 32, 24);
        card.setBackgroundColor(Color.WHITE);
        
        // Add elevation effect
        card.setElevation(8);
        
        // Set margins
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(16, 8, 16, 8);
        card.setLayoutParams(params);

        TextView titleView = new TextView(this);
        titleView.setText(title);
        titleView.setTextSize(16);
        titleView.setTextColor(Color.parseColor("#666666"));
        titleView.setPadding(0, 0, 0, 8);

        TextView valueView = new TextView(this);
        valueView.setText(value);
        valueView.setTextSize(32);
        valueView.setTextColor(color);
        valueView.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);

        card.addView(titleView);
        card.addView(valueView);
        statsContainer.addView(card);
    }
}
