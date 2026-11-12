package com.example.gradway;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/*
 * Room entity for storing tracked job applications.
 * Each object represents one application saved by the user.
 */
@Entity(tableName = "job_applications")
public class JobApplication {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String companyName;
    private String jobTitle;
    private String location;
    private String applicationDate;
    private String deadline;
    private String status;

    public JobApplication(String companyName, String jobTitle, String location,
                          String applicationDate, String deadline, String status) {
        this.companyName = companyName;
        this.jobTitle = jobTitle;
        this.location = location;
        this.applicationDate = applicationDate;
        this.deadline = deadline;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    // Room uses this setter after generating the primary key.
    public void setId(int id) {
        this.id = id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getLocation() {
        return location;
    }

    public String getApplicationDate() {
        return applicationDate;
    }

    public String getDeadline() {
        return deadline;
    }

    public String getStatus() {
        return status;
    }

    // Updates the status of a saved job application.
    public void setStatus(String status) {
        this.status = status;
    }
}