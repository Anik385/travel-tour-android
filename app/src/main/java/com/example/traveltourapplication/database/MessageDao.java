package com.example.traveltourapplication.database;


import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.example.traveltourapplication.entity.Message;
import java.util.List;

@Dao
public interface MessageDao {
    @Insert
    void insertMessage(Message message);

    @Insert
    void insertAllMessages(List<Message> messages);

    @Query("SELECT * FROM messages WHERE (senderId = :userId1 AND receiverId = :userId2) OR (senderId = :userId2 AND receiverId = :userId1) ORDER BY timestamp ASC")
    List<Message> getConversation(String userId1, String userId2);

    @Query("SELECT * FROM messages WHERE receiverId = :userId AND isRead = 0")
    List<Message> getUnreadMessages(String userId);

    @Update
    void updateMessage(Message message);

    @Query("UPDATE messages SET isRead = 1 WHERE receiverId = :userId AND senderId = :senderId")
    void markMessagesAsRead(String userId, String senderId);

    @Query("DELETE FROM messages WHERE messageId = :messageId")
    void deleteMessage(String messageId);

    @Query("SELECT * FROM messages ORDER BY timestamp DESC LIMIT 1")
    Message getLastMessage();
}
