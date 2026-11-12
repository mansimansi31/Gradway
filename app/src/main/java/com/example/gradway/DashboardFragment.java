package com.example.gradway;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

/*
 * DashboardFragment shows a summary of the user's saved applications.
 * It reads real application data from Room instead of using fixed demo values.
 */
public class DashboardFragment extends Fragment {

    private AppDatabase db;

    public DashboardFragment() {
        super(R.layout.fragment_dashboard);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        db = AppDatabase.getDatabase(requireContext());

        TextView tvUpcoming = view.findViewById(R.id.tvUpcoming);
        TextView tvTotalApplications = view.findViewById(R.id.tvTotalApplications);
        TextView tvInterviewCount = view.findViewById(R.id.tvInterviewCount);
        TextView tvDeadlineCount = view.findViewById(R.id.tvDeadlineCount);

        RecyclerView rv = view.findViewById(R.id.rvApplications);
        Button btn = view.findViewById(R.id.btnTestReminder);

        rv.setLayoutManager(new LinearLayoutManager(requireContext()));

        loadDashboardData(tvUpcoming, tvTotalApplications, tvInterviewCount, tvDeadlineCount, rv);

        btn.setOnClickListener(v -> sendDashboardReminder());
    }

    /*
     * Loads saved jobs from Room and updates the dashboard summary,
     * upcoming deadlines list, and recent applications list.
     */
    private void loadDashboardData(TextView tvUpcoming,
                                   TextView tvTotalApplications,
                                   TextView tvInterviewCount,
                                   TextView tvDeadlineCount,
                                   RecyclerView rv) {

        List<JobApplication> savedJobs = db.jobApplicationDao().getAllJobApplications();

        int interviewCount = 0;
        int deadlineCount = 0;

        StringBuilder upcomingText = new StringBuilder();
        List<ApplicationItem> dashboardItems = new ArrayList<>();

        for (JobApplication job : savedJobs) {
            if ("Interview".equalsIgnoreCase(job.getStatus())) {
                interviewCount++;
            }

            if (job.getDeadline() != null && !job.getDeadline().trim().isEmpty()
                    && !"Check listing".equalsIgnoreCase(job.getDeadline())) {
                deadlineCount++;
            }

            upcomingText.append("• ")
                    .append(job.getDeadline())
                    .append(": ")
                    .append(job.getJobTitle())
                    .append(" @ ")
                    .append(job.getCompanyName())
                    .append("\n");

            dashboardItems.add(new ApplicationItem(
                    job.getJobTitle(),
                    job.getCompanyName(),
                    job.getStatus(),
                    job.getDeadline()
            ));
        }

        tvTotalApplications.setText(String.valueOf(savedJobs.size()));
        tvInterviewCount.setText(String.valueOf(interviewCount));
        tvDeadlineCount.setText(String.valueOf(deadlineCount));

        if (savedJobs.isEmpty()) {
            tvUpcoming.setText("No saved applications yet. Add an application to start tracking deadlines.");
        } else {
            tvUpcoming.setText(upcomingText.toString().trim());
        }

        rv.setAdapter(new ApplicationAdapter(dashboardItems));
    }

    /*
     * Sends a quick reminder notification using the first saved application.
     * The automatic background checks are handled separately by WorkManager.
     */
    private void sendDashboardReminder() {
        List<JobApplication> jobs = db.jobApplicationDao().getAllJobApplications();

        if (!jobs.isEmpty()) {
            JobApplication job = jobs.get(0);

            NotificationHelper.showCustomNotification(
                    requireContext(),
                    "GradWay Deadline Reminder",
                    job.getJobTitle() + " deadline: " + job.getDeadline()
            );
        } else {
            NotificationHelper.showCustomNotification(
                    requireContext(),
                    "GradWay Reminder",
                    "No saved applications found."
            );
        }
    }

    @Override
    public void onResume() {
        super.onResume();

        View view = getView();
        if (view != null && db != null) {
            TextView tvUpcoming = view.findViewById(R.id.tvUpcoming);
            TextView tvTotalApplications = view.findViewById(R.id.tvTotalApplications);
            TextView tvInterviewCount = view.findViewById(R.id.tvInterviewCount);
            TextView tvDeadlineCount = view.findViewById(R.id.tvDeadlineCount);
            RecyclerView rv = view.findViewById(R.id.rvApplications);

            loadDashboardData(tvUpcoming, tvTotalApplications, tvInterviewCount, tvDeadlineCount, rv);
        }
    }
}