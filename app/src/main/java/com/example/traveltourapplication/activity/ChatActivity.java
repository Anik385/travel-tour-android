package com.example.traveltourapplication.activity;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import com.example.traveltourapplication.R;
import com.example.traveltourapplication.adapter.MessageAdapter;
import com.example.traveltourapplication.entity.Message;
import com.example.traveltourapplication.database.AppDatabase;
import com.example.traveltourapplication.database.MessageDao;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ChatActivity extends AppCompatActivity {

    private RecyclerView messagesRecyclerView;
    private MessageAdapter messageAdapter;
    private List<Message> messageList;
    private EditText messageEditText;
    private ImageButton sendButton, attachButton;
    private TextView receiverNameTextView;
    private ProgressBar progressBar;

    private String receiverId, receiverName, receiverImage, userType;
    private String currentUserId;
    private DatabaseReference chatRef;
    private MessageDao messageDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        // Get receiver info
        receiverId = getIntent().getStringExtra("RECEIVER_ID");
        receiverName = getIntent().getStringExtra("RECEIVER_NAME");
        receiverImage = getIntent().getStringExtra("RECEIVER_IMAGE");
        userType = getIntent().getStringExtra("USER_TYPE");

        // DEBUG LOG
        Log.d("BOT_DEBUG", "UserType: " + userType + ", Receiver: " + receiverId + ", ReceiverName: " + receiverName);

        FirebaseAuth mAuth = FirebaseAuth.getInstance();
        if (mAuth.getCurrentUser() != null) {
            currentUserId = mAuth.getCurrentUser().getUid();
        } else {
            currentUserId = "guest_user";
        }

        // Initialize views
        messagesRecyclerView = findViewById(R.id.messages_recycler_view);
        messageEditText = findViewById(R.id.message_edit_text);
        sendButton = findViewById(R.id.send_button);
        attachButton = findViewById(R.id.attach_button);
        receiverNameTextView = findViewById(R.id.receiver_name_text_view);
        progressBar = findViewById(R.id.progress_bar);

        // Set receiver name
        receiverNameTextView.setText(receiverName);

        // Initialize message list and adapter
        messageList = new ArrayList<>();
        messageAdapter = new MessageAdapter(this, messageList, currentUserId);
        messagesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        messagesRecyclerView.setAdapter(messageAdapter);

        // Initialize database
        messageDao = AppDatabase.getInstance(this).messageDao();

        // Setup Firebase reference
        String chatId = getChatId(currentUserId, receiverId);
        Log.d("BOT_DEBUG", "Chat ID: " + chatId + ", Current User: " + currentUserId);
        chatRef = FirebaseDatabase.getInstance().getReference("chats").child(chatId);

        // Load messages
        loadMessages();

        // Setup listeners
        sendButton.setOnClickListener(v -> sendMessage());
        attachButton.setOnClickListener(v -> showAttachmentOptions());

        // Setup back button
        findViewById(R.id.back_button).setOnClickListener(v -> onBackPressed());
    }

    private String getChatId(String userId1, String userId2) {
        if (userId1 == null || userId2 == null) {
            return "null_chat";
        }
        // Create consistent chat ID regardless of order
        return userId1.compareTo(userId2) < 0 ?
                userId1 + "_" + userId2 : userId2 + "_" + userId1;
    }

    private void loadMessages() {
        progressBar.setVisibility(View.VISIBLE);

        // First load from local database
        new Thread(() -> {
            List<Message> localMessages = messageDao.getConversation(currentUserId, receiverId);
            runOnUiThread(() -> {
                messageList.clear();
                messageList.addAll(localMessages);
                messageAdapter.notifyDataSetChanged();
                progressBar.setVisibility(View.GONE);
                scrollToBottom();
            });
        }).start();

        // Then listen for new messages from Firebase
        chatRef.addChildEventListener(new ChildEventListener() {
            @Override
            public void onChildAdded(@NonNull DataSnapshot snapshot, String previousChildName) {
                Message message = snapshot.getValue(Message.class);
                if (message != null && !messageExists(message.getMessageId())) {
                    // Save to local database
                    new Thread(() -> messageDao.insertMessage(message)).start();

                    // Add to UI
                    messageList.add(message);
                    messageAdapter.notifyItemInserted(messageList.size() - 1);
                    scrollToBottom();

                    // Mark as read if message is for current user
                    if (message.getReceiverId().equals(currentUserId)) {
                        markMessageAsRead(message);
                    }
                }
            }

            @Override
            public void onChildChanged(@NonNull DataSnapshot snapshot, String previousChildName) {
                // Handle message updates (read status, etc.)
            }

            @Override
            public void onChildRemoved(@NonNull DataSnapshot snapshot) {}

            @Override
            public void onChildMoved(@NonNull DataSnapshot snapshot, String previousChildName) {}

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(ChatActivity.this, "Failed to load messages", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private boolean messageExists(String messageId) {
        for (Message msg : messageList) {
            if (msg.getMessageId().equals(messageId)) {
                return true;
            }
        }
        return false;
    }

    private void sendMessage() {
        String text = messageEditText.getText().toString().trim();
        if (TextUtils.isEmpty(text)) return;

        Log.d("BOT_TEST", "Message sent: " + text);

        // Clear input
        messageEditText.setText("");

        // FORCE BOT RESPONSE
        generateBotResponse(text);
    }

    private void generateBotResponse(String userMessage) {
        String response = getBotResponse(userMessage.toLowerCase());
        Log.d("BOT_RESPONSE", "Bot response: " + response);

        // Create bot message
        Message botMessage = new Message(
                UUID.randomUUID().toString(),
                receiverId, // sender is bot
                currentUserId, // receiver is current user
                response,
                System.currentTimeMillis(),
                false,
                true,
                "text",
                null
        );

        // Save to local database (SQLite)
        new Thread(() -> {
            messageDao.insertMessage(botMessage);
            Log.d("BOT_RESPONSE", "Saved to local database");
        }).start();

        // Add to UI immediately
        runOnUiThread(() -> {
            messageList.add(botMessage);
            messageAdapter.notifyItemInserted(messageList.size() - 1);
            scrollToBottom();
            Toast.makeText(this, "Bot: " + response, Toast.LENGTH_SHORT).show();
        });

        // Also try to save to Firebase (but don't wait for it)
        try {
            String chatId = getChatId(currentUserId, receiverId);
            DatabaseReference firebaseRef = FirebaseDatabase.getInstance()
                    .getReference("chats")
                    .child(chatId)
                    .child(botMessage.getMessageId());
            firebaseRef.setValue(botMessage);
            Log.d("BOT_RESPONSE", "Also saved to Firebase");
        } catch (Exception e) {
            Log.e("BOT_ERROR", "Firebase save failed: " + e.getMessage());
        }
    }

    private String getBotResponse(String userMessage) {
        // Simple keyword-based responses
        if (userMessage.contains("hello") || userMessage.contains("hi") || userMessage.contains("hey")) {
            return "Hello! 👋 I'm TravelGenie. How can I assist you with your travel plans today?";
        } else if (userMessage.contains("book") || userMessage.contains("booking")) {
            return "I can help you book tours or flights. Would you like to explore available options?";
        } else if (userMessage.contains("tour") || userMessage.contains("destination")) {
            return "We have amazing tours to Bali, Paris, Dubai, Tokyo, and more! Which destination interests you?";
        } else if (userMessage.contains("flight") || userMessage.contains("airline")) {
            return "I can help you search for flights. Please tell me your departure and destination cities.";
        } else if (userMessage.contains("price") || userMessage.contains("cost")) {
            return "Prices vary based on destination, season, and package. Could you be more specific?";
        } else if (userMessage.contains("help")) {
            return "I can help with:\n• Booking tours\n• Flight search\n• Hotel recommendations\n• Travel tips\nWhat do you need?";
        } else if (userMessage.contains("thank")) {
            return "You're welcome! 😊 Let me know if you need any other assistance.";
        } else if (userMessage.contains("bye") || userMessage.contains("goodbye")) {
            return "Goodbye! Have a great day and safe travels! ✈️";
        } else if (userMessage.contains("hotel") || userMessage.contains("stay")) {
            return "We partner with luxury hotels worldwide. Which city are you planning to stay in?";
        } else if (userMessage.contains("cancel") || userMessage.contains("refund")) {
            return "For cancellations and refunds, please contact our support team at support@traveltour.com";
        } else {
            return "I'm here to help with your travel needs! You can ask me about:\n• Tours\n• Flights\n• Hotels\n• Travel tips\nWhat would you like to know?";
        }
    }

    private void markMessageAsRead(Message message) {
        message.setRead(true);
        new Thread(() -> {
            messageDao.updateMessage(message);
        }).start();

        // Update on Firebase
        chatRef.child(message.getMessageId()).child("isRead").setValue(true);
    }

    private void showAttachmentOptions() {
        Toast.makeText(this, "Attachment feature coming soon", Toast.LENGTH_SHORT).show();
    }

    private void scrollToBottom() {
        if (messageList.size() > 0) {
            messagesRecyclerView.smoothScrollToPosition(messageList.size() - 1);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Mark all messages as read when leaving chat
        new Thread(() -> {
            messageDao.markMessagesAsRead(currentUserId, receiverId);
        }).start();
    }
}