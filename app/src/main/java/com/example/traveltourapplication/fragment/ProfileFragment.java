package com.example.traveltourapplication.fragment;

import androidx.fragment.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.example.traveltourapplication.R;
import com.example.traveltourapplication.activity.LoginActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class ProfileFragment extends Fragment {

    private TextView userNameTextView, userEmailTextView;
    private Button loginButton, logoutButton, chatButton;
    private FirebaseAuth mAuth;

    public ProfileFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        // Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        // Initialize views
        userNameTextView = view.findViewById(R.id.user_name_text_view);
        userEmailTextView = view.findViewById(R.id.user_email_text_view);
        loginButton = view.findViewById(R.id.login_button);
        logoutButton = view.findViewById(R.id.logout_button);
        chatButton = view.findViewById(R.id.chat_button);

        // Check login status
        checkLoginStatus();

        // Setup buttons
        loginButton.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), LoginActivity.class);
            startActivity(intent);
        });

        logoutButton.setOnClickListener(v -> {
            mAuth.signOut();
            checkLoginStatus();
        });

        chatButton.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), com.example.traveltourapplication.activity.UserListActivity.class);
            startActivity(intent);
        });

        return view;
    }

    private void checkLoginStatus() {
        FirebaseUser currentUser = mAuth.getCurrentUser();

        if (currentUser != null) {
            // User is logged in
            userNameTextView.setText(currentUser.getDisplayName() != null ?
                    currentUser.getDisplayName() : "User");
            userEmailTextView.setText(currentUser.getEmail());

            loginButton.setVisibility(View.GONE);
            logoutButton.setVisibility(View.VISIBLE);
            chatButton.setVisibility(View.VISIBLE);
        } else {
            // User is not logged in
            userNameTextView.setText("Guest");
            userEmailTextView.setText("Please login to view profile");

            loginButton.setVisibility(View.VISIBLE);
            logoutButton.setVisibility(View.GONE);
            chatButton.setVisibility(View.GONE);
        }
    }
}