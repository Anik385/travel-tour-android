package com.example.traveltourapplication.activity;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import com.example.traveltourapplication.R;

public class FlightBookingActivity extends AppCompatActivity {

    private TextView flightDetailsTextView, priceTextView;
    private Button bookFlightButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flight_booking);

        // 1. Get flight data from the incoming intent
        Intent incomingIntent = getIntent(); // Renamed to avoid confusion
        String flightId = incomingIntent.getStringExtra("FLIGHT_ID"); // Ensure this is retrieved
        String flightNumber = incomingIntent.getStringExtra("FLIGHT_NUMBER");
        String airline = incomingIntent.getStringExtra("AIRLINE");
        String departure = incomingIntent.getStringExtra("DEPARTURE");
        String arrival = incomingIntent.getStringExtra("ARRIVAL");
        String departureTime = incomingIntent.getStringExtra("DEPARTURE_TIME");
        String arrivalTime = incomingIntent.getStringExtra("ARRIVAL_TIME");
        String duration = incomingIntent.getStringExtra("DURATION");
        int stops = incomingIntent.getIntExtra("STOPS", 0);
        double price = incomingIntent.getDoubleExtra("PRICE", 0.0);

        // 2. Initialize views
        flightDetailsTextView = findViewById(R.id.flight_details_text_view);
        priceTextView = findViewById(R.id.price_text_view);
        bookFlightButton = findViewById(R.id.book_flight_button);

        // 3. Set flight details text
        String flightDetails = airline + " " + flightNumber + "\n" +
                departure + " → " + arrival + "\n" +
                "Departure: " + departureTime + "\n" +
                "Arrival: " + arrivalTime + "\n" +
                "Duration: " + duration + "\n" +
                "Stops: " + (stops == 0 ? "Non-stop" : stops + " stop(s)");

        flightDetailsTextView.setText(flightDetails);
        priceTextView.setText("$" + price);

        // 4. Setup book button (Renamed inner intent to 'seatIntent')
        bookFlightButton.setOnClickListener(v -> {
            // Navigate to seat selection
            Intent seatIntent = new Intent(FlightBookingActivity.this, SeatSelectionActivity.class);
            seatIntent.putExtra("FLIGHT_ID", flightId);
            seatIntent.putExtra("FLIGHT_NUMBER", flightNumber);
            seatIntent.putExtra("AIRLINE", airline);
            seatIntent.putExtra("BASE_PRICE", price); // Use price as base price
            startActivity(seatIntent);
        });

        // Setup back button
        findViewById(R.id.back_button).setOnClickListener(v -> onBackPressed());
    }
}

//package com.example.traveltourapplication.activity;
//
//
//import androidx.appcompat.app.AppCompatActivity;
//import android.content.Intent;
//import android.os.Bundle;
//import android.widget.Button;
//import android.widget.TextView;
//import com.example.traveltourapplication.R;
//
//public class FlightBookingActivity extends AppCompatActivity {
//
//    private TextView flightNumberTextView, airlineTextView, routeTextView,
//            timeTextView, priceTextView, totalTextView;
//    private Button bookButton;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_flight_booking);
//
//        // Get flight data from intent
//        Intent intent = getIntent();
//        String flightNumber = intent.getStringExtra("FLIGHT_NUMBER");
//        String airline = intent.getStringExtra("AIRLINE");
//        String departure = intent.getStringExtra("DEPARTURE");
//        String arrival = intent.getStringExtra("ARRIVAL");
//        String departureTime = intent.getStringExtra("DEPARTURE_TIME");
//        String arrivalTime = intent.getStringExtra("ARRIVAL_TIME");
//        double price = intent.getDoubleExtra("PRICE", 0.0);
//
//        // Initialize views
//        flightNumberTextView = findViewById(R.id.flight_number_text_view);
//        airlineTextView = findViewById(R.id.airline_text_view);
//        routeTextView = findViewById(R.id.route_text_view);
//        timeTextView = findViewById(R.id.time_text_view);
//        priceTextView = findViewById(R.id.price_text_view);
//        totalTextView = findViewById(R.id.total_text_view);
//        bookButton = findViewById(R.id.book_button);
//
//        // Set flight data
//        flightNumberTextView.setText("Flight: " + flightNumber);
//        airlineTextView.setText(airline);
//        routeTextView.setText(departure + " → " + arrival);
//        timeTextView.setText(departureTime + " - " + arrivalTime);
//        priceTextView.setText("Price per passenger: $" + price);
//        totalTextView.setText("Total: $" + price); // You can add passenger count later
//
//        // Setup book button
//        bookButton.setOnClickListener(v -> {
//            // Navigate to passenger details for flight
//            Intent bookingIntent = new Intent(this, PassengerDetailsActivity.class);
//            bookingIntent.putExtra("FLIGHT_ID", intent.getIntExtra("FLIGHT_ID", -1));
//            bookingIntent.putExtra("FLIGHT_NUMBER", flightNumber);
//            bookingIntent.putExtra("AIRLINE", airline);
//            bookingIntent.putExtra("PRICE", price);
//            startActivity(bookingIntent);
//        });
//
//        // Setup back button
//        findViewById(R.id.back_button).setOnClickListener(v -> onBackPressed());
//    }
//}
