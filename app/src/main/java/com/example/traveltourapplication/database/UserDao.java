package com.example.traveltourapplication.database;


import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.traveltourapplication.entity.User;


@Dao
public interface UserDao {
    @Insert
    void insertUser(User user);

    @Query("SELECT * FROM users WHERE uid = :uid")
    User getUserById(String uid);

    @Query("SELECT * FROM users WHERE email = :email")
    User getUserByEmail(String email);

    @Update
    void updateUser(User user);

    @Query("DELETE FROM users WHERE uid = :uid")
    void deleteUser(String uid);
}
