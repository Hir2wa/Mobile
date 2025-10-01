package com.example.e_commerce.model

class User {
    private var id: Int = 0
    private var firstName: String = ""
    private var lastName: String = ""
    private var email: String = ""
    private var password: String = ""
    private var phone: String = ""
    private var gender: String = ""
    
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
    
    // Getter methods
    fun getId(): Int {
        return id
    }
    
    fun getFirstName(): String {
        return firstName
    }
    
    fun getLastName(): String {
        return lastName
    }
    
    fun getEmail(): String {
        return email
    }
    
    fun getPassword(): String {
        return password
    }
    
    fun getPhone(): String {
        return phone
    }
    
    fun getGender(): String {
        return gender
    }
    
    // Setter methods
    fun setId(id: Int) {
        this.id = id
    }
    
    fun setFirstName(firstName: String) {
        this.firstName = firstName
    }
    
    fun setLastName(lastName: String) {
        this.lastName = lastName
    }
    
    fun setEmail(email: String) {
        this.email = email
    }
    
    fun setPassword(password: String) {
        this.password = password
    }
    
    fun setPhone(phone: String) {
        this.phone = phone
    }
    
    fun setGender(gender: String) {
        this.gender = gender
    }
    
    // Utility methods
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
        
        other as User
        return id == other.id && email == other.email
    }
    
    override fun hashCode(): Int {
        var result = id
        result = 31 * result + email.hashCode()
        return result
    }
}
