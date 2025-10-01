package com.example.e_commerce.model

class User private constructor(
    private val _id: Int,
    private val _firstName: String,
    private val _lastName: String,
    private val _email: String,
    private val _password: String,
    private val _phone: String,
    private val _gender: String
) {
    
    val id: Int
        get() = _id
    
    val firstName: String
        get() = _firstName
    
    val lastName: String
        get() = _lastName
    
    val email: String
        get() = _email
    
    val password: String
        get() = _password
    
    val phone: String
        get() = _phone
    
    val gender: String
        get() = _gender
    
    companion object {
        fun create(
            id: Int,
            firstName: String,
            lastName: String,
            email: String,
            password: String,
            phone: String,
            gender: String
        ): User {
            return User(id, firstName, lastName, email, password, phone, gender)
        }
    }
    
    fun copy(
        id: Int = this._id,
        firstName: String = this._firstName,
        lastName: String = this._lastName,
        email: String = this._email,
        password: String = this._password,
        phone: String = this._phone,
        gender: String = this._gender
    ): User {
        return User(id, firstName, lastName, email, password, phone, gender)
    }
    
    override fun toString(): String {
        return "User(id=$id, firstName='$firstName', lastName='$lastName', email='$email', phone='$phone', gender='$gender')"
    }
    
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false
        
        other as User
        
        if (_id != other._id) return false
        if (_email != other._email) return false
        
        return true
    }
    
    override fun hashCode(): Int {
        var result = _id
        result = 31 * result + _email.hashCode()
        return result
    }
}
