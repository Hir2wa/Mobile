package com.example.e_commerce

object UserManager {
    private val users = mutableListOf<User>()
    private var currentUser: User? = null
    private var nextUserId = 1

    init {
        // Add some demo users
        addUser(User(
            id = nextUserId++,
            firstName = "Alain",
            lastName = "Hirwa",
            email = "alainfabricehirwa@gmail.com",
            password = "password@test.com",
            phone = "+1234567890",
            gender = "Male"
        ))
        
        addUser(User(
            id = nextUserId++,
            firstName = "Demo",
            lastName = "User",
            email = "demo@example.com",
            password = "demo123",
            phone = "+0987654321",
            gender = "Female"
        ))
    }

    fun addUser(user: User): Boolean {
        // Check if email already exists
        if (users.any { it.email == user.email }) {
            return false
        }
        users.add(user)
        return true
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
