package com.example.adamfineeventtrackerapp.data

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MigrationTest {

    private val context = ApplicationProvider.getApplicationContext<Context>()
    private val dbName = "migration-test.db"

    @Before
    @After
    fun deleteTestDb() {
        context.deleteDatabase(dbName)
    }

    // Makes a version 3 file like the old app
    private fun createVersion3(setup: (SQLiteDatabase) -> Unit) {
        val helper = object : SQLiteOpenHelper(context, dbName, null, 3) {
            override fun onCreate(db: SQLiteDatabase) {
                db.execSQL("CREATE TABLE users (username TEXT PRIMARY KEY, password TEXT)")
                db.execSQL("CREATE TABLE events (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, date TEXT, time TEXT, location TEXT)")
            }
            override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {}
        }
        setup(helper.writableDatabase)
        helper.close()
    }

    private fun openRoom(): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, dbName)
            .addMigrations(MIGRATION_3_4)
            .build()

    private fun versionOnDisk(): Int =
        SQLiteDatabase.openDatabase(context.getDatabasePath(dbName).path, null, SQLiteDatabase.OPEN_READONLY)
            .use { it.version }

    @Test
    fun migrate3To4_copiesEverythingAndHashesPasswords() = runBlocking {
        createVersion3 { db ->
            db.execSQL("INSERT INTO users VALUES ('adam', 'secret123'), ('sam', 'pass')")
            db.execSQL("INSERT INTO events VALUES (7, 'Dentist', '12/02/2026', '14:30', 'Main Street')")
            db.execSQL("INSERT INTO events VALUES (9, 'Party', '12/05/2026', '18:00', NULL)")
        }

        val room = openRoom()
        room.eventDao().claimOldEvents("adam")
        val events = room.eventDao().getForUser("adam").sortedBy { it.eventId }
        val adam = room.userDao().find("adam")!!

        assertEquals(listOf(7, 9), events.map { it.eventId })
        assertEquals("Dentist", events[0].eventName)
        assertEquals("", events[1].eventLocation)
        assertNotEquals("secret123", adam.passwordHash)
        assertTrue(AuthRepository(room.userDao()).login("adam", "secret123"))
        assertTrue(AuthRepository(room.userDao()).login("sam", "pass"))
        assertFalse(AuthRepository(room.userDao()).login("adam", "wrong"))

        // Backup is still there
        room.openHelper.readableDatabase.query("SELECT COUNT(*) FROM users").use {
            it.moveToFirst()
            assertEquals(2, it.getInt(0))
        }
        room.close()
        assertEquals(4, versionOnDisk())
    }

    @Test
    fun failedMigration_staysOnVersion3() = runBlocking {
        createVersion3 { db ->
            db.execSQL("INSERT INTO users VALUES ('adam', 'secret123')")
            // This row can't be copied
            db.execSQL("INSERT INTO users VALUES (NULL, 'oops')")
            db.execSQL("INSERT INTO events VALUES (1, 'Dentist', '12/02/2026', '14:30', 'Main Street')")
        }

        val room = openRoom()
        try {
            room.userDao().find("adam")
            fail("Migration should have failed")
        } catch (_: MigrationFailedException) {
        }
        room.close()

        assertEquals(3, versionOnDisk())
        SQLiteDatabase.openDatabase(context.getDatabasePath(dbName).path, null, SQLiteDatabase.OPEN_READONLY).use { db ->
            db.rawQuery("SELECT password FROM users WHERE username = 'adam'", null).use {
                it.moveToFirst()
                assertEquals("secret123", it.getString(0))
            }
            db.rawQuery("SELECT name FROM sqlite_master WHERE name IN ('User', 'Event')", null).use {
                assertEquals(0, it.count)
            }
        }
    }
}
