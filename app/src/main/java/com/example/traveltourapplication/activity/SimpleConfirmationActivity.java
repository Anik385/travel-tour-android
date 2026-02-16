package com.example.traveltourapplication.activity;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import com.example.traveltourapplication.MainActivity;
import com.example.traveltourapplication.R;

public class SimpleConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_simple_confirmation);

        TextView confirmationText = findViewById(R.id.confirmation_text);
        Button doneButton = findViewById(R.id.done_button);

        String bookingRef = getIntent().getStringExtra("BOOKING_REFERENCE");
        String tourTitle = getIntent().getStringExtra("TOUR_TITLE");
        double totalAmount = getIntent().getDoubleExtra("TOTAL_AMOUNT", 0.0);

        confirmationText.setText("Booking Confirmed!\n\n" +
                "Reference: " + bookingRef + "\n" +
                "Tour: " + tourTitle + "\n" +
                "Amount: $" + totalAmount + "\n\n" +
                "Thank you for your booking!");

        doneButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
    }
}
