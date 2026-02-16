package com.example.traveltourapplication.database;


import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Delete;

import com.example.traveltourapplication.entity.Booking;

import java.util.List;

@Dao
public interface BookingDao {
    @Insert
    void insertBooking(Booking booking);

    @Query("SELECT * FROM bookings WHERE userId = :userId")
    List<Booking> getBookingsByUser(String userId);

    @Query("SELECT * FROM bookings WHERE id = :id")
    Booking getBookingById(int id);

    @Update
    void updateBooking(Booking booking);

    @Delete
    void deleteBooking(Booking booking);

    @Query("DELETE FROM bookings WHERE userId = :userId")
    void deleteUserBookings(String userId);
}
