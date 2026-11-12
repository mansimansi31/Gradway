package com.example.gradway;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/*
 * Displays the saved student profile.
 * The profile is loaded from the local Room database.
 */
public class ProfileActivity extends AppCompatActivity {

    private TextView tvFullName, tvEmail, tvCourse, tvSkills, tvSector, tvLocation, tvGraduationYear;
    private Button btnEditProfile;

    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        tvFullName = findViewById(R.id.tvFullName);
        tvEmail = findViewById(R.id.tvEmail);
        tvCourse = findViewById(R.id.tvCourse);
        tvSkills = findViewById(R.id.tvSkills);
        tvSector = findViewById(R.id.tvSector);
        tvLocation = findViewById(R.id.tvLocation);
        tvGraduationYear = findViewById(R.id.tvGraduationYear);
        btnEditProfile = findViewById(R.id.btnEditProfile);

        // Use the shared Room database instance used across the app.
        db = AppDatabase.getDatabase(this);

        loadProfileData();

        btnEditProfile.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, ProfileSetupActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        // Reload profile when returning from the edit screen.
        loadProfileData();
    }

    /*
     * Reads the saved profile from Room and displays it on screen.
     */
    private void loadProfileData() {
        UserProfile profile = db.userProfileDao().getProfile();

        if (profile != null) {
            tvFullName.setText(profile.fullName);
            tvEmail.setText(profile.email);
            tvCourse.setText(profile.course);
            tvSkills.setText(profile.skills);
            tvSector.setText(profile.sector);
            tvLocation.setText(profile.location);
            tvGraduationYear.setText(profile.graduationYear);
        } else {
            showEmptyProfile();
        }
    }

    /*
     * Shows placeholder text when no profile has been saved yet.
     */
    private void showEmptyProfile() {
        tvFullName.setText("Not set");
        tvEmail.setText("Not set");
        tvCourse.setText("Not set");
        tvSkills.setText("Not set");
        tvSector.setText("Not set");
        tvLocation.setText("Not set");
        tvGraduationYear.setText("Not set");
    }
}