package com.example.traveltourapplication.activity;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.example.traveltourapplication.R;

public class PaymentActivity extends AppCompatActivity {

    private TextView totalAmountTextView;
    private RadioGroup paymentMethodGroup;
    private Button payButton;

    private int tourId;
    private String tourTitle, travelDate, passengerName, passengerEmail, passengerPhone, selectedSeats;
    private double tourPrice, totalAmount;
    private int passengers;
    private boolean isFlight;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        // 1. Get detailed intent data
        getIntentData();

        // 2. Initialize views
        totalAmountTextView = findViewById(R.id.total_amount_text_view);
        paymentMethodGroup = findViewById(R.id.payment_method_group);
        payButton = findViewById(R.id.pay_button);

        // 3. Display summary
        totalAmountTextView.setText(String.format("Total Amount: $%.2f", totalAmount));

        // 4. Listeners
        payButton.setOnClickListener(v -> {
            if (validatePayment()) {
                processPayment();
            }
        });

        findViewById(R.id.back_button).setOnClickListener(v -> finish());
    }

    private void getIntentData() {
        Intent intent = getIntent();
        isFlight = intent.getBooleanExtra("IS_FLIGHT", false);
        tourId = intent.getIntExtra("TOUR_ID", -1);
        tourTitle = intent.getStringExtra("TOUR_TITLE");
        tourPrice = intent.getDoubleExtra("TOUR_PRICE", 0.0);
        travelDate = intent.getStringExtra("TRAVEL_DATE");
        passengers = intent.getIntExtra("PASSENGERS", 1);
        passengerName = intent.getStringExtra("PASSENGER_NAME");
        passengerEmail = intent.getStringExtra("PASSENGER_EMAIL");
        passengerPhone = intent.getStringExtra("PASSENGER_PHONE");
        totalAmount = intent.getDoubleExtra("TOTAL_AMOUNT", 0.0);

        // Handle optional seat data
        if (intent.hasExtra("SELECTED_SEATS")) {
            selectedSeats = intent.getStringExtra("SELECTED_SEATS");
        }
    }

    private boolean validatePayment() {
        if (paymentMethodGroup.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Please select a payment method", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private void processPayment() {
        int selectedId = paymentMethodGroup.getCheckedRadioButtonId();
        RadioButton selectedButton = findViewById(selectedId);
        String paymentMethod = selectedButton.getText().toString();

        // Navigate to final confirmation
        Intent intent = new Intent(this, BookingConfirmationActivity.class);

        // Pass ALL required data
        intent.putExtra("TOUR_ID", tourId); // IMPORTANT
        intent.putExtra("IS_FLIGHT", isFlight);
        intent.putExtra("TOUR_TITLE", tourTitle);
        intent.putExtra("TRAVEL_DATE", travelDate);
        intent.putExtra("PASSENGERS", passengers);
        intent.putExtra("PASSENGER_NAME", passengerName);
        intent.putExtra("PASSENGER_EMAIL", passengerEmail);
        intent.putExtra("PASSENGER_PHONE", passengerPhone);
        intent.putExtra("TOTAL_AMOUNT", totalAmount);
        intent.putExtra("PAYMENT_METHOD", paymentMethod);

        // Flight-specific data
        if (selectedSeats != null) {
            intent.putExtra("SELECTED_SEATS", selectedSeats);
        }

        startActivity(intent);
        finish(); // Close payment page
    }
}