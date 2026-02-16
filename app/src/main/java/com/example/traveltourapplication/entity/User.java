package com.example.traveltourapplication.entity;


import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "users")
public class User {
    @PrimaryKey
    @NonNull  // Add this annotation
    private String uid;
    private String email;
    private String displayName;
    private String phone;
    private String photoUrl;
    private boolean isAdmin;

    public User() {}

    public User(@NonNull String uid, String email, String displayName, String phone, String photoUrl, boolean isAdmin) {  // Add @NonNull here too
        this.uid = uid;
        this.email = email;
        this.displayName = displayName;
        this.phone = phone;
        this.photoUrl = photoUrl;
        this.isAdmin = isAdmin;
    }

    // Getters and Setters
    @NonNull  // Add @NonNull to getter
    public String getUid() { return uid; }
    public void setUid(@NonNull String uid) { this.uid = uid; }  // Add @NonNull to setter

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDisplayName() { return displayName; }
    public void setDisplayName(String displayName) { this.displayName = displayName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }

    public boolean isAdmin() { return isAdmin; }
    public void setAdmin(boolean admin) { isAdmin = admin; }
}