package com.example.adamfineeventtrackerapp.data

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class EventOwnershipTest {

    private lateinit var db: AppDatabase
    private lateinit var repository: EventRepository

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
        repository = EventRepository(db.eventDao())
        runBlocking {
            db.userDao().insert(User("adam", "hash", "salt"))
            db.userDao().insert(User("sam", "hash", "salt"))
        }
    }

    @After
    fun tearDown() {
        db.close()
    }

    private fun names() = repository.search("", upcoming = true).map { it.event.eventName }

    @Test
    fun usersOnlySeeTheirOwnEvents() = runBlocking {
        repository.addEvent("adam", "Dentist", "12/02/2099", "14:30", "Main Street")
        repository.addEvent("sam", "Gym", "12/03/2099", "08:00", "Downtown")

        repository.loadEvents("adam")
        assertEquals(listOf("Dentist"), names())

        repository.loadEvents("sam")
        assertEquals(listOf("Gym"), names())
    }

    @Test
    fun firstUserToLogInGetsOldEvents() = runBlocking {
        db.eventDao().insert(Event(eventName = "Old Event", eventDate = "12/02/2099", eventTime = "10:00", eventLocation = ""))

        repository.loadEvents("adam")
        assertEquals(listOf("Old Event"), names())

        repository.loadEvents("sam")
        assertTrue(names().isEmpty())
    }

    @Test
    fun deletingUserDeletesTheirEvents() = runBlocking {
        repository.addEvent("adam", "Dentist", "12/02/2099", "14:30", "Main Street")
        db.openHelper.writableDatabase.execSQL("DELETE FROM User WHERE username = 'adam'")

        assertTrue(db.eventDao().getForUser("adam").isEmpty())
    }
}
