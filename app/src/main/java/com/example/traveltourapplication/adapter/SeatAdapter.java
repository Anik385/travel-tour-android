package com.example.traveltourapplication.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.traveltourapplication.R;
import com.example.traveltourapplication.entity.Seat;
import java.util.List;

public class SeatAdapter extends RecyclerView.Adapter<SeatAdapter.ViewHolder> {

    public interface OnSeatClickListener {
        void onSeatClick(Seat seat, int position);
    }

    private Context context;
    private List<Seat> seatList;
    private OnSeatClickListener listener;

    public SeatAdapter(Context context, List<Seat> seatList, OnSeatClickListener listener) {
        this.context = context;
        this.seatList = seatList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_seat, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Seat seat = seatList.get(position);

        if (seat.isAisle()) {
            // Aisle separator
            holder.seatTextView.setVisibility(View.INVISIBLE);
            holder.itemView.setBackgroundColor(Color.TRANSPARENT);
            holder.itemView.setOnClickListener(null);
        } else {
            holder.seatTextView.setVisibility(View.VISIBLE);
            holder.seatTextView.setText(seat.getSeatNumber());

            // Set background based on seat status
            if (!seat.isAvailable()) {
                // Booked seat
                holder.seatTextView.setBackgroundResource(R.drawable.seat_booked);
                holder.itemView.setOnClickListener(null);
            } else if (seat.isSelected()) {
                // Selected seat
                holder.seatTextView.setBackgroundResource(R.drawable.seat_selected);
                holder.itemView.setOnClickListener(v -> listener.onSeatClick(seat, position));
            } else {
                // Available seat
                holder.seatTextView.setBackgroundResource(R.drawable.seat_available);
                holder.itemView.setOnClickListener(v -> listener.onSeatClick(seat, position));
            }
        }
    }

    @Override
    public int getItemCount() {
        return seatList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView seatTextView;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            seatTextView = itemView.findViewById(R.id.seat_text_view);
        }
    }
}