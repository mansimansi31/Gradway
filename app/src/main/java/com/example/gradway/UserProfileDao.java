package com.example.gradway;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

@Dao
public interface UserProfileDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertProfile(UserProfile profile);

    @Query("SELECT * FROM user_profile WHERE id = 1 LIMIT 1")
    UserProfile getProfile();
}