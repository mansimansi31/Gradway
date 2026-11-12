package com.example.gradway;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ApplicationAdapter extends RecyclerView.Adapter<ApplicationAdapter.VH> {

    private final List<ApplicationItem> items;

    /*
     * Adapter used on the dashboard to display a short list of applications.
     * It converts ApplicationItem objects into rows inside the RecyclerView.
     */
    public ApplicationAdapter(List<ApplicationItem> items) {
        this.items = items;
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvJobTitle, tvCompany, tvStatusDeadline;

        VH(@NonNull View itemView) {
            super(itemView);
            tvJobTitle = itemView.findViewById(R.id.tvJobTitle);
            tvCompany = itemView.findViewById(R.id.tvCompany);
            tvStatusDeadline = itemView.findViewById(R.id.tvStatusDeadline);
        }
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_application, parent, false);
        return new VH(v);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        ApplicationItem it = items.get(position);
        holder.tvJobTitle.setText(it.title);
        holder.tvCompany.setText(it.company);
        holder.tvStatusDeadline.setText("Status: " + it.status + " | Deadline: " + it.deadline);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}