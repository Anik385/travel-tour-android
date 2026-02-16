package com.example.traveltourapplication.activity;


import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

import com.example.traveltourapplication.MainActivity;
import com.example.traveltourapplication.R;
import com.google.firebase.auth.FirebaseAuth;
import com.example.traveltourapplication.activity.LoginActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler().postDelayed(() -> {
            // Check if user is logged in
            if (FirebaseAuth.getInstance().getCurrentUser() != null) {
                // User is logged in, go to HomeActivity
                startActivity(new Intent(SplashActivity.this, HomeActivity.class));
            } else {
                // User not logged in, go to LoginActivity
                startActivity(new Intent(SplashActivity.this, LoginActivity.class));
            }
            finish();
        }, 2000);
    }

}
