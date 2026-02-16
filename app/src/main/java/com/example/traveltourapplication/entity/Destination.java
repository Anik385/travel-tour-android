package com.example.traveltourapplication.entity;

public class Destination {
    private int id;
    private String name;
    private String country;
    private String imageUrl;
    private int tourCount;

    public Destination() {}

    public Destination(int id, String name, String country, String imageUrl, int tourCount) {
        this.id = id;
        this.name = name;
        this.country = country;
        this.imageUrl = imageUrl;
        this.tourCount = tourCount;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public int getTourCount() { return tourCount; }
    public void setTourCount(int tourCount) { this.tourCount = tourCount; }
}
