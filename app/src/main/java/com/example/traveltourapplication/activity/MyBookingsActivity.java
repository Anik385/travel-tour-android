package com.example.traveltourapplication.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.widget.Toast;
import com.example.traveltourapplication.R;
import com.example.traveltourapplication.adapter.BookingAdapter;
import com.example.traveltourapplication.entity.Booking;
import com.example.traveltourapplication.database.AppDatabase;
import com.example.traveltourapplication.database.BookingDao;
import com.google.firebase.auth.FirebaseAuth;
import java.util.ArrayList;
import java.util.List;

public class MyBookingsActivity extends AppCompatActivity {

    private RecyclerView bookingsRecyclerView;
    private BookingAdapter bookingAdapter;
    private List<Booking> bookingList;
    private BookingDao bookingDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_bookings);

        bookingsRecyclerView = findViewById(R.id.bookings_recycler_view);
        bookingList = new ArrayList<>();
        bookingAdapter = new BookingAdapter(this, bookingList);

        bookingsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        bookingsRecyclerView.setAdapter(bookingAdapter);

        bookingDao = AppDatabase.getInstance(this).bookingDao();

        loadBookings();

        findViewById(R.id.back_button).setOnClickListener(v -> onBackPressed());
    }

    private void loadBookings() {
        new Thread(() -> {
            String userId = FirebaseAuth.getInstance().getCurrentUser() != null ?
                    FirebaseAuth.getInstance().getCurrentUser().getUid() : "guest";

            List<Booking> bookings = bookingDao.getBookingsByUser(userId);

            runOnUiThread(() -> {
                bookingList.clear();
                bookingList.addAll(bookings);
                bookingAdapter.notifyDataSetChanged();

                if (bookings.isEmpty()) {
                    Toast.makeText(MyBookingsActivity.this,
                            "No bookings found", Toast.LENGTH_SHORT).show();
                }
            });
        }).start();
    }
}
