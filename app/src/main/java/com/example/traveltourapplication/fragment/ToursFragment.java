package com.example.traveltourapplication.fragment;


import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.example.traveltourapplication.R;
import com.example.traveltourapplication.activity.TourListActivity;
import com.example.traveltourapplication.adapter.TourAdapter;
import com.example.traveltourapplication.database.AppDatabase;
import com.example.traveltourapplication.database.TourDao;
import com.example.traveltourapplication.entity.Tour;
import com.example.traveltourapplication.util.DataGenerator;

import java.util.ArrayList;
import java.util.List;

public class ToursFragment extends Fragment {

    private RecyclerView toursRecyclerView;
    private TourAdapter tourAdapter;
    private List<Tour> tourList;
    private Button viewAllButton;
    private TourDao tourDao;

    public ToursFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tours, container, false);

        // Initialize views
        toursRecyclerView = view.findViewById(R.id.tours_recycler_view);
        viewAllButton = view.findViewById(R.id.view_all_button);

        // Setup RecyclerView
        toursRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        tourList = new ArrayList<>();
        tourAdapter = new TourAdapter(getContext(), tourList);
        toursRecyclerView.setAdapter(tourAdapter);

        // Initialize database
        tourDao = AppDatabase.getInstance(getContext()).tourDao();

        // Load featured tours
        loadFeaturedTours();

        // Setup view all button
        viewAllButton.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), TourListActivity.class);
            startActivity(intent);
        });

        return view;
    }

    private void loadFeaturedTours() {
        new Thread(() -> {
            // First clear existing tours to force reload
            tourDao.deleteAllTours();

            // Generate and insert new tours
            List<Tour> demoData = DataGenerator.generateDemoTours();
            tourDao.insertAllTours(demoData);

            // Get ALL tours
            List<Tour> tours = tourDao.getAllTours();

            final List<Tour> finalTours = tours;
            getActivity().runOnUiThread(() -> {
                tourList.clear();
                tourList.addAll(finalTours);
                tourAdapter.notifyDataSetChanged();
            });
        }).start();
    }
}