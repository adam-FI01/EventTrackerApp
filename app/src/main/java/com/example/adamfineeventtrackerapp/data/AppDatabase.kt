package com.example.adamfineeventtrackerapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// The app's database (version 4)
@Database(entities = [User::class, Event::class], version = 4)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun eventDao(): EventDao

    companion object {
        const val NAME = "event_tracker.db"

        // Upgrades from version 3 if needed
        fun create(context: Context): AppDatabase =
            Room.databaseBuilder(context, AppDatabase::class.java, NAME)
                .addMigrations(MIGRATION_3_4)
                .build()
    }
}
