package com.example.traveltourapplication.util;



import com.example.traveltourapplication.entity.Destination;
import com.example.traveltourapplication.entity.Flight;
import com.example.traveltourapplication.entity.Tour;

import java.util.ArrayList;
import java.util.List;

public class DataGenerator {

    public static List<Tour> generateDemoTours() {
        List<Tour> tours = new ArrayList<>();

        // Original 4 tours
        tours.add(new Tour(1, "Bali Paradise Tour", "Bali, Indonesia", 7, 899.99,
                "Experience the perfect blend of culture and relaxation in beautiful Bali.",
                "https://images.unsplash.com/photo-1518548419970-58e3b4079ab2?w=800",
                "Beach", 4.8, 124, "Accommodation, Breakfast, Tour Guide, Transfers"));

        tours.add(new Tour(2, "Tokyo City Break", "Tokyo, Japan", 5, 1200.00,
                "Discover the vibrant culture and modern wonders of Tokyo.",
                "https://images.unsplash.com/photo-1540959733332-eab4deabeeaf?w=800",  // Fixed URL
                "Cultural", 4.7, 89, "Accommodation, Breakfast, City Tour, Metro Pass"));

        tours.add(new Tour(3, "Paris Romantic Getaway", "Paris, France", 5, 1500.00,
                "Romantic tour through the city of love with amazing sights.",
                "https://images.unsplash.com/photo-1502602898657-3e91760cbb34?w=800",  // Fixed URL
                "Romantic", 4.9, 156, "Accommodation, Breakfast, Eiffel Tower Ticket, River Cruise"));

        tours.add(new Tour(4, "Dubai Luxury Experience", "Dubai, UAE", 6, 2000.00,
                "Luxury experience in the city of gold with desert safari.",
                "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w-800",
                "Luxury", 4.6, 98, "5-Star Hotel, All Meals, Desert Safari, Burj Khalifa Ticket"));

        // NEW - 5 Popular Tours Added
        tours.add(new Tour(5, "Santorini Sunset Escape", "Santorini, Greece", 6, 1599.99,
                "Experience breathtaking sunsets in the iconic white buildings of Santorini.",
                "https://images.unsplash.com/photo-1570077188670-e3a8d69ac5ff?w=800",
                "Beach", 4.9, 203, "Luxury Villa, All Meals, Sunset Cruise, Wine Tasting"));

        tours.add(new Tour(6, "Swiss Alps Adventure", "Interlaken, Switzerland", 7, 1899.99,
                "Mountain adventures with skiing, hiking, and beautiful alpine scenery.",
                "https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=800",
                "Adventure", 4.8, 145, "Mountain Lodge, Breakfast, Ski Pass, Guide"));

        tours.add(new Tour(7, "New York City Lights", "New York, USA", 5, 1699.99,
                "The city that never sleeps with Broadway, Times Square, and Statue of Liberty.",
                "https://images.unsplash.com/photo-1496442226666-8d4d0e62e6e9?w=800",
                "Cultural", 4.7, 178, "Hotel, Breakfast, Broadway Show, City Tour"));

        tours.add(new Tour(8, "Maldives Overwater Bungalow", "Maldives", 5, 2299.99,
                "Ultimate luxury in overwater bungalows with crystal clear waters.",
                "https://images.unsplash.com/photo-1514282401047-d79a71a590e8?w=800",
                "Luxury", 4.9, 167, "Overwater Villa, All Inclusive, Snorkeling, Spa"));

        tours.add(new Tour(9, "Egypt Pyramids Expedition", "Cairo, Egypt", 6, 1399.99,
                "Ancient history exploration with pyramids, sphinx, and Nile river cruise.",
                "https://images.unsplash.com/photo-1503177119275-0aa32b3a9368?w=800",
                "Historical", 4.6, 132, "Hotel, Meals, Guided Tours, Nile Cruise"));
        return tours;
    }

    public static List<Flight> generateDemoFlights() {
        List<Flight> flights = new ArrayList<>();

        // Dhaka to London flights
        flights.add(new Flight(1, "British Airways", "BA 101", "DAC", "LHR",
                "08:00", "14:30", "10h 30m", 850.00, 1, "Boeing 777", 120));

        flights.add(new Flight(2, "Emirates", "EK 586", "DAC", "LHR",
                "22:15", "06:45", "12h 30m", 920.00, 1, "Airbus A380", 95));

        flights.add(new Flight(3, "Qatar Airways", "QR 647", "DAC", "LHR",
                "01:30", "08:15", "11h 45m", 780.00, 1, "Boeing 787", 110));

        flights.add(new Flight(4, "Biman Bangladesh", "BG 015", "DAC", "LHR",
                "15:45", "22:00", "10h 15m", 720.00, 0, "Boeing 777", 150));

        // Other flights
        flights.add(new Flight(5, "Emirates", "EK 123", "DXB", "JFK",
                "08:00", "14:00", "14h 00m", 1200.00, 0, "Boeing 777", 130));

        flights.add(new Flight(6, "Singapore Airlines", "SQ 317", "SIN", "SYD",
                "09:30", "20:00", "7h 30m", 650.00, 0, "Airbus A350", 140));

        flights.add(new Flight(7, "Turkish Airlines", "TK 17", "IST", "LAX",
                "13:15", "16:45", "13h 30m", 950.00, 1, "Boeing 787", 100));
        // Add these after your existing 7 flights

        flights.add(new Flight(8, "Air France", "AF 234", "CDG", "DXB",
                "10:15", "19:30", "6h 15m", 580.00, 0, "Airbus A330", 115));

        flights.add(new Flight(9, "Lufthansa", "LH 761", "FRA", "BKK",
                "14:00", "06:00", "11h 00m", 820.00, 1, "Airbus A350", 105));

        flights.add(new Flight(10, "Cathay Pacific", "CX 888", "HKG", "SIN",
                "16:45", "20:15", "3h 30m", 320.00, 0, "Airbus A330", 125));

        flights.add(new Flight(11, "Qantas", "QF 2", "SYD", "LHR",
                "17:00", "06:00", "22h 00m", 1450.00, 1, "Boeing 787", 135));

        flights.add(new Flight(12, "Etihad Airways", "EY 401", "AUH", "CDG",
                "23:30", "06:45", "7h 15m", 550.00, 0, "Boeing 777", 110));

        flights.add(new Flight(13, "Malaysia Airlines", "MH 370", "KUL", "PEK",
                "08:30", "14:45", "6h 15m", 480.00, 0, "Boeing 737", 90));

        flights.add(new Flight(14, "Japan Airlines", "JL 45", "NRT", "HND",
                "07:00", "08:00", "1h 00m", 180.00, 0, "Boeing 737", 95));

        flights.add(new Flight(15, "American Airlines", "AA 100", "JFK", "LAX",
                "09:00", "12:00", "6h 00m", 350.00, 0, "Airbus A321", 120));

        flights.add(new Flight(16, "Delta Air Lines", "DL 88", "ATL", "LHR",
                "19:45", "09:30", "8h 45m", 890.00, 0, "Boeing 767", 130));

        flights.add(new Flight(17, "Air India", "AI 101", "DEL", "DXB",
                "21:00", "23:30", "3h 30m", 290.00, 0, "Airbus A320", 85));
        // Add these after the previous 17 flights

        flights.add(new Flight(18, "Virgin Atlantic", "VS 301", "LHR", "JFK",
                "11:30", "14:15", "8h 45m", 950.00, 0, "Boeing 787", 140));

        flights.add(new Flight(19, "Korean Air", "KE 82", "ICN", "LAX",
                "14:45", "09:30", "11h 45m", 1100.00, 1, "Airbus A380", 125));

        flights.add(new Flight(20, "Thai Airways", "TG 911", "BKK", "SYD",
                "22:00", "10:30", "9h 30m", 780.00, 0, "Boeing 777", 115));

        flights.add(new Flight(21, "Swiss International", "LX 180", "ZRH", "SIN",
                "13:15", "08:00", "12h 45m", 1050.00, 1, "Airbus A340", 110));

        flights.add(new Flight(22, "Finnair", "AY 87", "HEL", "NRT",
                "16:30", "08:45", "10h 15m", 920.00, 0, "Airbus A350", 100));

        flights.add(new Flight(23, "Air Canada", "AC 8", "YYZ", "HKG",
                "01:15", "05:45", "15h 30m", 1350.00, 1, "Boeing 777", 130));

        flights.add(new Flight(24, "Qatar Airways", "QR 901", "DOH", "MEL",
                "02:30", "23:45", "14h 15m", 1250.00, 1, "Boeing 777", 145));

        flights.add(new Flight(25, "Emirates", "EK 412", "DXB", "BOM",
                "03:45", "08:30", "3h 45m", 420.00, 0, "Boeing 777", 120));

        flights.add(new Flight(26, "Turkish Airlines", "TK 72", "IST", "JFK",
                "10:00", "13:15", "11h 15m", 980.00, 0, "Boeing 777", 135));

        flights.add(new Flight(27, "Singapore Airlines", "SQ 25", "SIN", "FRA",
                "23:45", "06:30", "12h 45m", 1150.00, 1, "Airbus A350", 125));
        return flights;
    }

    public static List<Destination> generateDemoDestinations() {
        List<Destination> destinations = new ArrayList<>();

        destinations.add(new Destination(1, "Bali", "Indonesia",
                "https://images.unsplash.com/photo-1518548419970-58e3b4079ab2?w=400", 8));

        destinations.add(new Destination(2, "Tokyo", "Japan",
                "https://images.unsplash.com/photo-1540959733332-8ab4c6d0a893?w=400", 7));

        destinations.add(new Destination(3, "Paris", "France",
                "https://images.unsplash.com/photo-1502602898536-47ad22581b52?w=400", 10));

        destinations.add(new Destination(4, "Dubai", "UAE",
                "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400", 12));

        destinations.add(new Destination(5, "London", "UK",
                "https://images.unsplash.com/photo-1513635269975-59663e0ac1ad?w=400", 9));

        return destinations;
    }
}
