package com.example.gradway;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.List;

/*
 * Displays upcoming application reminders.
 * It reads saved jobs from Room and allows the user to trigger a reminder notification.
 */
public class Reminders extends Fragment {

    private AppDatabase db;
    private TextView tvReminderList;
    private Button btnSendReminder;

    public Reminders() {
        // Required empty constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_reminders, container, false);

        db = AppDatabase.getDatabase(requireContext());

        tvReminderList = view.findViewById(R.id.tvReminderList);
        btnSendReminder = view.findViewById(R.id.btnSendReminder);

        loadSavedDeadlines();

        btnSendReminder.setOnClickListener(v -> sendReminderNotification());

        return view;
    }

    /*
     * Loads saved applications and shows their deadlines on the reminders screen.
     */
    private void loadSavedDeadlines() {
        List<JobApplication> jobs = db.jobApplicationDao().getAllJobApplications();

        if (jobs.isEmpty()) {
            tvReminderList.setText("No saved deadlines yet. Save a job first to create reminders.");
            return;
        }

        StringBuilder text = new StringBuilder();

        for (JobApplication job : jobs) {
            text.append("• ")
                    .append(job.getJobTitle())
                    .append(" @ ")
                    .append(job.getCompanyName())
                    .append("\nDeadline: ")
                    .append(job.getDeadline())
                    .append("\n\n");
        }

        tvReminderList.setText(text.toString().trim());
    }

    /*
     * Sends a simple reminder notification using the nearest saved application.
     */
    private void sendReminderNotification() {
        List<JobApplication> jobs = db.jobApplicationDao().getAllJobApplications();

        if (jobs.isEmpty()) {
            NotificationHelper.showCustomNotification(
                    requireContext(),
                    "GradWay Reminder",
                    "No saved applications found. Add a job first."
            );
            return;
        }

        JobApplication job = jobs.get(0);

        NotificationHelper.showCustomNotification(
                requireContext(),
                "GradWay Deadline Reminder",
                job.getJobTitle() + " deadline: " + job.getDeadline()
        );
    }

    @Override
    public void onResume() {
        super.onResume();

        if (db != null) {
            loadSavedDeadlines();
        }
    }
}