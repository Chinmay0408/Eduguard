package com.example.edurise;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

public class MainActivity extends AppCompatActivity {

    EditText gmailET, passET;
    AppCompatButton loginBtn;
    Spinner spinnerPortal;

    FirebaseAuth mAuth;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Initialize views
        gmailET = findViewById(R.id.login_gmail);
        passET = findViewById(R.id.login_password);
        loginBtn = findViewById(R.id.loginButton);
        spinnerPortal = findViewById(R.id.spinnerPortal);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        setupSpinner();

        // Clear hint on focus
        gmailET.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) gmailET.setHint("");
        });

        passET.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) passET.setHint("");
        });

        // Login click
        loginBtn.setOnClickListener(v -> {
            String email = gmailET.getText().toString().trim();
            String password = passET.getText().toString().trim();
            String selectedRole = spinnerPortal.getSelectedItem().toString();

            boolean hasError = false;

            if (email.isEmpty()) {
                gmailET.setError("Enter email");
                hasError = true;
            }

            if (password.isEmpty()) {
                passET.setError("Enter password");
                hasError = true;
            }

            if (selectedRole.equals("Select Portal")) {
                Toast.makeText(this, "Please select portal", Toast.LENGTH_SHORT).show();
                hasError = true;
            }

            if (hasError) return;

            mAuth.signInWithEmailAndPassword(email, password)
                    .addOnSuccessListener(authResult -> {
                        FirebaseUser user = mAuth.getCurrentUser();
                        if (user != null) {
                            checkUserRole(user.getUid(), selectedRole);
                        }
                    })
                    .addOnFailureListener(e ->
                            Toast.makeText(this, "Login failed: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                    );
        });
    }

    // Spinner setup
    private void setupSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.portal,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPortal.setAdapter(adapter);
        spinnerPortal.setSelection(0);

        spinnerPortal.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {}

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    // 🔥 MAIN ROLE CHECK LOGIC
    private void checkUserRole(String userId, String selectedRole) {

        db.collection("Users").document(userId).get()
                .addOnSuccessListener(doc -> {

                    if (!doc.exists()) {
                        Toast.makeText(this, "User data not found!", Toast.LENGTH_SHORT).show();
                        mAuth.signOut();
                        return;
                    }

                    String firestoreRole = doc.getString("role");

                    if (firestoreRole == null) {
                        Toast.makeText(this, "Role not assigned!", Toast.LENGTH_SHORT).show();
                        mAuth.signOut();
                        return;
                    }

                    // ❌ Role mismatch
                    if (!selectedRole.equalsIgnoreCase(firestoreRole)) {
                        Toast.makeText(
                                this,
                                "❌ You are not authorized for " + selectedRole,
                                Toast.LENGTH_LONG
                        ).show();
                        mAuth.signOut();
                        return;
                    }

                    // ✅ Role matched → open correct home
                    if (firestoreRole.equalsIgnoreCase("Super Admin")) {

                        startActivity(new Intent(this, SuperAdminMainPage.class));

                    } else if (firestoreRole.equalsIgnoreCase("Admin")) {

                        startActivity(new Intent(this, AdminMainPage.class));

                    } else if (firestoreRole.equalsIgnoreCase("HOD")) {

                        startActivity(new Intent(this, HodMainPage.class));

                    } else if (firestoreRole.equalsIgnoreCase("Faculty")) {

                        startActivity(new Intent(this, FacultyMainPage.class));

                    } else if (firestoreRole.equalsIgnoreCase("Parent")) {

                        startActivity(new Intent(this, ParentMainPage.class));

                    } else {

                        Toast.makeText(this, "Invalid role", Toast.LENGTH_SHORT).show();
                        mAuth.signOut();
                        return;
                    }


                    finish(); // close login page

                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    mAuth.signOut();
                });
    }
}
