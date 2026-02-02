package com.example.edurise;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.example.edurise.models.CollegeModel;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

public class FacultyCollegesFragment extends Fragment {

    RecyclerView recyclerView;
    TextView tvTotalColleges, tvTotalStudents;
    List<CollegeModel> list = new ArrayList<>();
    FirebaseFirestore db;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_colleges_faculty, container, false);
        return v;
    }
}
