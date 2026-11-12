package com.example.gradway;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import java.util.List;

public class Tracker extends Fragment {

    private RecyclerView recyclerJobs;
    private Button btnAddNewApplication;
    private AppDatabase db;

    public Tracker() {
        // Required empty constructor for the fragment
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_tracker, container, false);

        recyclerJobs = view.findViewById(R.id.recyclerJobs);
        btnAddNewApplication = view.findViewById(R.id.btnAddNewApplication);

        // Use the shared Room database instance for saved applications.
        db = AppDatabase.getDatabase(requireContext());

        loadSavedApplications();

        btnAddNewApplication.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), AddJobActivity.class);
            startActivity(intent);
        });

        return view;
    }

    private void loadSavedApplications() {
        List<JobApplication> jobs = db.jobApplicationDao().getAllJobApplications();

        JobAdapter adapter = new JobAdapter(jobs);
        recyclerJobs.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerJobs.setAdapter(adapter);
    }

    @Override
    public void onResume() {
        super.onResume();

        // Refresh the list when returning from the Add Job screen.
        if (db != null) {
            loadSavedApplications();
        }
    }
}