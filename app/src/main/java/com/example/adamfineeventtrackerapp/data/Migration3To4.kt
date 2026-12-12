package com.example.adamfineeventtrackerapp.data

import android.content.ContentValues
import android.database.SQLException
import android.database.sqlite.SQLiteDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

class MigrationFailedException(message: String, cause: Throwable? = null) : IllegalStateException(message, cause)

// Upgrades version 3 to 4. If it fails, nothing changes.
// Old tables are kept as a backup.
val MIGRATION_3_4 = object : Migration(3, 4) {

    override fun migrate(db: SupportSQLiteDatabase) {
        try {
            createTables(db)
            copyUsers(db)
            copyEvents(db)
        } catch (e: SQLException) {
            throw MigrationFailedException("Could not copy data to version 4", e)
        }

        // Make sure nothing was lost
        requireSameCount(db, oldTable = "users", newTable = "User")
        requireSameCount(db, oldTable = "events", newTable = "Event")
    }

    private fun createTables(db: SupportSQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE IF NOT EXISTS `User` (`username` TEXT NOT NULL, `passwordHash` TEXT NOT NULL, " +
                "`salt` TEXT NOT NULL, PRIMARY KEY(`username`))"
        )
        db.execSQL(
            "CREATE TABLE IF NOT EXISTS `Event` (`eventId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                "`eventName` TEXT NOT NULL, `eventDate` TEXT NOT NULL, `eventTime` TEXT NOT NULL, " +
                "`eventLocation` TEXT NOT NULL, `username` TEXT, " +
                "FOREIGN KEY(`username`) REFERENCES `User`(`username`) ON UPDATE NO ACTION ON DELETE CASCADE )"
        )
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_Event_username` ON `Event` (`username`)")
    }

    // Hashes each password
    private fun copyUsers(db: SupportSQLiteDatabase) {
        db.query("SELECT username, password FROM users").use { cursor ->
            while (cursor.moveToNext()) {
                val salt = PasswordHasher.newSalt()
                val values = ContentValues().apply {
                    put("username", cursor.getString(0))
                    put("passwordHash", PasswordHasher.hash(cursor.getString(1) ?: "", salt))
                    put("salt", salt)
                }
                db.insert("User", SQLiteDatabase.CONFLICT_ABORT, values)
            }
        }
    }

    // Same ids so reminders still work. No owner yet.
    private fun copyEvents(db: SupportSQLiteDatabase) {
        db.execSQL(
            "INSERT INTO `Event` (eventId, eventName, eventDate, eventTime, eventLocation, username) " +
                "SELECT id, IFNULL(name, ''), IFNULL(date, ''), IFNULL(time, ''), IFNULL(location, ''), NULL FROM events"
        )
    }

    private fun requireSameCount(db: SupportSQLiteDatabase, oldTable: String, newTable: String) {
        val before = count(db, oldTable)
        val after = count(db, newTable)
        if (before != after) {
            throw MigrationFailedException("$oldTable had $before rows but $newTable has $after")
        }
    }

    private fun count(db: SupportSQLiteDatabase, table: String): Int =
        db.query("SELECT COUNT(*) FROM `$table`").use { cursor ->
            cursor.moveToFirst()
            cursor.getInt(0)
        }
}
