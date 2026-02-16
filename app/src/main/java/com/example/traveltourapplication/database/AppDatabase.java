package com.example.traveltourapplication.database;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import android.content.Context;

import com.example.traveltourapplication.entity.Booking;
import com.example.traveltourapplication.entity.Flight;
import com.example.traveltourapplication.entity.Message;
import com.example.traveltourapplication.entity.Tour;
import com.example.traveltourapplication.entity.User;

@Database(entities = {Tour.class, Flight.class, User.class, Booking.class, Message.class},
        version = 2, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    public abstract TourDao tourDao();
    public abstract FlightDao flightDao();
    public abstract UserDao userDao();
    public abstract BookingDao bookingDao();
    public abstract MessageDao messageDao();

    // Migration from version 1 to 2
    static final Migration MIGRATION_1_2 = new Migration(1, 2) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            database.execSQL("CREATE TABLE IF NOT EXISTS `messages` (`messageId` TEXT NOT NULL, `senderId` TEXT, `receiverId` TEXT, `text` TEXT, `timestamp` INTEGER NOT NULL, `isRead` INTEGER NOT NULL, `isSent` INTEGER NOT NULL, `messageType` TEXT, `bookingId` TEXT, PRIMARY KEY(`messageId`))");
        }
    };

    // UNCOMMENT THIS PART - Add the getInstance() method:
    private static volatile AppDatabase INSTANCE;

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "travel_tour.db")
                            .addMigrations(MIGRATION_1_2)  // Add this if using migrations
                            .fallbackToDestructiveMigration()  // Optional: destroys and recreates on version mismatch
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}