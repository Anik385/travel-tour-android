package com.example.traveltourapplication.fragment;


import androidx.fragment.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;

import com.example.traveltourapplication.R;
import com.example.traveltourapplication.activity.FlightSearchActivity;
import com.example.traveltourapplication.activity.TourListActivity;


public class HomeFragment extends Fragment {

    private EditText searchEditText;
    private ImageButton searchButton;
    private Button exploreToursButton, exploreFlightsButton;

    public HomeFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Initialize views
        searchEditText = view.findViewById(R.id.search_edit_text);
        searchButton = view.findViewById(R.id.search_button);

        exploreToursButton = view.findViewById(R.id.explore_tours_button);
        exploreFlightsButton = view.findViewById(R.id.explore_flights_button);

        // Setup search
        searchButton.setOnClickListener(v -> {
            String query = searchEditText.getText().toString().trim();
            if (!query.isEmpty()) {
                searchTours(query);
            }
        });

        // Setup explore buttons
        exploreToursButton.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), TourListActivity.class);
            startActivity(intent);
        });

        exploreFlightsButton.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), FlightSearchActivity.class);
            startActivity(intent);
        });

        return view;
    }

    private void searchTours(String query) {
        Intent intent = new Intent(getActivity(), TourListActivity.class);
        intent.putExtra("SEARCH_QUERY", query);
        startActivity(intent);
    }
}