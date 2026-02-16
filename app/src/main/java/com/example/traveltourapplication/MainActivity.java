package com.example.traveltourapplication;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import android.os.Bundle;
import android.view.MenuItem;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.example.traveltourapplication.fragment.HomeFragment;
import com.example.traveltourapplication.fragment.ToursFragment;
import com.example.traveltourapplication.fragment.FlightsFragment;
import com.example.traveltourapplication.fragment.ChatFragment;
import com.example.traveltourapplication.fragment.ProfileFragment;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigationView = findViewById(R.id.bottom_navigation);

        // Load HomeFragment by default
        loadFragment(new HomeFragment());

        // Setup bottom navigation
        bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Fragment fragment = null;
                int itemId = item.getItemId();

                if (itemId == R.id.nav_home) {
                    fragment = new HomeFragment();
                } else if (itemId == R.id.nav_tours) {
                    fragment = new ToursFragment();
                } else if (itemId == R.id.nav_flights) {
                    fragment = new FlightsFragment();
                } else if (itemId == R.id.nav_chat) {
                    fragment = new ChatFragment();
                } else if (itemId == R.id.nav_profile) {
                    fragment = new ProfileFragment();
                }

                if (fragment != null) {
                    loadFragment(fragment);
                    return true;
                }
                return false;
            }
        });

        // Set home as selected by default
        bottomNavigationView.setSelectedItemId(R.id.nav_home);

        // Add back callback
        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (bottomNavigationView.getSelectedItemId() == R.id.nav_home) {
                    // If on home, exit app
                    finish();
                } else {
                    // Go back to home
                    bottomNavigationView.setSelectedItemId(R.id.nav_home);
                }
            }
        };
        getOnBackPressedDispatcher().addCallback(this, callback);
    }

    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        transaction.commit();
    }
}