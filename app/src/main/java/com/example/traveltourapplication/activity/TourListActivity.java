package com.example.traveltourapplication.activity;


import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import com.example.traveltourapplication.R;
import com.example.traveltourapplication.adapter.TourAdapter;
import com.example.traveltourapplication.database.AppDatabase;
import com.example.traveltourapplication.database.TourDao;
import com.example.traveltourapplication.entity.Tour;
import com.example.traveltourapplication.util.DataGenerator;

import java.util.ArrayList;
import java.util.List;

public class TourListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TourAdapter adapter;
    private List<Tour> tourList;
    private EditText searchEditText;
    private ImageButton searchButton;
    private TourDao tourDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tour_list);

        // Initialize views
        recyclerView = findViewById(R.id.recycler_view_tours);
        searchEditText = findViewById(R.id.search_edit_text);
        searchButton = findViewById(R.id.search_button);

        // Setup RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        tourList = new ArrayList<>();
        adapter = new TourAdapter(this, tourList);
        recyclerView.setAdapter(adapter);

        // Initialize database
        tourDao = AppDatabase.getInstance(this).tourDao();

        // Load tours
        loadTours();

        // Setup search
        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String query = searchEditText.getText().toString().trim();
                if (!query.isEmpty()) {
                    searchTours(query);
                } else {
                    loadTours();
                }
            }
        });

        // Setup back button
        findViewById(R.id.back_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
    }

    private void loadTours() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                List<Tour> tours = tourDao.getAllTours();
                if (tours.isEmpty()) {
                    // Generate demo data if empty
                    List<Tour> demoData = DataGenerator.generateDemoTours();
                    tourDao.insertAllTours(demoData);
                    tours = demoData;
                }

                final List<Tour> finalTours = tours;
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        tourList.clear();
                        tourList.addAll(finalTours);
                        adapter.notifyDataSetChanged();
                    }
                });
            }
        }).start();
    }

    private void searchTours(String query) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                List<Tour> tours = tourDao.getToursByDestination(query);
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        tourList.clear();
                        tourList.addAll(tours);
                        adapter.notifyDataSetChanged();

                        if (tours.isEmpty()) {
                            Toast.makeText(TourListActivity.this,
                                    "No tours found for: " + query, Toast.LENGTH_SHORT).show();
                        }
                    }
                });
            }
        }).start();
    }
}
