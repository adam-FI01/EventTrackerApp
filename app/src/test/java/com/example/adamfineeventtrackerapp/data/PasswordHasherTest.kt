package com.example.adamfineeventtrackerapp.data

import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PasswordHasherTest {

    private val salt = PasswordHasher.newSalt()

    @Test
    fun hash_isNotThePassword() {
        assertNotEquals("secret123", PasswordHasher.hash("secret123", salt))
    }

    @Test
    fun matches_acceptsRightPassword() {
        val hash = PasswordHasher.hash("secret123", salt)
        assertTrue(PasswordHasher.matches("secret123", salt, hash))
    }

    @Test
    fun matches_rejectsWrongPassword() {
        val hash = PasswordHasher.hash("secret123", salt)
        assertFalse(PasswordHasher.matches("Secret123", salt, hash))
    }

    @Test
    fun samePassword_getsDifferentHashWithNewSalt() {
        val otherSalt = PasswordHasher.newSalt()
        assertNotEquals(salt, otherSalt)
        assertNotEquals(PasswordHasher.hash("secret123", salt), PasswordHasher.hash("secret123", otherSalt))
    }
}
