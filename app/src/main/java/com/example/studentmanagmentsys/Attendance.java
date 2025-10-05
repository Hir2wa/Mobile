package com.example.studentmanagmentsys;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Attendance {
    private int studentId;
    private String date;
    private String status; // Present, Absent, Late
    private String notes;

    public Attendance() {}

    public Attendance(int studentId, String date, String status, String notes) {
        this.studentId = studentId;
        this.date = date;
        this.status = status;
        this.notes = notes;
    }

    public Attendance(int studentId, String status) {
        this.studentId = studentId;
        this.date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        this.status = status;
        this.notes = "";
    }

    // Getters and Setters
    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public boolean isPresent() {
        return "Present".equals(status);
    }

    public boolean isAbsent() {
        return "Absent".equals(status);
    }

    public boolean isLate() {
        return "Late".equals(status);
    }
}
