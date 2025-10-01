package com.example.e_commerce.model

class User {
    var id: Int = 0
    var firstName: String = ""
    var lastName: String = ""
    var email: String = ""
    var password: String = ""
    var phone: String = ""
    var gender: String = ""
    
    constructor()
    
    constructor(
        id: Int,
        firstName: String,
        lastName: String,
        email: String,
        password: String,
        phone: String,
        gender: String
    ) {
        this.id = id
        this.firstName = firstName
        this.lastName = lastName
        this.email = email
        this.password = password
        this.phone = phone
        this.gender = gender
    }
    
    fun setUserData(
        id: Int,
        firstName: String,
        lastName: String,
        email: String,
        password: String,
        phone: String,
        gender: String
    ) {
        this.id = id
        this.firstName = firstName
        this.lastName = lastName
        this.email = email
        this.password = password
        this.phone = phone
        this.gender = gender
    }
    
    fun getFullName(): String {
        return "$firstName $lastName"
    }
    
    fun isValidEmail(): Boolean {
        return email.contains("@") && email.contains(".")
    }
    
    fun isValidPassword(): Boolean {
        return password.length >= 6
    }
    
    fun updateProfile(newFirstName: String, newLastName: String, newPhone: String) {
        this.firstName = newFirstName
        this.lastName = newLastName
        this.phone = newPhone
    }
    
    fun changePassword(newPassword: String) {
        this.password = newPassword
    }
    
    override fun toString(): String {
        return "User{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", gender='" + gender + '\'' +
                '}'
    }
    
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || javaClass != other.javaClass) return false
        
        val user = other as User
        return id == user.id && email == user.email
    }
    
    override fun hashCode(): Int {
        var result = id
        result = 31 * result + email.hashCode()
        return result
    }
}
