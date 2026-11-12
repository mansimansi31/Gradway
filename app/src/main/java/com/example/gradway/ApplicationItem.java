package com.example.gradway;

public class ApplicationItem {
    public final String title;
    public final String company;
    public final String status;
    public final String deadline;

    public ApplicationItem(String title, String company, String status, String deadline) {
        this.title = title;
        this.company = company;
        this.status = status;
        this.deadline = deadline;
    }
}