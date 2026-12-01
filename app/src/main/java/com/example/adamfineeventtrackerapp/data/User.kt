package com.example.adamfineeventtrackerapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// One account. Only the password hash is saved.
@Entity(tableName = "User")
data class User(
    @PrimaryKey val username: String,
    val passwordHash: String,
    val salt: String
)
