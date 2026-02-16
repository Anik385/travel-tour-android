package com.example.traveltourapplication.fragment;

import androidx.fragment.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.example.traveltourapplication.R;
import com.example.traveltourapplication.activity.FlightSearchActivity;

public class FlightsFragment extends Fragment {

    private Button searchFlightsButton;

    public FlightsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_flights, container, false);

        searchFlightsButton = view.findViewById(R.id.search_button);

        searchFlightsButton.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), FlightSearchActivity.class);
            startActivity(intent);
        });

        return view;
    }
}