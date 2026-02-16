package com.example.traveltourapplication.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.traveltourapplication.R;
import com.example.traveltourapplication.entity.Booking;

import java.util.List;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.ViewHolder> {

    private Context context;
    private List<Booking> bookingList;

    public BookingAdapter(Context context, List<Booking> bookingList) {
        this.context = context;
        this.bookingList = bookingList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_booking, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Booking booking = bookingList.get(position);

        holder.bookingReference.setText("Ref: " + booking.getBookingReference());
        holder.bookingDate.setText(booking.getBookingDate());
        holder.bookingAmount.setText("$" + booking.getTotalAmount());
        holder.bookingStatus.setText(booking.getStatus());

        // Set status color
        switch (booking.getStatus().toLowerCase()) {
            case "confirmed":
                holder.bookingStatus.setTextColor(context.getResources().getColor(R.color.success));
                break;
            case "cancelled":
                holder.bookingStatus.setTextColor(context.getResources().getColor(R.color.error));
                break;
            case "completed":
                holder.bookingStatus.setTextColor(context.getResources().getColor(R.color.info));
                break;
        }
    }

    @Override
    public int getItemCount() {
        return bookingList.size();
    }

    public void updateList(List<Booking> newList) {
        bookingList.clear();
        bookingList.addAll(newList);
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView bookingReference, bookingDate, bookingAmount, bookingStatus;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            bookingReference = itemView.findViewById(R.id.booking_reference);
            bookingDate = itemView.findViewById(R.id.booking_date);
            bookingAmount = itemView.findViewById(R.id.booking_amount);
            bookingStatus = itemView.findViewById(R.id.booking_status);
        }
    }
}
