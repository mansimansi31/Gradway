package com.example.gradway;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileSetupActivity extends AppCompatActivity {

    private EditText etFullName, etEmail, etCourse, etSkills, etSector, etLocation, etGraduationYear;
    private Button btnSaveProfile;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_setup);

        // Connect screen to the local Room database.
        db = AppDatabase.getDatabase(this);

        etFullName = findViewById(R.id.etFullName);
        etEmail = findViewById(R.id.etEmail);
        etCourse = findViewById(R.id.etCourse);
        etSkills = findViewById(R.id.etSkills);
        etSector = findViewById(R.id.etSector);
        etLocation = findViewById(R.id.etLocation);
        etGraduationYear = findViewById(R.id.etGraduationYear);
        btnSaveProfile = findViewById(R.id.btnSaveProfile);

        btnSaveProfile.setOnClickListener(v -> saveProfile());
    }

    private void saveProfile() {
        String fullName = etFullName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String course = etCourse.getText().toString().trim();
        String skills = etSkills.getText().toString().trim();
        String sector = etSector.getText().toString().trim();
        String location = etLocation.getText().toString().trim();
        String graduationYear = etGraduationYear.getText().toString().trim();

        if (TextUtils.isEmpty(fullName)) {
            etFullName.setError("Please enter your full name");
            etFullName.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(email)) {
            etEmail.setError("Please enter your email address");
            etEmail.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(course)) {
            etCourse.setError("Please enter your course");
            etCourse.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(sector)) {
            etSector.setError("Please enter your preferred sector");
            etSector.requestFocus();
            return;
        }

        UserProfile profile = new UserProfile(
                fullName,
                email,
                course,
                skills,
                sector,
                location,
                graduationYear
        );

        db.userProfileDao().insertProfile(profile);

        Toast.makeText(this, "Profile saved successfully", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(ProfileSetupActivity.this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}