package com.example.studentmanagmentsys;

public class StudentPerformance {
    private int studentId;
    private String subject;
    private double grade;
    private String semester;
    private String year;

    public StudentPerformance() {}

    public StudentPerformance(int studentId, String subject, double grade, String semester, String year) {
        this.studentId = studentId;
        this.subject = subject;
        this.grade = grade;
        this.semester = semester;
        this.year = year;
    }

    // Getters and Setters
    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getGradeLetter() {
        if (grade >= 90) return "A";
        else if (grade >= 80) return "B";
        else if (grade >= 70) return "C";
        else if (grade >= 60) return "D";
        else return "F";
    }

    public String getGradeStatus() {
        if (grade >= 70) return "Pass";
        else return "Fail";
    }
}
