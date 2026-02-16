package com.example.traveltourapplication.activity;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.bumptech.glide.Glide;
import com.example.traveltourapplication.R;
import com.example.traveltourapplication.database.AppDatabase;
import com.example.traveltourapplication.database.TourDao;
import com.example.traveltourapplication.entity.Tour;

public class TourDetailActivity extends AppCompatActivity {

    private ImageView tourImage;
    private TextView tourTitle, tourDestination, tourDuration, tourPrice, tourDescription;
    private Button bookButton;
    private Tour tour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tour_detail);

        // Get tour ID from intent
        int tourId = getIntent().getIntExtra("TOUR_ID", -1);

        // Initialize views
        tourImage = findViewById(R.id.tour_image);
        tourTitle = findViewById(R.id.tour_title);
        tourDestination = findViewById(R.id.tour_destination);
        tourDuration = findViewById(R.id.tour_duration);
        tourPrice = findViewById(R.id.tour_price);
        tourDescription = findViewById(R.id.tour_description);
        bookButton = findViewById(R.id.book_button);

        // Load tour data
        loadTour(tourId);

        // Setup book button
        bookButton.setOnClickListener(v -> {
            if (tour != null) {
                Intent intent = new Intent(TourDetailActivity.this, PassengerDetailsActivity.class);
                intent.putExtra("TOUR_ID", tour.getId());
                intent.putExtra("TOUR_TITLE", tour.getTitle());
                intent.putExtra("TOUR_PRICE", tour.getPrice());
                startActivity(intent);
            }
        });

        // Setup back button
        findViewById(R.id.back_button).setOnClickListener(v -> onBackPressed());
    }

    private void loadTour(int tourId) {
        new Thread(() -> {
            TourDao tourDao = AppDatabase.getInstance(this).tourDao();
            tour = tourDao.getTourById(tourId);

            runOnUiThread(() -> {
                if (tour != null) {
                    // Load image with Glide
                    Glide.with(this)
                            .load(tour.getImageUrl())
                            .placeholder(R.drawable.placeholder_image)
                            .into(tourImage);

                    // Set text views
                    tourTitle.setText(tour.getTitle());
                    tourDestination.setText(tour.getDestination());
                    tourDuration.setText(tour.getDuration() + " days");
                    tourPrice.setText("$" + tour.getPrice());
                    tourDescription.setText(tour.getDescription());
                } else {
                    Toast.makeText(this, "Tour not found", Toast.LENGTH_SHORT).show();
                    finish();
                }
            });
        }).start();
    }
}