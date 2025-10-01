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
    public fun getId(): Int {
        return id
    }
    
    public fun getFirstName(): String {
        return firstName
    }
    
    public fun getLastName(): String {
        return lastName
    }
    
    public fun getEmail(): String {
        return email
    }
    
    public fun getPassword(): String {
        return password
    }
    
    public fun getPhone(): String {
        return phone
    }
    
    public fun getGender(): String {
        return gender
    }
    
    // Setter methods
    public fun setId(id: Int) {
        this.id = id
    }
    
    public fun setFirstName(firstName: String) {
        this.firstName = firstName
    }
    
    public fun setLastName(lastName: String) {
        this.lastName = lastName
    }
    
    public fun setEmail(email: String) {
        this.email = email
    }
    
    public fun setPassword(password: String) {
        this.password = password
    }
    
    public fun setPhone(phone: String) {
        this.phone = phone
    }
    
    public fun setGender(gender: String) {
        this.gender = gender
    }
    
    // Utility methods
    public fun setUserData(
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
    
    public fun getFullName(): String {
        return "$firstName $lastName"
    }
    
    public fun isValidEmail(): Boolean {
        return email.contains("@") && email.contains(".")
    }
    
    public fun isValidPassword(): Boolean {
        return password.length >= 6
    }
    
    public fun updateProfile(newFirstName: String, newLastName: String, newPhone: String) {
        this.firstName = newFirstName
        this.lastName = newLastName
        this.phone = newPhone
    }
    
    public fun changePassword(newPassword: String) {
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
