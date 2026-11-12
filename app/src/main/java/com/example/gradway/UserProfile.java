package com.example.gradway;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "user_profile")
public class UserProfile {

    @PrimaryKey
    public int id = 1;

    public String fullName;
    public String email;
    public String course;
    public String skills;
    public String sector;
    public String location;
    public String graduationYear;

    public UserProfile(String fullName, String email, String course, String skills,
                       String sector, String location, String graduationYear) {
        this.fullName = fullName;
        this.email = email;
        this.course = course;
        this.skills = skills;
        this.sector = sector;
        this.location = location;
        this.graduationYear = graduationYear;
    }
}