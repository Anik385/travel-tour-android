package com.example.traveltourapplication.database;


import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Delete;

import com.example.traveltourapplication.entity.Flight;

import java.util.List;

@Dao
public interface FlightDao {
    @Query("SELECT * FROM flights")
    List<Flight> getAllFlights();  // Make sure this exists

    @Insert
    void insertAllFlights(List<Flight> flights);  // Make sure this exists

    @Insert
    void insertFlight(Flight flight);

    @Query("SELECT * FROM flights WHERE " +
            "LOWER(departureAirport) LIKE '%' || LOWER(:from) || '%' OR " +
            "LOWER(departureAirport) IN ('DAC', 'Dhaka') AND LOWER(:from) LIKE '%dhaka%' OR " +
            "LOWER(arrivalAirport) LIKE '%' || LOWER(:to) || '%' OR " +
            "LOWER(arrivalAirport) IN ('LHR', 'London') AND LOWER(:to) LIKE '%london%'")
    List<Flight> searchFlights(String from, String to);

    @Query("SELECT * FROM flights WHERE id = :id")
    Flight getFlightById(int id);

    @Update
    void updateFlight(Flight flight);

    @Delete
    void deleteFlight(Flight flight);

    @Query("DELETE FROM flights")
    void deleteAllFlights();
}
