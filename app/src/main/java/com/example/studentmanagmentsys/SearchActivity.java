package com.example.studentmanagmentsys;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class SearchActivity extends AppCompatActivity {
    private EditText editTextSearch;
    private Spinner spinnerFilter;
    private ListView listViewResults;
    private TextView textViewResultsCount;
    private DatabaseHelper dbHelper;
    private List<Student> allStudents;
    private List<Student> filteredStudents;
    private ArrayAdapter<Student> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        // Initialize views
        editTextSearch = findViewById(R.id.editTextSearch);
        spinnerFilter = findViewById(R.id.spinnerFilter);
        listViewResults = findViewById(R.id.listViewResults);
        textViewResultsCount = findViewById(R.id.textViewResultsCount);

        dbHelper = new DatabaseHelper(this);
        allStudents = dbHelper.getAllStudents();
        filteredStudents = new ArrayList<>(allStudents);

        setupSpinner();
        setupSearch();
        setupListView();
        updateResults();
    }

    private void setupSpinner() {
        String[] filterOptions = {"All Students", "Male Only", "Female Only", "With Email", "With Phone"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, 
                android.R.layout.simple_spinner_item, filterOptions);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFilter.setAdapter(spinnerAdapter);

        spinnerFilter.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                applyFilters();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void setupSearch() {
        editTextSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                applyFilters();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void setupListView() {
        adapter = new ArrayAdapter<Student>(this, 
                android.R.layout.simple_list_item_1, filteredStudents) {
            @Override
            public android.view.View getView(int position, android.view.View convertView, android.view.ViewGroup parent) {
                android.view.View view = super.getView(position, convertView, parent);
                TextView textView = (TextView) view.findViewById(android.R.id.text1);
                textView.setTextSize(16);
                textView.setPadding(16, 16, 16, 16);
                return view;
            }
        };
        listViewResults.setAdapter(adapter);

        listViewResults.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Student selectedStudent = filteredStudents.get(position);
                
                Intent intent = new Intent(SearchActivity.this, StudentDetailActivity.class);
                intent.putExtra("studentId", selectedStudent.getId());
                intent.putExtra("studentName", selectedStudent.getName());
                intent.putExtra("studentEmail", selectedStudent.getEmail());
                intent.putExtra("studentPhone", selectedStudent.getPhone());
                intent.putExtra("studentGender", selectedStudent.getGender());
                
                startActivity(intent);
            }
        });
    }

    private void applyFilters() {
        String searchQuery = editTextSearch.getText().toString().toLowerCase();
        String filterType = spinnerFilter.getSelectedItem().toString();
        
        filteredStudents.clear();
        
        for (Student student : allStudents) {
            boolean matchesSearch = searchQuery.isEmpty() ||
                    student.getName().toLowerCase().contains(searchQuery) ||
                    String.valueOf(student.getId()).contains(searchQuery) ||
                    (student.getEmail() != null && student.getEmail().toLowerCase().contains(searchQuery));
            
            boolean matchesFilter = true;
            switch (filterType) {
                case "Male Only":
                    matchesFilter = "Male".equals(student.getGender());
                    break;
                case "Female Only":
                    matchesFilter = "Female".equals(student.getGender());
                    break;
                case "With Email":
                    matchesFilter = student.getEmail() != null && !student.getEmail().isEmpty();
                    break;
                case "With Phone":
                    matchesFilter = student.getPhone() != null && !student.getPhone().isEmpty();
                    break;
            }
            
            if (matchesSearch && matchesFilter) {
                filteredStudents.add(student);
            }
        }
        
        updateResults();
    }

    private void updateResults() {
        adapter.notifyDataSetChanged();
        textViewResultsCount.setText("Found " + filteredStudents.size() + " students");
    }
}
