package com.example.traveltourapplication.database;


import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Delete;

import com.example.traveltourapplication.entity.Tour;

import java.util.List;

@Dao
public interface TourDao {
    @Insert
    void insertTour(Tour tour);

    @Insert
    void insertAllTours(List<Tour> tours);

    @Query("SELECT * FROM tours")
    List<Tour> getAllTours();

    @Query("SELECT * FROM tours WHERE id = :id")
    Tour getTourById(int id);

    @Query("SELECT * FROM tours WHERE destination LIKE '%' || :destination || '%'")
    List<Tour> getToursByDestination(String destination);

    @Query("SELECT * FROM tours WHERE category = :category")
    List<Tour> getToursByCategory(String category);

    @Query("SELECT DISTINCT destination FROM tours")
    List<String> getAllDestinations();

    @Update
    void updateTour(Tour tour);

    @Delete
    void deleteTour(Tour tour);

    @Query("DELETE FROM tours")
    void deleteAllTours();

}
