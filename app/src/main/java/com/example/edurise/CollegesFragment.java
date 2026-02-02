package com.example.edurise.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.edurise.R;
import com.example.edurise.adapters.CollegesAdapter;
import com.example.edurise.models.CollegeModel;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

public class CollegesFragment extends Fragment {

    RecyclerView recyclerView;
    TextView tvTotalColleges, tvTotalStudents;
    List<CollegeModel> list = new ArrayList<>();
    FirebaseFirestore db;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_colleges, container, false);

        recyclerView = v.findViewById(R.id.rv_colleges);
        tvTotalColleges = v.findViewById(R.id.tv_total_colleges);
        tvTotalStudents = v.findViewById(R.id.tv_total_students);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        db = FirebaseFirestore.getInstance();

        loadColleges();

        return v;
    }

    private void loadColleges() {
        db.collection("Colleges").get().addOnSuccessListener(snapshot -> {

            list.clear();
            int studentSum = 0;

            for (var doc : snapshot) {
                CollegeModel model = doc.toObject(CollegeModel.class);
                list.add(model);
                studentSum += model.totalStudents;
            }

            recyclerView.setAdapter(new CollegesAdapter(list));
            tvTotalColleges.setText(String.valueOf(list.size()));
            tvTotalStudents.setText(String.valueOf(studentSum));
        });
    }
}
