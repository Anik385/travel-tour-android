package com.example.traveltourapplication.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import com.example.traveltourapplication.R;
import com.example.traveltourapplication.adapter.FlightAdapter;
import com.example.traveltourapplication.entity.Flight;
import com.example.traveltourapplication.database.AppDatabase;
import com.example.traveltourapplication.database.FlightDao;
import com.example.traveltourapplication.util.DataGenerator;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FlightSearchActivity extends AppCompatActivity {

    private AutoCompleteTextView fromEditText, toEditText;
    private EditText departureDateEditText, returnDateEditText;
    private Spinner travelersSpinner, classSpinner;
    private Button searchButton;
    private RecyclerView flightsRecyclerView;
    private FlightAdapter flightAdapter;
    private List<Flight> flightList;
    private FlightDao flightDao;
    private TextView noResultsTextView;

    // Airport codes and names mapping
    private Map<String, String[]> airportMap = new HashMap<String, String[]>() {{
        put("dhaka", new String[]{"DAC", "Dhaka"});
        put("london", new String[]{"LHR", "London"});
        put("dubai", new String[]{"DXB", "Dubai"});
        put("new york", new String[]{"JFK", "New York"});
        put("singapore", new String[]{"SIN", "Singapore"});
        put("sydney", new String[]{"SYD", "Sydney"});
        put("istanbul", new String[]{"IST", "Istanbul"});
        put("los angeles", new String[]{"LAX", "Los Angeles"});
    }};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flight_search);

        // Initialize views
        fromEditText = findViewById(R.id.from_edit_text);
        toEditText = findViewById(R.id.to_edit_text);
        departureDateEditText = findViewById(R.id.departure_date_edit_text);
        returnDateEditText = findViewById(R.id.return_date_edit_text);
        travelersSpinner = findViewById(R.id.travelers_spinner);
        classSpinner = findViewById(R.id.class_spinner);
        searchButton = findViewById(R.id.search_button);
        flightsRecyclerView = findViewById(R.id.flights_recycler_view);
        noResultsTextView = findViewById(R.id.no_results_text_view);

        // Setup auto-complete for airports
        setupAutoComplete();

        // Setup spinners
        setupSpinners();

        // Setup date pickers
        setupDatePickers();

        // Setup RecyclerView
        flightList = new ArrayList<>();
        flightAdapter = new FlightAdapter(this, flightList);
        flightsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        flightsRecyclerView.setAdapter(flightAdapter);

        // Initialize database
        flightDao = AppDatabase.getInstance(this).flightDao();

        // Load demo flights if empty
        loadDemoFlights();

        // Setup search button
        searchButton.setOnClickListener(v -> searchFlights());

        // Setup back button
        findViewById(R.id.back_button).setOnClickListener(v -> onBackPressed());
    }

    private void setupAutoComplete() {
        String[] airports = {
                "Dhaka (DAC)", "London (LHR)", "Dubai (DXB)", "New York (JFK)",
                "Singapore (SIN)", "Sydney (SYD)", "Istanbul (IST)", "Los Angeles (LAX)"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_dropdown_item_1line, airports);

        fromEditText.setAdapter(adapter);
        toEditText.setAdapter(adapter);
    }

    private void setupSpinners() {
        // Travelers spinner
        String[] travelers = {"1 Traveler", "2 Travelers", "3 Travelers", "4 Travelers", "5 Travelers"};
        ArrayAdapter<String> travelersAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, travelers);
        travelersAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        travelersSpinner.setAdapter(travelersAdapter);

        // Class spinner
        String[] classes = {"Economy", "Premium Economy", "Business", "First Class"};
        ArrayAdapter<String> classAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, classes);
        classAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        classSpinner.setAdapter(classAdapter);
    }

    private void setupDatePickers() {
        Calendar calendar = Calendar.getInstance();

        departureDateEditText.setOnClickListener(v -> {
            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    this,
                    (view, year, month, dayOfMonth) -> {
                        String date = String.format("%04d-%02d-%02d", year, month + 1, dayOfMonth);
                        departureDateEditText.setText(date);
                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)
            );
            datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis());
            datePickerDialog.show();
        });

        returnDateEditText.setOnClickListener(v -> {
            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    this,
                    (view, year, month, dayOfMonth) -> {
                        String date = String.format("%04d-%02d-%02d", year, month + 1, dayOfMonth);
                        returnDateEditText.setText(date);
                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)
            );
            datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis());
            datePickerDialog.show();
        });
    }

    private void loadDemoFlights() {
        new Thread(() -> {
            List<Flight> flights = flightDao.getAllFlights();
            if (flights.isEmpty()) {
                List<Flight> demoFlights = DataGenerator.generateDemoFlights();
                flightDao.insertAllFlights(demoFlights);
                flights = demoFlights;
            }

            List<Flight> finalFlights = flights;
            runOnUiThread(() -> {
                flightList.clear();
                flightList.addAll(finalFlights);
                flightAdapter.notifyDataSetChanged();
            });
        }).start();
    }

    private void searchFlights() {
        String from = fromEditText.getText().toString().trim();
        String to = toEditText.getText().toString().trim();
        String departureDate = departureDateEditText.getText().toString().trim();

        if (from.isEmpty() || to.isEmpty()) {
            Toast.makeText(this, "Please enter both departure and destination", Toast.LENGTH_SHORT).show();
            return;
        }

        if (departureDate.isEmpty()) {
            Toast.makeText(this, "Please select departure date", Toast.LENGTH_SHORT).show();
            return;
        }

        // Show loading
        searchButton.setText("Searching...");
        searchButton.setEnabled(false);

        new Thread(() -> {
            // Extract city name from input (e.g., "Dhaka (DAC)" -> "dhaka")
            String fromCity = extractCityName(from.toLowerCase());
            String toCity = extractCityName(to.toLowerCase());

            // Get all flights first
            List<Flight> allFlights = flightDao.getAllFlights();
            List<Flight> filteredFlights = new ArrayList<>();

            // Filter flights based on departure and arrival
            for (Flight flight : allFlights) {
                String depAirport = flight.getDepartureAirport().toLowerCase();
                String arrAirport = flight.getArrivalAirport().toLowerCase();

                // Check if flight matches search criteria
                boolean matchesFrom = depAirport.contains(fromCity) ||
                        fromCity.contains(depAirport) ||
                        (fromCity.equals("dhaka") && depAirport.equals("dac")) ||
                        (fromCity.equals("london") && depAirport.equals("lhr"));

                boolean matchesTo = arrAirport.contains(toCity) ||
                        toCity.contains(arrAirport) ||
                        (toCity.equals("dhaka") && arrAirport.equals("dac")) ||
                        (toCity.equals("london") && arrAirport.equals("lhr"));

                if (matchesFrom && matchesTo) {
                    filteredFlights.add(flight);
                }
            }

            runOnUiThread(() -> {
                searchButton.setText("Search Flights");
                searchButton.setEnabled(true);

                flightList.clear();
                flightList.addAll(filteredFlights);
                flightAdapter.notifyDataSetChanged();

                if (filteredFlights.isEmpty()) {
                    noResultsTextView.setVisibility(View.VISIBLE);
                    noResultsTextView.setText("No flights found from " + from + " to " + to);
                    Toast.makeText(FlightSearchActivity.this,
                            "No flights found for your search", Toast.LENGTH_SHORT).show();
                } else {
                    noResultsTextView.setVisibility(View.GONE);
                    Toast.makeText(FlightSearchActivity.this,
                            "Found " + filteredFlights.size() + " flights", Toast.LENGTH_SHORT).show();
                }
            });
        }).start();
    }

    private String extractCityName(String input) {
        // Remove airport code in parentheses
        if (input.contains("(")) {
            return input.substring(0, input.indexOf("(")).trim();
        }
        return input.trim();
    }
}