package com.example.traveltourapplication.activity;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.example.traveltourapplication.R;
import com.example.traveltourapplication.adapter.UserListAdapter;
import com.example.traveltourapplication.entity.ChatUser;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;
import java.util.List;

public class UserListActivity extends AppCompatActivity {

    private RecyclerView usersRecyclerView;
    private UserListAdapter userAdapter;
    private List<ChatUser> userList;
    private ProgressBar progressBar;
    private TextView emptyTextView;
    private DatabaseReference usersRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_list);

        // Initialize views
        usersRecyclerView = findViewById(R.id.users_recycler_view);
        progressBar = findViewById(R.id.progress_bar);
        emptyTextView = findViewById(R.id.empty_text_view);

        // Setup RecyclerView
        userList = new ArrayList<>();
        userAdapter = new UserListAdapter(this, userList, new UserListAdapter.OnUserClickListener() {
            @Override
            public void onUserClick(ChatUser user) {
                openChatWithUser(user);
            }
        });

        usersRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        usersRecyclerView.setAdapter(userAdapter);

        // Load users
        loadUsers();

        // Setup back button
        findViewById(R.id.back_button).setOnClickListener(v -> onBackPressed());

        // Setup support chat button (GENIE bot)
        findViewById(R.id.support_chat_button).setOnClickListener(v -> {
            openGenieChat();
        });
    }

    private void loadUsers() {
        progressBar.setVisibility(View.VISIBLE);
        emptyTextView.setVisibility(View.GONE);

        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser == null) {
            // User not logged in, handle accordingly
            progressBar.setVisibility(View.GONE);
            emptyTextView.setVisibility(View.VISIBLE);
            emptyTextView.setText("Please login to chat");
            return; // ← ADD THIS
        }

        String currentUserId = currentUser.getUid(); // ← USE THIS
        usersRef = FirebaseDatabase.getInstance().getReference("users");

        usersRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                // ... rest of your code ...
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                progressBar.setVisibility(View.GONE);
                emptyTextView.setVisibility(View.VISIBLE);
                emptyTextView.setText("Failed to load users");
            }
        });
    }

    private void openChatWithUser(ChatUser user) {
        Intent intent = new Intent(this, ChatActivity.class);
        intent.putExtra("RECEIVER_ID", user.getUserId());
        intent.putExtra("RECEIVER_NAME", user.getName());
        intent.putExtra("RECEIVER_IMAGE", user.getProfileImage());
        intent.putExtra("USER_TYPE", user.getUserType());
        startActivity(intent);
    }

    private void openGenieChat() {
        Intent intent = new Intent(this, ChatActivity.class);
        intent.putExtra("RECEIVER_ID", "bot_genie");
        intent.putExtra("RECEIVER_NAME", "TravelGenie");
        intent.putExtra("RECEIVER_IMAGE", "https://example.com/genie.png");
        intent.putExtra("USER_TYPE", "bot"); // ← THIS MUST BE "bot"
        startActivity(intent);
    }
}