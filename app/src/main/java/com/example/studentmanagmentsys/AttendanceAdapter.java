package com.example.studentmanagmentsys;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.List;

public class AttendanceAdapter extends ArrayAdapter<Student> {
    private Context context;
    private List<Student> students;
    private List<Attendance> attendanceList;

    public AttendanceAdapter(Context context, List<Student> students, List<Attendance> attendanceList) {
        super(context, android.R.layout.simple_list_item_1, students);
        this.context = context;
        this.students = students;
        this.attendanceList = attendanceList;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(android.R.layout.simple_list_item_2, parent, false);
        }

        Student student = students.get(position);
        Attendance attendance = attendanceList.get(position);

        TextView textView1 = convertView.findViewById(android.R.id.text1);
        TextView textView2 = convertView.findViewById(android.R.id.text2);

        textView1.setText("ID: " + student.getId() + " - " + student.getName());
        textView2.setText("Status: " + (attendance != null ? attendance.getStatus() : "Present"));

        // Color coding based on attendance status
        String status = attendance != null ? attendance.getStatus() : "Present";
        if ("Present".equals(status)) {
            textView2.setTextColor(Color.parseColor("#4CAF50")); // Green
        } else if ("Absent".equals(status)) {
            textView2.setTextColor(Color.parseColor("#F44336")); // Red
        } else {
            textView2.setTextColor(Color.parseColor("#FF9800")); // Orange
        }

        return convertView;
    }
}
