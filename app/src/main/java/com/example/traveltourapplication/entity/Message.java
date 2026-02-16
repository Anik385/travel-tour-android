package com.example.traveltourapplication.entity;


import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.util.Date;

@Entity(tableName = "messages")
public class Message {
    @PrimaryKey
    @NonNull
    private String messageId;
    private String senderId;
    private String receiverId;
    private String text;
    private long timestamp;
    private boolean isRead;
    private boolean isSent;
    private String messageType; // "text", "image", "booking"
    private String bookingId; // Optional: link to booking

    public Message() {}

    public Message(@NonNull String messageId, String senderId, String receiverId,
                   String text, long timestamp, boolean isRead, boolean isSent,
                   String messageType, String bookingId) {
        this.messageId = messageId;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.text = text;
        this.timestamp = timestamp;
        this.isRead = isRead;
        this.isSent = isSent;
        this.messageType = messageType;
        this.bookingId = bookingId;
    }

    // Getters and setters...
    @NonNull public String getMessageId() { return messageId; }
    public void setMessageId(@NonNull String messageId) { this.messageId = messageId; }

    public String getSenderId() { return senderId; }
    public void setSenderId(String senderId) { this.senderId = senderId; }

    public String getReceiverId() { return receiverId; }
    public void setReceiverId(String receiverId) { this.receiverId = receiverId; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

    public boolean isRead() { return isRead; }
    public void setRead(boolean read) { isRead = read; }

    public boolean isSent() { return isSent; }
    public void setSent(boolean sent) { isSent = sent; }

    public String getMessageType() { return messageType; }
    public void setMessageType(String messageType) { this.messageType = messageType; }

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }
}
