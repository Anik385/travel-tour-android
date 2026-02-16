package com.example.traveltourapplication.entity;

public class ChatUser {
    private String userId;
    private String name;
    private String email;
    private String profileImage;
    private String lastMessage;
    private long lastMessageTime;
    private int unreadCount;
    private boolean isOnline;
    private String userType; // "user", "admin", "bot"

    public ChatUser() {}

    public ChatUser(String userId, String name, String email, String profileImage,
                    String lastMessage, long lastMessageTime, int unreadCount,
                    boolean isOnline, String userType) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.profileImage = profileImage;
        this.lastMessage = lastMessage;
        this.lastMessageTime = lastMessageTime;
        this.unreadCount = unreadCount;
        this.isOnline = isOnline;
        this.userType = userType;
    }

    // Getters and setters...
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getProfileImage() { return profileImage; }
    public void setProfileImage(String profileImage) { this.profileImage = profileImage; }

    public String getLastMessage() { return lastMessage; }
    public void setLastMessage(String lastMessage) { this.lastMessage = lastMessage; }

    public long getLastMessageTime() { return lastMessageTime; }
    public void setLastMessageTime(long lastMessageTime) { this.lastMessageTime = lastMessageTime; }

    public int getUnreadCount() { return unreadCount; }
    public void setUnreadCount(int unreadCount) { this.unreadCount = unreadCount; }

    public boolean isOnline() { return isOnline; }
    public void setOnline(boolean online) { isOnline = online; }

    public String getUserType() { return userType; }
    public void setUserType(String userType) { this.userType = userType; }
}
