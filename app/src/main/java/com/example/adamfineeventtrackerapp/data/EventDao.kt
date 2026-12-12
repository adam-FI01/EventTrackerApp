package com.example.adamfineeventtrackerapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface EventDao {

    @Query("SELECT * FROM Event WHERE username = :username")
    suspend fun getForUser(username: String): List<Event>

    // Gives old events to this user
    @Query("UPDATE Event SET username = :username WHERE username IS NULL")
    suspend fun claimOldEvents(username: String)

    // -1 if it didn't save
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(event: Event): Long

    @Update
    suspend fun update(event: Event)

    @Query("DELETE FROM Event WHERE eventId = :id")
    suspend fun delete(id: Int)
}
