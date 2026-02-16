package com.example.traveltourapplication.activity;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.example.traveltourapplication.R;

public class ProfileActivity extends AppCompatActivity {

    private TextView userNameTextView, userEmailTextView;
    private Button logoutButton;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        mAuth = FirebaseAuth.getInstance();

        userNameTextView = findViewById(R.id.user_name_text_view);
        userEmailTextView = findViewById(R.id.user_email_text_view);
        logoutButton = findViewById(R.id.logout_button);

        loadUserData();

        logoutButton.setOnClickListener(v -> {
            mAuth.signOut();
            finish();
        });

        findViewById(R.id.back_button).setOnClickListener(v -> onBackPressed());
    }

    private void loadUserData() {
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if (currentUser != null) {
            userNameTextView.setText(currentUser.getDisplayName() != null ?
                    currentUser.getDisplayName() : "User");
            userEmailTextView.setText(currentUser.getEmail());
        } else {
            userNameTextView.setText("Guest");
            userEmailTextView.setText("Please login");
        }
    }
}
