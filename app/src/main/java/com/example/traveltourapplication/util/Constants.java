package com.example.traveltourapplication.util;

public class Constants {
    public static final String DATABASE_NAME = "travel_tour.db";
    public static final String PREF_NAME = "travel_tour_prefs";
    public static final String KEY_USER_LOGGED_IN = "user_logged_in";
    public static final String KEY_USER_ID = "user_id";
    public static final String KEY_USER_EMAIL = "user_email";
    public static final String KEY_USER_NAME = "user_name";

    // Shared Preferences Keys
    public static final String KEY_FIRST_TIME = "first_time";
    public static final String KEY_LAST_SYNC = "last_sync";

    // Intent Extras
    public static final String EXTRA_TOUR_ID = "tour_id";
    public static final String EXTRA_FLIGHT_ID = "flight_id";
    public static final String EXTRA_DESTINATION = "destination";
    public static final String EXTRA_SEARCH_QUERY = "search_query";

    // Firebase paths
    public static final String FIREBASE_USERS = "users";
    public static final String FIREBASE_TOURS = "tours";
    public static final String FIREBASE_FLIGHTS = "flights";
    public static final String FIREBASE_BOOKINGS = "bookings";

    // Default values
    public static final int DEFAULT_TOUR_ID = -1;
    public static final String DEFAULT_CURRENCY = "$";

    // API Constants
    public static final int CONNECTION_TIMEOUT = 30;
    public static final int READ_TIMEOUT = 30;
}


//public class Constants {
//    public static final String DATABASE_NAME = "travel_tour.db";
//    public static final String PREF_NAME = "travel_tour_prefs";
//    public static final String KEY_USER_LOGGED_IN = "user_logged_in";
//    public static final String KEY_USER_ID = "user_id";
//    public static final String KEY_USER_EMAIL = "user_email";
//
//    // API URLs (if using backend)
//    public static final String BASE_URL = "https://your-api.com/";
//    public static final String TOURS_ENDPOINT = "tours";
//    public static final String FLIGHTS_ENDPOINT = "flights";
//
//    // Firebase paths
//    public static final String FIREBASE_USERS = "users";
//    public static final String FIREBASE_TOURS = "tours";
//    public static final String FIREBASE_FLIGHTS = "flights";
//    public static final String FIREBASE_BOOKINGS = "bookings";
//}
