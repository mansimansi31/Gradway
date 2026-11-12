package com.example.gradway;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/*
 * Adapter for the Search screen.
 * It displays job listings and allows the user to save a role into Room.
 */
public class SearchJobAdapter extends RecyclerView.Adapter<SearchJobAdapter.SearchJobViewHolder> {

    private final List<JobApplication> searchJobs;

    public SearchJobAdapter(List<JobApplication> searchJobs) {
        this.searchJobs = searchJobs;
    }

    @NonNull
    @Override
    public SearchJobViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_search_job, parent, false);

        return new SearchJobViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SearchJobViewHolder holder, int position) {
        JobApplication job = searchJobs.get(position);

        holder.tvSearchJobTitle.setText(job.getJobTitle());
        holder.tvSearchCompany.setText(job.getCompanyName() + " • " + job.getLocation());
        holder.tvSearchDeadline.setText("Deadline: " + job.getDeadline());

        holder.btnSaveSearchJob.setOnClickListener(v -> {
            AppDatabase db = AppDatabase.getDatabase(v.getContext());

            JobApplication savedJob = new JobApplication(
                    job.getCompanyName(),
                    job.getJobTitle(),
                    job.getLocation(),
                    job.getApplicationDate(),
                    job.getDeadline(),
                    "Saved"
            );

            db.jobApplicationDao().insert(savedJob);

            Toast.makeText(v.getContext(), "Job saved to tracker", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return searchJobs.size();
    }

    static class SearchJobViewHolder extends RecyclerView.ViewHolder {

        TextView tvSearchJobTitle, tvSearchCompany, tvSearchDeadline;
        Button btnSaveSearchJob;

        public SearchJobViewHolder(@NonNull View itemView) {
            super(itemView);

            tvSearchJobTitle = itemView.findViewById(R.id.tvSearchJobTitle);
            tvSearchCompany = itemView.findViewById(R.id.tvSearchCompany);
            tvSearchDeadline = itemView.findViewById(R.id.tvSearchDeadline);
            btnSaveSearchJob = itemView.findViewById(R.id.btnSaveSearchJob);
        }
    }
}