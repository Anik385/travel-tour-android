package com.example.traveltourapplication.activity;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.traveltourapplication.MainActivity;
import com.example.traveltourapplication.R;
import com.example.traveltourapplication.entity.Booking;
import com.example.traveltourapplication.database.AppDatabase;
import com.example.traveltourapplication.database.BookingDao;
import com.google.firebase.auth.FirebaseAuth;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class BookingConfirmationActivity extends AppCompatActivity {

    private TextView bookingReferenceTextView, tourTitleTextView, travelDateTextView,
            passengersTextView, totalAmountTextView, paymentMethodTextView, seatsTextView;
    private Button downloadVoucherButton, backToHomeButton;

    private String bookingReference;
    private int tourId;
    private String tourTitle;
    private String travelDate;
    private int passengers;
    private String passengerName, passengerEmail, passengerPhone, paymentMethod, selectedSeats;
    private double totalAmount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_confirmation);

        // Add this at the end of onCreate()
        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                backToHome();
            }
        };
        getOnBackPressedDispatcher().addCallback(this, callback);

        // Remove the onBackPressed() override method entirely
    }
    private void getIntentData() {
        Intent intent = getIntent();
        tourId = intent.getIntExtra("TOUR_ID", -1);
        tourTitle = intent.getStringExtra("TOUR_TITLE");
        travelDate = intent.getStringExtra("TRAVEL_DATE");
        passengers = intent.getIntExtra("PASSENGERS", 1);
        passengerName = intent.getStringExtra("PASSENGER_NAME");
        passengerEmail = intent.getStringExtra("PASSENGER_EMAIL");
        passengerPhone = intent.getStringExtra("PASSENGER_PHONE");
        totalAmount = intent.getDoubleExtra("TOTAL_AMOUNT", 0.0);
        paymentMethod = intent.getStringExtra("PAYMENT_METHOD");

        // Handle Flight specific data
        selectedSeats = intent.getStringExtra("SELECTED_SEATS");
    }

    private void initViews() {
        bookingReferenceTextView = findViewById(R.id.booking_reference_text_view);
        tourTitleTextView = findViewById(R.id.tour_title_text_view);
        travelDateTextView = findViewById(R.id.travel_date_text_view);
        passengersTextView = findViewById(R.id.passengers_text_view);
        seatsTextView = findViewById(R.id.seats_text_view); // Found in updated XML
        totalAmountTextView = findViewById(R.id.total_amount_text_view);
        paymentMethodTextView = findViewById(R.id.payment_method_text_view);
        downloadVoucherButton = findViewById(R.id.download_voucher_button);
        backToHomeButton = findViewById(R.id.back_to_home_button);
    }

    private void displayBookingDetails() {
        bookingReferenceTextView.setText("Booking Reference: " + bookingReference);
        tourTitleTextView.setText(tourTitle);
        travelDateTextView.setText("Travel Date: " + travelDate);
        passengersTextView.setText("Passengers: " + passengers);
        totalAmountTextView.setText(String.format(Locale.getDefault(), "Total Amount: $%.2f", totalAmount));
        paymentMethodTextView.setText("Payment Method: " + paymentMethod);

        // Logic for showing/hiding seat details
        if (selectedSeats != null && !selectedSeats.isEmpty()) {
            seatsTextView.setVisibility(View.VISIBLE);
            seatsTextView.setText("Seats: " + selectedSeats);
        } else {
            seatsTextView.setVisibility(View.GONE);
        }
    }

    private void saveBooking() {
        String userId = FirebaseAuth.getInstance().getCurrentUser() != null ?
                FirebaseAuth.getInstance().getCurrentUser().getUid() : "guest";

        String bookingDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());

        // Note: If your Booking entity supports a 'seats' column, you should add it here.
        // If not, it is saved under the unique reference.
        Booking booking = new Booking(
                tourId,
                userId,
                travelDate,
                passengers,
                totalAmount,
                "CONFIRMED",
                bookingReference,
                bookingDate
        );

        // Run database operation on a background thread
        new Thread(() -> {
            try {
                BookingDao bookingDao = AppDatabase.getInstance(this).bookingDao();
                bookingDao.insertBooking(booking);
                runOnUiThread(() -> {
                    Toast.makeText(this, "Booking saved to your history", Toast.LENGTH_SHORT).show();
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    Toast.makeText(this, "Error saving booking locally", Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }

    private void setupClickListeners() {
        downloadVoucherButton.setOnClickListener(v -> {
            // Navigate to voucher activity with all details including seats
            Intent intent = new Intent(this, VoucherActivity.class);
            intent.putExtra("BOOKING_REFERENCE", bookingReference);
            intent.putExtra("TOUR_TITLE", tourTitle);
            intent.putExtra("TRAVEL_DATE", travelDate);
            intent.putExtra("PASSENGERS", passengers);
            intent.putExtra("TOTAL_AMOUNT", totalAmount);
            intent.putExtra("PASSENGER_NAME", passengerName);
            intent.putExtra("SELECTED_SEATS", selectedSeats);
            startActivity(intent);
        });

        backToHomeButton.setOnClickListener(v -> {
            // Return to main and clear the activity stack
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }

    private void backToHome() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
}