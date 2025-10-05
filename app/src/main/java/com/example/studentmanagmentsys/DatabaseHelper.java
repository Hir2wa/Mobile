package com.example.studentmanagmentsys;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "students.db";
    private static final int DATABASE_VERSION = 3;
    private static final String TABLE_STUDENTS = "students";
    private static final String TABLE_USERS = "users";
    private static final String TABLE_PERFORMANCE = "performance";
    private static final String TABLE_GROUPS = "groups";
    private static final String TABLE_ATTENDANCE = "attendance";
    
    // Student table column names
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_EMAIL = "email";
    private static final String COLUMN_PHONE = "phone";
    private static final String COLUMN_GENDER = "gender";
    
    // User table column names
    private static final String COLUMN_USER_ID = "user_id";
    private static final String COLUMN_USERNAME = "username";
    private static final String COLUMN_PASSWORD = "password";
    private static final String COLUMN_USER_EMAIL = "user_email";
    
    // Performance table column names
    private static final String COLUMN_PERF_ID = "perf_id";
    private static final String COLUMN_SUBJECT = "subject";
    private static final String COLUMN_GRADE = "grade";
    private static final String COLUMN_SEMESTER = "semester";
    private static final String COLUMN_YEAR = "year";
    
    // Groups table column names
    private static final String COLUMN_GROUP_ID = "group_id";
    private static final String COLUMN_GROUP_NAME = "group_name";
    private static final String COLUMN_DESCRIPTION = "description";
    private static final String COLUMN_GROUP_COLOR = "color";
    
    // Attendance table column names
    private static final String COLUMN_ATT_ID = "att_id";
    private static final String COLUMN_DATE = "date";
    private static final String COLUMN_STATUS = "status";
    private static final String COLUMN_NOTES = "notes";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create students table
        String createStudentsTable = "CREATE TABLE " + TABLE_STUDENTS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY, " +
                COLUMN_NAME + " TEXT NOT NULL, " +
                COLUMN_EMAIL + " TEXT, " +
                COLUMN_PHONE + " TEXT, " +
                COLUMN_GENDER + " TEXT" +
                ")";
        db.execSQL(createStudentsTable);
        
        // Create users table
        String createUsersTable = "CREATE TABLE " + TABLE_USERS + " (" +
                COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_USERNAME + " TEXT UNIQUE NOT NULL, " +
                COLUMN_PASSWORD + " TEXT NOT NULL, " +
                COLUMN_USER_EMAIL + " TEXT" +
                ")";
        db.execSQL(createUsersTable);
        
        // Create performance table
        String createPerformanceTable = "CREATE TABLE " + TABLE_PERFORMANCE + " (" +
                COLUMN_PERF_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_ID + " INTEGER, " +
                COLUMN_SUBJECT + " TEXT NOT NULL, " +
                COLUMN_GRADE + " REAL NOT NULL, " +
                COLUMN_SEMESTER + " TEXT, " +
                COLUMN_YEAR + " TEXT, " +
                "FOREIGN KEY(" + COLUMN_ID + ") REFERENCES " + TABLE_STUDENTS + "(" + COLUMN_ID + ")" +
                ")";
        db.execSQL(createPerformanceTable);
        
        // Create groups table
        String createGroupsTable = "CREATE TABLE " + TABLE_GROUPS + " (" +
                COLUMN_GROUP_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_GROUP_NAME + " TEXT UNIQUE NOT NULL, " +
                COLUMN_DESCRIPTION + " TEXT, " +
                COLUMN_GROUP_COLOR + " TEXT" +
                ")";
        db.execSQL(createGroupsTable);
        
        // Create attendance table
        String createAttendanceTable = "CREATE TABLE " + TABLE_ATTENDANCE + " (" +
                COLUMN_ATT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_ID + " INTEGER, " +
                COLUMN_DATE + " TEXT NOT NULL, " +
                COLUMN_STATUS + " TEXT NOT NULL, " +
                COLUMN_NOTES + " TEXT, " +
                "FOREIGN KEY(" + COLUMN_ID + ") REFERENCES " + TABLE_STUDENTS + "(" + COLUMN_ID + ")" +
                ")";
        db.execSQL(createAttendanceTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            // Create users table for new version
            String createUsersTable = "CREATE TABLE " + TABLE_USERS + " (" +
                    COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_USERNAME + " TEXT UNIQUE NOT NULL, " +
                    COLUMN_PASSWORD + " TEXT NOT NULL, " +
                    COLUMN_USER_EMAIL + " TEXT" +
                    ")";
            db.execSQL(createUsersTable);
        }
        
        if (oldVersion < 3) {
            // Create new tables for version 3
            String createPerformanceTable = "CREATE TABLE " + TABLE_PERFORMANCE + " (" +
                    COLUMN_PERF_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_ID + " INTEGER, " +
                    COLUMN_SUBJECT + " TEXT NOT NULL, " +
                    COLUMN_GRADE + " REAL NOT NULL, " +
                    COLUMN_SEMESTER + " TEXT, " +
                    COLUMN_YEAR + " TEXT, " +
                    "FOREIGN KEY(" + COLUMN_ID + ") REFERENCES " + TABLE_STUDENTS + "(" + COLUMN_ID + ")" +
                    ")";
            db.execSQL(createPerformanceTable);
            
            String createGroupsTable = "CREATE TABLE " + TABLE_GROUPS + " (" +
                    COLUMN_GROUP_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_GROUP_NAME + " TEXT UNIQUE NOT NULL, " +
                    COLUMN_DESCRIPTION + " TEXT, " +
                    COLUMN_GROUP_COLOR + " TEXT" +
                    ")";
            db.execSQL(createGroupsTable);
            
            String createAttendanceTable = "CREATE TABLE " + TABLE_ATTENDANCE + " (" +
                    COLUMN_ATT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_ID + " INTEGER, " +
                    COLUMN_DATE + " TEXT NOT NULL, " +
                    COLUMN_STATUS + " TEXT NOT NULL, " +
                    COLUMN_NOTES + " TEXT, " +
                    "FOREIGN KEY(" + COLUMN_ID + ") REFERENCES " + TABLE_STUDENTS + "(" + COLUMN_ID + ")" +
                    ")";
            db.execSQL(createAttendanceTable);
        }
    }

    public boolean addStudent(Student student) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ID, student.getId());
        values.put(COLUMN_NAME, student.getName());
        values.put(COLUMN_EMAIL, student.getEmail());
        values.put(COLUMN_PHONE, student.getPhone());
        values.put(COLUMN_GENDER, student.getGender());
        
        long result = db.insert(TABLE_STUDENTS, null, values);
        db.close();
        return result != -1; // Returns true if insert was successful
    }

    public List<Student> getAllStudents() {
        List<Student> studentList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_STUDENTS + " ORDER BY " + COLUMN_ID;
        
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);
        
        if (cursor.moveToFirst()) {
            do {
                Student student = new Student();
                student.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                student.setName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME)));
                student.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL)));
                student.setPhone(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PHONE)));
                student.setGender(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_GENDER)));
                studentList.add(student);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return studentList;
    }

    public Student getStudentById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_STUDENTS, 
                new String[]{COLUMN_ID, COLUMN_NAME, COLUMN_EMAIL, COLUMN_PHONE, COLUMN_GENDER},
                COLUMN_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null, null);
        
        Student student = null;
        if (cursor != null && cursor.moveToFirst()) {
            student = new Student();
            student.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
            student.setName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME)));
            student.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL)));
            student.setPhone(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PHONE)));
            student.setGender(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_GENDER)));
            cursor.close();
        }
        db.close();
        return student;
    }

    public void populateInitialData() {
        // Check if data already exists
        if (getAllStudents().size() > 0) {
            return; // Data already exists
        }

        // Add all students from the provided list
        addStudent(new Student(21726, "Shema Patrick", "Shemapatrickk@gmail.com", "0789616154", "Male"));
        addStudent(new Student(21845, "Mucyo yakin ken", "yakinken@gmail.com", "0780859422", "Male"));
        addStudent(new Student(22838, "IGITANGAZA EDDY SAMUEL", "igitangazaeddy1@gmail.com", "0788348272", "Male"));
        addStudent(new Student(23036, "Prince BIMENYIMANA", "princelouissevelin@gmail.com", "", "Male"));
        addStudent(new Student(24168, "FOUMBOULOU Eric", "Hervinnpo@gmail.com", "0782597976", "Male"));
        addStudent(new Student(24780, "Kayigire Jacques", "kayjack776@gmail.com", "0780784244", "Male"));
        addStudent(new Student(24881, "Cyubahiro eddy prince", "Cyubahiroeddyprince@gmail.com", "0786421600", "Male"));
        addStudent(new Student(25076, "Kabare Calvin", "calvinwezzy02@gmail.com", "0789570929", "Male"));
        addStudent(new Student(25156, "TSAMBA Huberthe Marthina", "thm29003@gmail.com", "0785206923", "Female"));
        addStudent(new Student(25350, "Irafasha Pacifique", "irapac40@gmail.com", "0781552424", "Male"));
        addStudent(new Student(25489, "Munezero Ange", "munezero05200@gmail.com", "0783172388", "Female"));
        addStudent(new Student(25512, "Ndahindurwa Gael", "ndahindurwagaelle@gmail.com", "0784111843", "Female"));
        addStudent(new Student(25561, "Mugisha Ben", "mugishaben626@gmail.com", "", "Male"));
        addStudent(new Student(25862, "Ezeugo-Ugonu Solomon. O", "sollyjay2001@gmail.com", "0792525565", "Male"));
        addStudent(new Student(25866, "Umwizerwa Natete Belyse", "natetebelyse12@gmail.com", "0792528382", "Female"));
        addStudent(new Student(25875, "IRIZA Yvonne", "irizayvonne@gmail.com", "0786121933", "Female"));
        addStudent(new Student(25876, "Abikunda Mugisha", "abikundamugisha6@gmail.com", "", "Male"));
        addStudent(new Student(25918, "Ingabire Nzaramba Ritha", "rithanzaramba@gmail.com", "", "Female"));
        addStudent(new Student(25961, "Irankunda Badaga Steven", "badagasteven6@gmail.com", "0788883986", "Male"));
        addStudent(new Student(25982, "mucyo kevin", "mucyokevin17@gmail.com", "0789444546", "Male"));
        addStudent(new Student(26017, "Tesi Divine", "tesidivine60@gmail.com", "0790767950", "Female"));
        addStudent(new Student(26020, "Murungi Deborah", "deborahmurungi5@gmail.com", "0785541823", "Female"));
        addStudent(new Student(26025, "AKENDENGUE Vann Alex", "alexoguizi@gmail.com", "0790005403", "Male"));
        addStudent(new Student(26026, "Irakoze Jessica", "jessicairakoze4@gmail.com", "0791903576", "Female"));
        addStudent(new Student(26035, "ISHEMA NGABO Ange", "inange74@gmail.com", "0783990705", "Female"));
        addStudent(new Student(26039, "Umutoni Gloria", "gloriaumutoni765@gmail.com", "0789072347", "Female"));
        addStudent(new Student(26043, "Mugeni anualitte", "mugenianualite@gmail.com", "0787352525", "Female"));
        addStudent(new Student(26044, "IZIBYOSE Victoire", "vizibyose@gmail.com", "", "Female"));
        addStudent(new Student(26063, "Murerwa Grace", "gracemurerwa650@gmail.com", "0791801449", "Female"));
        addStudent(new Student(26073, "UMUGWANEZA Aimée", "umu1aimee@gmail.com", "0786243990", "Female"));
        addStudent(new Student(26077, "Mutoni Marie", "mutonimarie4@gmail.com", "", "Female"));
        addStudent(new Student(26092, "Muhire Samuel", "samuelmuhire91@gmail.com", "0784220054", "Male"));
    }

    // User management methods
    public boolean addUser(User user) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USERNAME, user.getUsername());
        values.put(COLUMN_PASSWORD, user.getPassword());
        values.put(COLUMN_USER_EMAIL, user.getEmail());
        
        long result = db.insert(TABLE_USERS, null, values);
        db.close();
        return result != -1;
    }

    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_USER_ID};
        String selection = COLUMN_USERNAME + " = ? AND " + COLUMN_PASSWORD + " = ?";
        String[] selectionArgs = {username, password};
        
        Cursor cursor = db.query(TABLE_USERS, columns, selection, selectionArgs, null, null, null);
        int count = cursor.getCount();
        cursor.close();
        db.close();
        
        return count > 0;
    }

    public boolean checkUsernameExists(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_USER_ID};
        String selection = COLUMN_USERNAME + " = ?";
        String[] selectionArgs = {username};
        
        Cursor cursor = db.query(TABLE_USERS, columns, selection, selectionArgs, null, null, null);
        int count = cursor.getCount();
        cursor.close();
        db.close();
        
        return count > 0;
    }

    public User getUserByUsername(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_USER_ID, COLUMN_USERNAME, COLUMN_PASSWORD, COLUMN_USER_EMAIL};
        String selection = COLUMN_USERNAME + " = ?";
        String[] selectionArgs = {username};
        
        Cursor cursor = db.query(TABLE_USERS, columns, selection, selectionArgs, null, null, null);
        
        User user = null;
        if (cursor != null && cursor.moveToFirst()) {
            user = new User();
            user.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_USER_ID)));
            user.setUsername(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USERNAME)));
            user.setPassword(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PASSWORD)));
            user.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_EMAIL)));
            cursor.close();
        }
        db.close();
        return user;
    }

    public void createDefaultAdmin() {
        // Check if admin user already exists
        if (!checkUsernameExists("admin")) {
            User admin = new User("admin", "admin123", "admin@studentmanagement.com");
            addUser(admin);
        }
    }

    // Attendance methods
    public boolean saveAttendance(Attendance attendance) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ID, attendance.getStudentId());
        values.put(COLUMN_DATE, attendance.getDate());
        values.put(COLUMN_STATUS, attendance.getStatus());
        values.put(COLUMN_NOTES, attendance.getNotes());
        
        long result = db.insert(TABLE_ATTENDANCE, null, values);
        db.close();
        return result != -1;
    }

    public Attendance getAttendanceByStudentAndDate(int studentId, String date) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_ATTENDANCE,
                new String[]{COLUMN_ATT_ID, COLUMN_ID, COLUMN_DATE, COLUMN_STATUS, COLUMN_NOTES},
                COLUMN_ID + "=? AND " + COLUMN_DATE + "=?",
                new String[]{String.valueOf(studentId), date}, null, null, null, null);
        
        Attendance attendance = null;
        if (cursor != null && cursor.moveToFirst()) {
            attendance = new Attendance();
            attendance.setStudentId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
            attendance.setDate(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DATE)));
            attendance.setStatus(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STATUS)));
            attendance.setNotes(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOTES)));
            cursor.close();
        }
        db.close();
        return attendance;
    }

    // Performance methods
    public boolean addStudentPerformance(StudentPerformance performance) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ID, performance.getStudentId());
        values.put(COLUMN_SUBJECT, performance.getSubject());
        values.put(COLUMN_GRADE, performance.getGrade());
        values.put(COLUMN_SEMESTER, performance.getSemester());
        values.put(COLUMN_YEAR, performance.getYear());
        
        long result = db.insert(TABLE_PERFORMANCE, null, values);
        db.close();
        return result != -1;
    }

    public List<StudentPerformance> getStudentPerformance(int studentId) {
        List<StudentPerformance> performanceList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_PERFORMANCE,
                new String[]{COLUMN_PERF_ID, COLUMN_ID, COLUMN_SUBJECT, COLUMN_GRADE, COLUMN_SEMESTER, COLUMN_YEAR},
                COLUMN_ID + "=?",
                new String[]{String.valueOf(studentId)}, null, null, null, null);
        
        if (cursor.moveToFirst()) {
            do {
                StudentPerformance performance = new StudentPerformance();
                performance.setStudentId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                performance.setSubject(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SUBJECT)));
                performance.setGrade(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_GRADE)));
                performance.setSemester(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SEMESTER)));
                performance.setYear(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_YEAR)));
                performanceList.add(performance);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return performanceList;
    }
}
