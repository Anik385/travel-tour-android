package com.example.traveltourapplication.entity;

public class Seat {
    private String seatId;
    private String seatNumber;
    private String flightId;
    private String seatClass;
    private boolean isAvailable;
    private boolean isSelected; // Fixes setSelected/isSelected
    private boolean isAisle;    // Fixes setAisle/isAisle
    private double price;
    private String position;

    public Seat() {}

    // GETTERS AND SETTERS
    public boolean isSelected() { return isSelected; }
    public void setSelected(boolean selected) { isSelected = selected; }

    public boolean isAisle() { return isAisle; }
    public void setAisle(boolean aisle) { isAisle = aisle; }

    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }

    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getSeatId() { return seatId; }
    public void setSeatId(String seatId) { this.seatId = seatId; }

    public String getFlightId() { return flightId; }
    public void setFlightId(String flightId) { this.flightId = flightId; }

    public String getSeatClass() { return seatClass; }
    public void setSeatClass(String seatClass) { this.seatClass = seatClass; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
}