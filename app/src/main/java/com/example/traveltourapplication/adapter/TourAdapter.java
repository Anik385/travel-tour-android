package com.example.traveltourapplication.adapter;


import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.traveltourapplication.R;
import com.example.traveltourapplication.activity.TourDetailActivity;
import com.example.traveltourapplication.entity.Tour;

import java.util.List;

public class TourAdapter extends RecyclerView.Adapter<TourAdapter.ViewHolder> {

    private Context context;
    private List<Tour> tourList;

    public TourAdapter(Context context, List<Tour> tourList) {
        this.context = context;
        this.tourList = tourList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_tour, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Tour tour = tourList.get(position);

        // Load image
        Glide.with(context)
                .load(tour.getImageUrl())
                .placeholder(R.drawable.placeholder_image)
                .into(holder.tourImage);

        // Set text
        holder.tourTitle.setText(tour.getTitle());
        holder.tourDestination.setText(tour.getDestination());
        holder.tourDuration.setText(tour.getDuration() + " days");
        holder.tourPrice.setText("$" + tour.getPrice());
        holder.tourRating.setText(String.valueOf(tour.getRating()));

        // Set click listener
        holder.cardView.setOnClickListener(v -> {
            Intent intent = new Intent(context, TourDetailActivity.class);
            intent.putExtra("TOUR_ID", tour.getId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return tourList.size();
    }

    public void updateList(List<Tour> newList) {
        tourList.clear();
        tourList.addAll(newList);
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        ImageView tourImage;
        TextView tourTitle, tourDestination, tourDuration, tourPrice, tourRating;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.tour_card_view);
            tourImage = itemView.findViewById(R.id.tour_image);
            tourTitle = itemView.findViewById(R.id.tour_title);
            tourDestination = itemView.findViewById(R.id.tour_destination);
            tourDuration = itemView.findViewById(R.id.tour_duration);
            tourPrice = itemView.findViewById(R.id.tour_price);
            tourRating = itemView.findViewById(R.id.tour_rating);
        }
    }
}
