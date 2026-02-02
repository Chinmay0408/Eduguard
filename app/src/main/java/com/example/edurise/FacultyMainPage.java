package com.example.edurise;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.edurise.fragments.AnalyticsFragment;
import com.example.edurise.fragments.CollegesFragment;
import com.example.edurise.fragments.DashboardFragment;
import com.example.edurise.fragments.ProfileFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class FacultyMainPage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_faculty_main_page);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        loadFragment(new DashboardFragment());

        bottomNav.setOnItemSelectedListener(item -> {

            Fragment selectedFragment = null;

            if (item.getItemId() == R.id.nav_dashboard) {
                selectedFragment = new FacultyDashboardFragment();

            } else if (item.getItemId() == R.id.nav_colleges) {
                selectedFragment = new FacultyCollegesFragment();

            } else if (item.getItemId() == R.id.nav_analytics) {
                selectedFragment = new FacultyAnalyticsFragment();

            } else if (item.getItemId() == R.id.nav_profile) {
                selectedFragment = new FacultyProfileFragment();
            }

            if (selectedFragment != null) {
                loadFragment(selectedFragment);
            }

            return true;
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}
