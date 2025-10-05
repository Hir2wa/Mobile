package com.example.studentmanagmentsys;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.List;

public class StudentGridAdapter extends BaseAdapter {
    private Context context;
    private List<Student> students;
    private LayoutInflater inflater;

    public StudentGridAdapter(Context context, List<Student> students) {
        this.context = context;
        this.students = students;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return students.size();
    }

    @Override
    public Object getItem(int position) {
        return students.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.grid_item_student, parent, false);
            holder = new ViewHolder();
            holder.textViewId = convertView.findViewById(R.id.textViewId);
            holder.textViewName = convertView.findViewById(R.id.textViewName);
            holder.textViewGender = convertView.findViewById(R.id.textViewGender);
            holder.textViewEmail = convertView.findViewById(R.id.textViewEmail);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Student student = students.get(position);

        holder.textViewId.setText("ID: " + student.getId());
        holder.textViewName.setText(student.getName());
        holder.textViewGender.setText(student.getGender());
        holder.textViewEmail.setText(student.getEmail() != null && !student.getEmail().isEmpty() ? 
                student.getEmail() : "No email");

        // Color coding based on gender
        if ("Male".equals(student.getGender())) {
            holder.textViewGender.setTextColor(Color.parseColor("#2196F3")); // Blue
        } else {
            holder.textViewGender.setTextColor(Color.parseColor("#E91E63")); // Pink
        }

        // Color coding based on email availability
        if (student.getEmail() != null && !student.getEmail().isEmpty()) {
            holder.textViewEmail.setTextColor(Color.parseColor("#4CAF50")); // Green
        } else {
            holder.textViewEmail.setTextColor(Color.parseColor("#FF9800")); // Orange
        }

        return convertView;
    }

    static class ViewHolder {
        TextView textViewId;
        TextView textViewName;
        TextView textViewGender;
        TextView textViewEmail;
    }
}
