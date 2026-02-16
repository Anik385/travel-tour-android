package com.example.traveltourapplication.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import com.example.traveltourapplication.R;
import com.example.traveltourapplication.adapter.SeatAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class SeatSelectionActivity extends AppCompatActivity {

    private RecyclerView seatsRecyclerView;
    private SeatAdapter seatAdapter;
    private List<com.example.traveltourapplication.entity.Seat> seatList;
    private TextView selectedSeatsTextView, totalPriceTextView;
    private Button confirmSeatsButton;

    private String flightId, flightNumber, airline;
    private double basePrice;
    private final List<com.example.traveltourapplication.entity.Seat> selectedSeatsList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seat_selection);

        // 1. Get flight data from intent
        Intent intent = getIntent();
        flightId = intent.getStringExtra("FLIGHT_ID");
        flightNumber = intent.getStringExtra("FLIGHT_NUMBER");
        airline = intent.getStringExtra("AIRLINE");
        basePrice = intent.getDoubleExtra("BASE_PRICE", 0.0);

        // 2. Initialize views
        seatsRecyclerView = findViewById(R.id.seats_recycler_view);
        selectedSeatsTextView = findViewById(R.id.selected_seats_text_view);
        totalPriceTextView = findViewById(R.id.total_price_text_view);
        confirmSeatsButton = findViewById(R.id.confirm_seats_button);

        // 3. Setup seat layout
        setupSeatLayout();

        // 4. Setup listeners
        confirmSeatsButton.setOnClickListener(v -> {
            if (selectedSeatsList.isEmpty()) {
                Toast.makeText(this, "Please select at least one seat", Toast.LENGTH_SHORT).show();
            } else {
                proceedToPassengerDetails();
            }
        });

        findViewById(R.id.back_button).setOnClickListener(v -> finish());
    }

    private void setupSeatLayout() {
        seatList = generateSeats();

        // 7 columns total: [Seat][Seat][Seat] [Aisle] [Seat][Seat][Seat]
        GridLayoutManager layoutManager = new GridLayoutManager(this, 7);
        seatsRecyclerView.setLayoutManager(layoutManager);

        seatAdapter = new SeatAdapter(this, seatList, (seat, position) -> {
            if (seat.isAvailable()) {
                if (seat.isSelected()) {
                    seat.setSelected(false);
                    selectedSeatsList.remove(seat);
                } else {
                    seat.setSelected(true);
                    selectedSeatsList.add(seat);
                }
                seatAdapter.notifyItemChanged(position);
                updateSelectionSummary();
            } else {
                Toast.makeText(this, "This seat is already booked", Toast.LENGTH_SHORT).show();
            }
        });

        seatsRecyclerView.setAdapter(seatAdapter);
    }

    private List<com.example.traveltourapplication.entity.Seat> generateSeats() {
        List<com.example.traveltourapplication.entity.Seat> seats = new ArrayList<>();
        String[] rows = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J"};

        for (String rowName : rows) {
            for (int col = 1; col <= 7; col++) {
                if (col == 4) {
                    // This is the Aisle column
                    com.example.traveltourapplication.entity.Seat aisle = new com.example.traveltourapplication.entity.Seat();
                    aisle.setAisle(true);
                    seats.add(aisle);
                } else {
                    // Map visual column to actual seat number (1,2,3, gap, 4,5,6)
                    int seatNum = (col < 4) ? col : col - 1;
                    String seatCode = rowName + seatNum;

                    com.example.traveltourapplication.entity.Seat seat = new com.example.traveltourapplication.entity.Seat();
                    seat.setSeatId(flightId + "_" + seatCode);
                    seat.setSeatNumber(seatCode);
                    seat.setFlightId(flightId);
                    seat.setAvailable(Math.random() > 0.2); // 80% chance available
                    seat.setSelected(false);
                    seat.setAisle(false);

                    // Pricing logic
                    if (rowName.equals("A") || rowName.equals("B")) {
                        seat.setSeatClass("Business");
                        seat.setPrice(basePrice * 1.5);
                    } else {
                        seat.setSeatClass("Economy");
                        seat.setPrice(basePrice);
                    }

                    // Position logic
                    if (col == 1 || col == 7) seat.setPosition("Window");
                    else if (col == 2 || col == 6) seat.setPosition("Middle");
                    else seat.setPosition("Aisle-Side");

                    seats.add(seat);
                }
            }
        }
        return seats;
    }

    private void updateSelectionSummary() {
        if (selectedSeatsList.isEmpty()) {
            selectedSeatsTextView.setText("No seats selected");
            totalPriceTextView.setText("Total: $0.00");
        } else {
            StringBuilder sb = new StringBuilder("Seats: ");
            double total = 0.0;
            for (int i = 0; i < selectedSeatsList.size(); i++) {
                sb.append(selectedSeatsList.get(i).getSeatNumber());
                total += selectedSeatsList.get(i).getPrice();
                if (i < selectedSeatsList.size() - 1) sb.append(", ");
            }
            selectedSeatsTextView.setText(sb.toString());
            totalPriceTextView.setText(String.format(Locale.getDefault(), "Total: $%.2f", total));
        }
    }

    private void proceedToPassengerDetails() {
        double finalTotal = 0.0;
        StringBuilder seatCodes = new StringBuilder();

        for (com.example.traveltourapplication.entity.Seat s : selectedSeatsList) {
            finalTotal += s.getPrice();
            seatCodes.append(s.getSeatNumber()).append(",");
        }

        if (seatCodes.length() > 0) seatCodes.setLength(seatCodes.length() - 1);

        Intent intent = new Intent(this, PassengerDetailsActivity.class);
        intent.putExtra("FLIGHT_ID", flightId);
        intent.putExtra("FLIGHT_NUMBER", flightNumber);
        intent.putExtra("TOTAL_PRICE", finalTotal);
        intent.putExtra("SELECTED_SEATS", seatCodes.toString());
        intent.putExtra("PASSENGER_COUNT", selectedSeatsList.size());
        intent.putExtra("IS_FLIGHT", true);
        startActivity(intent);
    }
}