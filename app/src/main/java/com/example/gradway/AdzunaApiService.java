package com.example.gradway;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

/*
 * Retrofit interface for Adzuna API.
 */
public interface AdzunaApiService {

    @GET("v1/api/jobs/gb/search/1")
    Call<AdzunaResponse> searchJobs(
            @Query("app_id") String appId,
            @Query("app_key") String appKey,
            @Query("results_per_page") int results,
            @Query("what") String query,
            @Query("where") String location,
            @Query("content-type") String contentType
    );
}