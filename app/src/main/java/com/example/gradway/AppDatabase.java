package com.example.gradway;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;


/*
 * This is the main Room database class for the application.
 * It acts as the central point for accessing all stored data.
 */
@Database(
        entities = {UserProfile.class, JobApplication.class},
        version = 1,
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    // DAO access methods – used to interact with the database tables
    public abstract UserProfileDao userProfileDao();
    public abstract JobApplicationDao jobApplicationDao();

    private static AppDatabase instance;

    public static synchronized AppDatabase getDatabase(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "gradway_db" // Name of the local database file
                    )
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .build();
        }

        return instance;
    }
}