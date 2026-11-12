package com.example.gradway;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/*
 * Displays graduate job listings from the Adzuna API.
 * Users can search by keyword/location and save roles into Room for tracking.
 */
public class SearchFragment extends Fragment {

    private RecyclerView recyclerSearchJobs;
    private EditText etSearchJobs, etSearchLocation;
    private Button btnSearchJobs;

    private static final String APP_ID = "2dc78bdd";
    private static final String APP_KEY = "8661aaf2e58d5c99d2873af5ca92c0dd";

    public SearchFragment() {
        // Required empty constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_search, container, false);

        recyclerSearchJobs = view.findViewById(R.id.recyclerSearchJobs);
        recyclerSearchJobs.setLayoutManager(new LinearLayoutManager(requireContext()));

        etSearchJobs = view.findViewById(R.id.etSearchJobs);
        etSearchLocation = view.findViewById(R.id.etSearchLocation);
        btnSearchJobs = view.findViewById(R.id.btnSearchJobs);

        btnSearchJobs.setOnClickListener(v -> {
            String keyword = etSearchJobs.getText().toString().trim();
            String location = etSearchLocation.getText().toString().trim();

            if (keyword.isEmpty()) {
                keyword = "graduate";
            }

            if (location.isEmpty()) {
                location = "london";
            }

            loadApiJobs(keyword, location);
        });

        // Load default graduate roles when the screen first opens.
        loadApiJobs("graduate", "london");

        return view;
    }

    /*
     * Calls the Adzuna API using Retrofit and displays the returned jobs.
     */
    private void loadApiJobs(String keyword, String searchLocation) {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://api.adzuna.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        AdzunaApiService api = retrofit.create(AdzunaApiService.class);

        Call<AdzunaResponse> call = api.searchJobs(
                APP_ID,
                APP_KEY,
                10,
                keyword,
                searchLocation,
                "application/json"
        );

        call.enqueue(new Callback<AdzunaResponse>() {
            // API keys are stored here for prototype only.
            // In a real production app, they would be secured properly.
            @Override
            public void onResponse(@NonNull Call<AdzunaResponse> call,
                                   @NonNull Response<AdzunaResponse> response) {

                if (response.isSuccessful() && response.body() != null && response.body().results != null) {
                    List<JobApplication> jobs = new ArrayList<>();

                    String today = new SimpleDateFormat(
                            "dd MMM yyyy",
                            Locale.getDefault()
                    ).format(new Date());

                    for (AdzunaJob job : response.body().results) {
                        String company = "Unknown company";
                        String location = "Location not specified";
                        String title = "Graduate role";

                        if (job.title != null) {
                            title = job.title;
                        }

                        if (job.company != null && job.company.display_name != null) {
                            company = job.company.display_name;
                        }

                        if (job.location != null && job.location.display_name != null) {
                            location = job.location.display_name;
                        }

                        jobs.add(new JobApplication(
                                company,
                                title,
                                location,
                                today,
                                "Check listing",
                                "Open"
                        ));
                    }

                    recyclerSearchJobs.setAdapter(new SearchJobAdapter(jobs));
                } else {
                    Toast.makeText(requireContext(), "No jobs found from API", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<AdzunaResponse> call, @NonNull Throwable t) {
                Toast.makeText(requireContext(), "API failed. Check internet/API key.", Toast.LENGTH_LONG).show();
            }
        });
    }
}