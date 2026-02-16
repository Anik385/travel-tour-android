package com.example.traveltourapplication.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.traveltourapplication.R;
import com.example.traveltourapplication.activity.FlightBookingActivity;
import com.example.traveltourapplication.entity.Flight;
import java.util.List;

public class FlightAdapter extends RecyclerView.Adapter<FlightAdapter.ViewHolder> {

    private Context context;
    private List<Flight> flightList;

    public FlightAdapter(Context context, List<Flight> flightList) {
        this.context = context;
        this.flightList = flightList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_flight, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Flight flight = flightList.get(position);

        holder.airlineText.setText(flight.getAirline());
        holder.flightNumberText.setText(flight.getFlightNumber());
        holder.routeText.setText(flight.getDepartureAirport() + " → " + flight.getArrivalAirport());
        holder.timeText.setText(flight.getDepartureTime() + " - " + flight.getArrivalTime());
        holder.durationText.setText(flight.getDuration());
        holder.priceText.setText("$" + flight.getPrice());

        int stops = flight.getStops();
        if (stops == 0) {
            holder.stopsText.setText("Non-stop");
        } else {
            holder.stopsText.setText(stops + " stop" + (stops != 1 ? "s" : ""));
        }

        // Set click listener - This is the correct place!
        holder.cardView.setOnClickListener(v -> {
            // Navigate to flight booking
            Intent intent = new Intent(context, FlightBookingActivity.class);
            intent.putExtra("FLIGHT_ID", flight.getId());
            intent.putExtra("FLIGHT_NUMBER", flight.getFlightNumber());
            intent.putExtra("AIRLINE", flight.getAirline());
            intent.putExtra("DEPARTURE", flight.getDepartureAirport());
            intent.putExtra("ARRIVAL", flight.getArrivalAirport());
            intent.putExtra("DEPARTURE_TIME", flight.getDepartureTime());
            intent.putExtra("ARRIVAL_TIME", flight.getArrivalTime());
            intent.putExtra("DURATION", flight.getDuration());
            intent.putExtra("STOPS", flight.getStops());
            intent.putExtra("PRICE", flight.getPrice());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return flightList.size();
    }

    public void updateList(List<Flight> newList) {
        flightList.clear();
        flightList.addAll(newList);
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        TextView airlineText, flightNumberText, routeText, timeText, durationText, priceText, stopsText;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.flight_card_view);
            airlineText = itemView.findViewById(R.id.airline_text);
            flightNumberText = itemView.findViewById(R.id.flight_number_text);
            routeText = itemView.findViewById(R.id.route_text);
            timeText = itemView.findViewById(R.id.time_text);
            durationText = itemView.findViewById(R.id.duration_text);
            priceText = itemView.findViewById(R.id.price_text);
            stopsText = itemView.findViewById(R.id.stops_text);
        }
    }
}