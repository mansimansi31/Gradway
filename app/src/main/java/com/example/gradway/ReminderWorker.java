package com.example.gradway;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import java.util.List;

/*
 * Background worker that checks saved job applications and sends reminder notifications for upcoming deadlines.
 */
public class ReminderWorker extends Worker {

    public ReminderWorker(@NonNull Context context,
                          @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
    }

    @NonNull
    @Override
    public Result doWork() {
        AppDatabase db = AppDatabase.getDatabase(getApplicationContext());
        List<JobApplication> jobs = db.jobApplicationDao().getAllJobApplications();

        if (jobs.isEmpty()) {
            return Result.success();
        }

        int reminderCount = Math.min(jobs.size(), 3);

        for (int i = 0; i < reminderCount; i++) {
            JobApplication job = jobs.get(i);

            NotificationHelper.showCustomNotification(
                    getApplicationContext(),
                    "GradWay Reminder",
                    job.getJobTitle() + " deadline: " + job.getDeadline()
            );
        }

        return Result.success();
    }
}