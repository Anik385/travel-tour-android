package com.example.traveltourapplication.activity;

import androidx.appcompat.app.AppCompatActivity;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.example.traveltourapplication.R;
import com.google.firebase.auth.FirebaseAuth;
import java.util.Calendar;

public class PassengerDetailsActivity extends AppCompatActivity {

    private TextView tourTitleTextView, tourPriceTextView, seatsTextView;
    private EditText travelDateEditText, passengersEditText, nameEditText, emailEditText, phoneEditText;
    private Button nextButton;

    // Data variables
    private int tourId;
    private String tourTitle;
    private double tourPrice;
    private boolean isFlight;
    private String selectedSeats;
    private double totalPrice;
    private int passengerCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_passenger_details);

        // 1. Initialize all UI components
        initViews();

        // 2. Capture Intent Data
        isFlight = getIntent().getBooleanExtra("IS_FLIGHT", false);
        tourId = getIntent().getIntExtra("TOUR_ID", -1);

        if (isFlight) {
            setupFlightUI();
        } else {
            setupTourUI();
        }

        // 3. Setup Listeners and Helpers
        setupDatePicker();
        prefillUserInfo();

        nextButton.setOnClickListener(v -> {
            if (validateInput()) {
                proceedToPayment();
            }
        });

        findViewById(R.id.back_button).setOnClickListener(v -> finish());
    }

    private void initViews() {
        tourTitleTextView = findViewById(R.id.tour_title_text_view);
        tourPriceTextView = findViewById(R.id.tour_price_text_view);
        seatsTextView = findViewById(R.id.seats_text_view); // Make sure to add this to XML
        travelDateEditText = findViewById(R.id.travel_date_edit_text);
        passengersEditText = findViewById(R.id.passengers_edit_text);
        nameEditText = findViewById(R.id.name_edit_text);
        emailEditText = findViewById(R.id.email_edit_text);
        phoneEditText = findViewById(R.id.phone_edit_text);
        nextButton = findViewById(R.id.next_button);
    }

    private void setupFlightUI() {
        String airline = getIntent().getStringExtra("AIRLINE");
        String flightNo = getIntent().getStringExtra("FLIGHT_NUMBER");
        selectedSeats = getIntent().getStringExtra("SELECTED_SEATS");
        totalPrice = getIntent().getDoubleExtra("TOTAL_PRICE", 0.0);
        passengerCount = getIntent().getIntExtra("PASSENGER_COUNT", 1);

        tourTitleTextView.setText(airline + " - " + flightNo);
        tourPriceTextView.setText("$" + totalPrice);

        // Display Seats
        seatsTextView.setVisibility(View.VISIBLE);
        seatsTextView.setText("Seats: " + selectedSeats);

        // Set passenger count based on selected seats
        passengersEditText.setText(String.valueOf(passengerCount));

        // Allow editing
        passengersEditText.setEnabled(true); // Changed from false to true
        passengersEditText.setHint("Based on selected seats: " + passengerCount);
    }

    private void setupTourUI() {
        tourTitle = getIntent().getStringExtra("TOUR_TITLE");
        tourPrice = getIntent().getDoubleExtra("TOUR_PRICE", 0.0);

        tourTitleTextView.setText(tourTitle);
        tourPriceTextView.setText("$" + tourPrice);
        seatsTextView.setVisibility(View.GONE);
    }

    private void setupDatePicker() {
        Calendar calendar = Calendar.getInstance();
        travelDateEditText.setOnClickListener(v -> {
            new DatePickerDialog(this, (view, year, month, day) -> {
                String date = String.format("%04d-%02d-%02d", year, month + 1, day);
                travelDateEditText.setText(date);
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH))
                    .show();
        });
    }

    private void prefillUserInfo() {
        FirebaseAuth mAuth = FirebaseAuth.getInstance();
        if (mAuth.getCurrentUser() != null) {
            nameEditText.setText(mAuth.getCurrentUser().getDisplayName());
            emailEditText.setText(mAuth.getCurrentUser().getEmail());
        }
    }

    private boolean validateInput() {
        if (nameEditText.getText().toString().trim().isEmpty()) {
            nameEditText.setError("Name is required");
            return false;
        }
        if (emailEditText.getText().toString().trim().isEmpty()) {
            emailEditText.setError("Email is required");
            return false;
        }
        if (travelDateEditText.getText().toString().isEmpty()) {
            travelDateEditText.setError("Please select a date");
            return false;
        }
        return true;
    }

    private void proceedToPayment() {
        Intent intent = new Intent(this, PaymentActivity.class);

        // Universal data
        intent.putExtra("IS_FLIGHT", isFlight);
        intent.putExtra("PASSENGER_NAME", nameEditText.getText().toString().trim());
        intent.putExtra("PASSENGER_EMAIL", emailEditText.getText().toString().trim());
        intent.putExtra("PASSENGER_PHONE", phoneEditText.getText().toString().trim());
        intent.putExtra("TRAVEL_DATE", travelDateEditText.getText().toString());

        if (isFlight) {
            intent.putExtra("TOTAL_AMOUNT", totalPrice);
            intent.putExtra("SELECTED_SEATS", selectedSeats);
        } else {
            int count = Integer.parseInt(passengersEditText.getText().toString());
            intent.putExtra("TOTAL_AMOUNT", tourPrice * count);
            intent.putExtra("PASSENGER_COUNT", count);
            intent.putExtra("TOUR_ID", tourId); // IMPORTANT for tours
            intent.putExtra("TOUR_TITLE", tourTitle);
            intent.putExtra("TOUR_PRICE", tourPrice);
        }

        startActivity(intent);
    }
}