package com.example.adamfineeventtrackerapp.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

// Handles login and sign up
class AuthRepository(private val userDao: UserDao) {

    enum class RegisterResult { SUCCESS, MISSING_FIELDS, USER_EXISTS, FAILED }

    // True if the login is correct
    suspend fun login(username: String, password: String): Boolean {
        val user = userDao.find(username) ?: return false
        return withContext(Dispatchers.Default) {
            PasswordHasher.matches(password, user.salt, user.passwordHash)
        }
    }

    // Makes a new account
    suspend fun register(username: String, password: String): RegisterResult {
        if (username.isBlank() || password.isBlank()) return RegisterResult.MISSING_FIELDS
        if (userExists(username)) return RegisterResult.USER_EXISTS

        val salt = PasswordHasher.newSalt()
        val hash = withContext(Dispatchers.Default) { PasswordHasher.hash(password, salt) }
        val result = userDao.insert(User(username, hash, salt))
        return if (result != -1L) RegisterResult.SUCCESS else RegisterResult.FAILED
    }

    suspend fun userExists(username: String): Boolean =
        userDao.find(username) != null
}
