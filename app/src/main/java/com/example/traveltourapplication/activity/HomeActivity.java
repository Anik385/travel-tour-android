package com.example.traveltourapplication.activity;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.example.traveltourapplication.R;
import com.example.traveltourapplication.adapter.DestinationAdapter;
import com.example.traveltourapplication.entity.Destination;
import com.example.traveltourapplication.util.DataGenerator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    private RecyclerView destinationsRecyclerView;
    private DestinationAdapter destinationAdapter;
    private EditText searchEditText;
    private ImageButton searchButton;
    private Button exploreToursButton, exploreFlightsButton;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Initialize views
        destinationsRecyclerView = findViewById(R.id.destinations_recycler_view);
        searchEditText = findViewById(R.id.search_edit_text);
        searchButton = findViewById(R.id.search_button);
        exploreToursButton = findViewById(R.id.explore_tours_button);
        exploreFlightsButton = findViewById(R.id.explore_flights_button);
        bottomNavigationView = findViewById(R.id.bottom_navigation);

        // Setup destinations RecyclerView
        setupDestinations();

        // Setup search
        searchButton.setOnClickListener(v -> {
            String query = searchEditText.getText().toString().trim();
            if (!query.isEmpty()) {
                searchTours(query);
            }
        });

        // Setup buttons
        exploreToursButton.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, TourListActivity.class);
            startActivity(intent);
        });

        exploreFlightsButton.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, FlightSearchActivity.class);
            startActivity(intent);
        });

        // Setup bottom navigation
        bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();

                if (itemId == R.id.nav_home) {
                    // Already on home, do nothing or refresh
                    return true;
                } else if (itemId == R.id.nav_tours) {
                    Intent intent = new Intent(HomeActivity.this, TourListActivity.class);
                    startActivity(intent);
                    return true;
                } else if (itemId == R.id.nav_flights) {
                    Intent intent = new Intent(HomeActivity.this, FlightSearchActivity.class);
                    startActivity(intent);
                    return true;
                } else if (itemId == R.id.nav_chat) {
                    Intent intent = new Intent(HomeActivity.this, UserListActivity.class);
                    startActivity(intent);
                    return true;
                } else if (itemId == R.id.nav_profile) {
                    Intent intent = new Intent(HomeActivity.this, ProfileActivity.class);
                    startActivity(intent);
                    return true;
                }
                return false;
            }
        });

        // Set home as selected
        bottomNavigationView.setSelectedItemId(R.id.nav_home);
    }

    private void setupDestinations() {
        List<Destination> destinations = DataGenerator.generateDemoDestinations();
        destinationsRecyclerView.setLayoutManager(new LinearLayoutManager(
                this, LinearLayoutManager.HORIZONTAL, false));
        destinationAdapter = new DestinationAdapter(this, destinations);
        destinationsRecyclerView.setAdapter(destinationAdapter);
        destinationAdapter.setOnItemClickListener(position -> {
            Destination destination = destinations.get(position);
            Intent intent = new Intent(HomeActivity.this, TourListActivity.class);
            intent.putExtra("DESTINATION", destination.getName());
            startActivity(intent);
        });
    }

    private void searchTours(String query) {
        Intent intent = new Intent(HomeActivity.this, TourListActivity.class);
        intent.putExtra("SEARCH_QUERY", query);
        startActivity(intent);
    }
}