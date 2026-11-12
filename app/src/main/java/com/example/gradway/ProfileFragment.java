package com.example.gradway;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ProfileFragment extends Fragment {

    private TextView tvFullName, tvEmail, tvCourse, tvSkills, tvSector, tvLocation, tvGraduationYear;
    private Button btnEditProfile;

    private AppDatabase db;

    public ProfileFragment() {
        // empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        tvFullName = view.findViewById(R.id.tvFullName);
        tvEmail = view.findViewById(R.id.tvEmail);
        tvCourse = view.findViewById(R.id.tvCourse);
        tvSkills = view.findViewById(R.id.tvSkills);
        tvSector = view.findViewById(R.id.tvSector);
        tvLocation = view.findViewById(R.id.tvLocation);
        tvGraduationYear = view.findViewById(R.id.tvGraduationYear);
        btnEditProfile = view.findViewById(R.id.btnEditProfile);

        db = AppDatabase.getDatabase(requireContext());

        loadProfileData();

        btnEditProfile.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), ProfileSetupActivity.class);
            startActivity(intent);
        });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadProfileData();
    }

    private void loadProfileData() {
        if (db == null) return;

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
            tvFullName.setText("Not set");
            tvEmail.setText("Not set");
            tvCourse.setText("Not set");
            tvSkills.setText("Not set");
            tvSector.setText("Not set");
            tvLocation.setText("Not set");
            tvGraduationYear.setText("Not set");
        }
    }
}
