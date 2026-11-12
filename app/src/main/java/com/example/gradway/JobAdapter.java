package com.example.gradway;

import android.app.AlertDialog;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/*
 * Adapter used by the Tracker screen.
 * It displays saved job applications and allows users to delete an application.
 */
public class JobAdapter extends RecyclerView.Adapter<JobAdapter.JobViewHolder> {

    private final List<JobApplication> jobList;

    public JobAdapter(List<JobApplication> jobList) {
        this.jobList = jobList;
    }

    @NonNull
    @Override
    public JobViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.job_item, parent, false);

        return new JobViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull JobViewHolder holder, int position) {
        JobApplication job = jobList.get(position);

        holder.tvJobTitle.setText(job.getJobTitle());
        holder.tvCompanyDeadline.setText(job.getCompanyName() + " • Deadline: " + job.getDeadline());
        holder.tvLocation.setText(job.getLocation());
        holder.tvStatus.setText(job.getStatus());

        setStatusStyle(holder.tvStatus, job.getStatus());

        // Tap a job card to update its application status.
        holder.itemView.setOnClickListener(v -> {
            String[] statuses = {"Applied", "Interview", "Offer", "Rejected"};

            new AlertDialog.Builder(v.getContext())
                    .setTitle("Update application status")
                    .setItems(statuses, (dialog, which) -> {
                        String selectedStatus = statuses[which];

                        AppDatabase db = AppDatabase.getDatabase(v.getContext());
                        job.setStatus(selectedStatus);
                        db.jobApplicationDao().update(job);

                        holder.tvStatus.setText(selectedStatus);
                        setStatusStyle(holder.tvStatus, selectedStatus);

                        Toast.makeText(v.getContext(), "Status updated to " + selectedStatus, Toast.LENGTH_SHORT).show();
                    })
                    .show();
        });

        holder.itemView.setOnLongClickListener(v -> {
            new AlertDialog.Builder(v.getContext())
                    .setTitle("Delete application")
                    .setMessage("Do you want to delete this saved application?")
                    .setPositiveButton("Delete", (dialog, which) -> {
                        AppDatabase db = AppDatabase.getDatabase(v.getContext());
                        db.jobApplicationDao().delete(job);

                        int currentPosition = holder.getAdapterPosition();
                        if (currentPosition != RecyclerView.NO_POSITION) {
                            jobList.remove(currentPosition);
                            notifyItemRemoved(currentPosition);
                        }

                        Toast.makeText(v.getContext(), "Application deleted", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();

            return true;
        });
    }

    /*
     * Gives each application status a different colour.
     * This makes the tracker easier to scan quickly.
     */
    private void setStatusStyle(TextView statusView, String status) {
        if (status == null) {
            status = "";
        }

        if ("Interview".equalsIgnoreCase(status)) {
            statusView.setBackgroundColor(Color.parseColor("#DCFCE7"));
            statusView.setTextColor(Color.parseColor("#166534"));

        } else if ("Offer".equalsIgnoreCase(status)) {
            statusView.setBackgroundColor(Color.parseColor("#FEF3C7"));
            statusView.setTextColor(Color.parseColor("#92400E"));

        } else if ("Rejected".equalsIgnoreCase(status)) {
            statusView.setBackgroundColor(Color.parseColor("#FEE2E2"));
            statusView.setTextColor(Color.parseColor("#991B1B"));

        } else {
            statusView.setBackgroundColor(Color.parseColor("#DBEAFE"));
            statusView.setTextColor(Color.parseColor("#1D4ED8"));
        }
    }

    @Override
    public int getItemCount() {
        return jobList.size();
    }

    static class JobViewHolder extends RecyclerView.ViewHolder {

        TextView tvJobTitle, tvCompanyDeadline, tvLocation, tvStatus;

        public JobViewHolder(@NonNull View itemView) {
            super(itemView);

            tvJobTitle = itemView.findViewById(R.id.tvJobTitle);
            tvCompanyDeadline = itemView.findViewById(R.id.tvCompanyDeadline);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }
    }
}