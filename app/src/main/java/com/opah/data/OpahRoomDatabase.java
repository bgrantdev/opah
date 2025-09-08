package com.opah.data;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.opah.data.dao.SiteDao;
import com.opah.data.dao.WeatherDao;
import com.opah.data.entities.Site;
import com.opah.data.entities.Weather;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import androidx.annotation.NonNull;

@Database(entities = {Site.class, Weather.class}, version = 2, exportSchema = false)
public abstract class OpahRoomDatabase extends RoomDatabase {

    public abstract SiteDao siteDao();
    public abstract WeatherDao weatherDao();

    private static volatile OpahRoomDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    public static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    // Migration from version 1 to 2 (if needed for existing data)
    static final Migration MIGRATION_1_2 = new Migration(1, 2) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            // Migration logic here if needed
            // Since we're replacing the existing SQLite setup, this may not be needed
            // unless there's existing data to preserve
        }
    };

    private static RoomDatabase.Callback roomDatabaseCallback = new RoomDatabase.Callback() {
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);
            // Ensure database is properly initialized with modern SQLite settings
            databaseWriteExecutor.execute(() -> {
                // Database created, can perform any setup operations here
            });
        }
    };

    public static OpahRoomDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (OpahRoomDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            OpahRoomDatabase.class, "opah.db")
                            .addMigrations(MIGRATION_1_2)
                            .fallbackToDestructiveMigration()
                            .addCallback(roomDatabaseCallback)
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}