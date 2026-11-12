package com.example.gradway;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface JobApplicationDao {

    // Saves a new job application into the local Room database
    @Insert
    void insert(JobApplication jobApplication);

    // Updates an existing job application
    @Update
    void update(JobApplication jobApplication);

    // Deletes a job application from the database
    @Delete
    void delete(JobApplication jobApplication);

    // Returns all saved job applications, with the nearest deadline shown first
    @Query("SELECT * FROM job_applications ORDER BY deadline ASC")
    List<JobApplication> getAllJobApplications();
}