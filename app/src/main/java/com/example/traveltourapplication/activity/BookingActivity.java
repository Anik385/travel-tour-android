package com.example.traveltourapplication.activity;

import androidx.appcompat.app.AppCompatActivity;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.example.traveltourapplication.R;
import com.example.traveltourapplication.entity.Booking;
import com.example.traveltourapplication.entity.Tour;
import com.example.traveltourapplication.database.AppDatabase;
import com.example.traveltourapplication.database.BookingDao;
import com.example.traveltourapplication.database.TourDao;
import com.google.firebase.auth.FirebaseAuth;
import java.util.Calendar;

public class BookingActivity extends AppCompatActivity {

    private TextView tourTitleTextView, tourPriceTextView;
    private EditText travelDateEditText, guestsEditText;
    private Button confirmButton;
    private Tour tour;
    private int tourId;
    private String tourTitle;
    private double tourPrice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        tourId = getIntent().getIntExtra("TOUR_ID", -1);
        tourTitle = getIntent().getStringExtra("TOUR_TITLE");
        tourPrice = getIntent().getDoubleExtra("TOUR_PRICE", 0.0);

        // Initialize views
        tourTitleTextView = findViewById(R.id.tour_title_text_view);
        tourPriceTextView = findViewById(R.id.tour_price_text_view);
        travelDateEditText = findViewById(R.id.travel_date_edit_text);
        guestsEditText = findViewById(R.id.guests_edit_text);
        confirmButton = findViewById(R.id.confirm_button);

        // Set tour info
        if (tourTitle != null) {
            tourTitleTextView.setText(tourTitle);
            tourPriceTextView.setText("$" + tourPrice);
        } else {
            loadTourDetails();
        }

        setupDatePicker();

        confirmButton.setOnClickListener(v -> createBooking());

        findViewById(R.id.back_button).setOnClickListener(v -> onBackPressed());
    }

    private void loadTourDetails() {
        new Thread(() -> {
            TourDao tourDao = AppDatabase.getInstance(this).tourDao();
            tour = tourDao.getTourById(tourId);

            runOnUiThread(() -> {
                if (tour != null) {
                    tourTitleTextView.setText(tour.getTitle());
                    tourPriceTextView.setText("$" + tour.getPrice());
                    tourTitle = tour.getTitle();
                    tourPrice = tour.getPrice();
                }
            });
        }).start();
    }

    private void setupDatePicker() {
        Calendar calendar = Calendar.getInstance();

        travelDateEditText.setOnClickListener(v -> {
            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    this,
                    (view, year, month, dayOfMonth) -> {
                        String date = String.format("%04d-%02d-%02d", year, month + 1, dayOfMonth);
                        travelDateEditText.setText(date);
                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)
            );
            datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis());
            datePickerDialog.show();
        });
    }

    private void createBooking() {
        String date = travelDateEditText.getText().toString().trim();
        String guestsStr = guestsEditText.getText().toString().trim();

        if (date.isEmpty() || guestsStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int guests = Integer.parseInt(guestsStr);
        if (guests < 1) {
            Toast.makeText(this, "Please enter valid number of guests", Toast.LENGTH_SHORT).show();
            return;
        }

        if (guests > 10) {
            Toast.makeText(this, "Maximum 10 guests per booking", Toast.LENGTH_SHORT).show();
            return;
        }

        double totalAmount = tourPrice * guests;
        String bookingReference = "TRV-" + System.currentTimeMillis();
        String currentDate = java.text.SimpleDateFormat.getDateInstance().format(new java.util.Date());

        // Create booking object
        Booking booking = new Booking(
                tourId,
                FirebaseAuth.getInstance().getCurrentUser() != null ?
                        FirebaseAuth.getInstance().getCurrentUser().getUid() : "guest",
                date,
                guests,
                totalAmount,
                "CONFIRMED",
                bookingReference,
                currentDate
        );

        // Save to database
        new Thread(() -> {
            BookingDao bookingDao = AppDatabase.getInstance(this).bookingDao();
            bookingDao.insertBooking(booking);

            runOnUiThread(() -> {
                // Navigate to Payment/Confirmation page instead of just showing toast
                navigateToPayment(bookingReference, date, guests, totalAmount);
            });
        }).start();
    }

    private void navigateToPayment(String bookingReference, String travelDate, int guests, double totalAmount) {
        Intent intent = new Intent(this, PaymentActivity.class);

        // Pass all necessary data
        intent.putExtra("TOUR_ID", tourId);
        intent.putExtra("TOUR_TITLE", tourTitle);
        intent.putExtra("TOUR_PRICE", tourPrice);
        intent.putExtra("TRAVEL_DATE", travelDate);
        intent.putExtra("PASSENGERS", guests);
        intent.putExtra("TOTAL_AMOUNT", totalAmount);
        intent.putExtra("BOOKING_REFERENCE", bookingReference);

        // Add passenger info (you can get these from user input if needed)
        String currentUser = FirebaseAuth.getInstance().getCurrentUser() != null ?
                FirebaseAuth.getInstance().getCurrentUser().getDisplayName() : "Guest";
        String currentEmail = FirebaseAuth.getInstance().getCurrentUser() != null ?
                FirebaseAuth.getInstance().getCurrentUser().getEmail() : "guest@email.com";

        intent.putExtra("PASSENGER_NAME", currentUser);
        intent.putExtra("PASSENGER_EMAIL", currentEmail);
        intent.putExtra("PASSENGER_PHONE", "Not provided");

        startActivity(intent);
        finish(); // Close the current booking activity
    }
}