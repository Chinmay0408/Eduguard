package com.example.edurise.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.example.edurise.R;
import com.google.firebase.firestore.FirebaseFirestore;

public class DashboardFragment extends Fragment {

    TextView tvStudents, tvTeachers, tvColleges, tvRisk, tvAttendanceText;
    ProgressBar attendanceProgress;
    FirebaseFirestore db;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);

        tvStudents = view.findViewById(R.id.tv_students);
        tvTeachers = view.findViewById(R.id.tv_teachers);
        tvColleges = view.findViewById(R.id.tv_colleges);
        tvRisk = view.findViewById(R.id.tv_risk);
        tvAttendanceText = view.findViewById(R.id.tv_attendance_text);
        attendanceProgress = view.findViewById(R.id.progress_attendance);

        db = FirebaseFirestore.getInstance();
        loadDashboardData();

        return view;
    }

    private void loadDashboardData() {

        db.collection("Users").get().addOnSuccessListener(snapshot -> {

            int students = 0;
            int teachers = 0;

            for (var doc : snapshot) {
                String role = doc.getString("usertype");

                if ("Student".equalsIgnoreCase(role)) {
                    students++;
                } else if ("Teacher".equalsIgnoreCase(role)) {
                    teachers++;
                }
            }

            tvStudents.setText(String.valueOf(students));
            tvTeachers.setText(String.valueOf(teachers));

            tvColleges.setText("5");
            tvRisk.setText("12");

            int attendance = 72;
            attendanceProgress.setProgress(attendance);
            tvAttendanceText.setText("Average Attendance: " + attendance + "%");
        });
    }
}
