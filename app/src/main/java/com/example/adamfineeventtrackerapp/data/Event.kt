package com.example.adamfineeventtrackerapp.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

// One event
@Entity(
    tableName = "Event",
    foreignKeys = [
        ForeignKey(
            entity = User::class,
            parentColumns = ["username"],
            childColumns = ["username"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("username")]
)
data class Event(
    @PrimaryKey(autoGenerate = true) val eventId: Int = 0,
    val eventName: String,
    val eventDate: String,
    val eventTime: String,
    val eventLocation: String,
    val username: String? = null // owner, null for old events
)
