package com.example.edurise.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.edurise.R;
import com.example.edurise.models.CollegeModel;

import java.util.List;

public class CollegesAdapter extends RecyclerView.Adapter<CollegesAdapter.Holder> {

    List<CollegeModel> list;

    public CollegesAdapter(List<CollegeModel> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new Holder(LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_college, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull Holder h, int pos) {
        CollegeModel c = list.get(pos);
        h.name.setText(c.name);
        h.city.setText(c.city);
        h.admin.setText("Admin: " + c.adminEmail);
        h.students.setText("Students: " + c.totalStudents);
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class Holder extends RecyclerView.ViewHolder {
        TextView name, city, admin, students;
        Holder(View v) {
            super(v);
            name = v.findViewById(R.id.tv_name);
            city = v.findViewById(R.id.tv_city);
            admin = v.findViewById(R.id.tv_admin);
            students = v.findViewById(R.id.tv_students);
        }
    }
}
