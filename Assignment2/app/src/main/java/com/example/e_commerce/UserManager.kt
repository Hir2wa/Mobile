package com.example.e_commerce

import com.example.e_commerce.model.User

object UserManager {
    private val users = mutableListOf<User>()
    private var currentUser: User? = null
    private var nextUserId = 1

    init {
    }

    fun addUser(user: User): Boolean {
        if (users.any { it.email == user.email }) {
            return false
        }
        users.add(user)
        return true
    }
    
    fun createUser(
        firstName: String,
        lastName: String,
        email: String,
        password: String,
        phone: String,
        gender: String
    ): User {
        val user = User()
        user.setUserData(
            id = getNextUserId(),
            firstName = firstName,
            lastName = lastName,
            email = email,
            password = password,
            phone = phone,
            gender = gender
        )
        return user
    }

    fun authenticateUser(email: String, password: String): User? {
        val user = users.find { it.email == email && it.password == password }
        if (user != null) {
            currentUser = user
        }
        return user
    }

    fun getCurrentUser(): User? = currentUser

    fun logout() {
        currentUser = null
    }

    fun getAllUsers(): List<User> = users.toList()

    fun getUserByEmail(email: String): User? = users.find { it.email == email }

    fun updateUser(updatedUser: User): Boolean {
        val index = users.indexOfFirst { it.id == updatedUser.id }
        if (index != -1) {
            users[index] = updatedUser
            if (currentUser?.id == updatedUser.id) {
                currentUser = updatedUser
            }
            return true
        }
        return false
    }

    fun deleteUser(userId: Int): Boolean {
        val user = users.find { it.id == userId }
        if (user != null) {
            users.remove(user)
            if (currentUser?.id == userId) {
                currentUser = null
            }
            return true
        }
        return false
    }

    fun getNextUserId(): Int = nextUserId++
}
