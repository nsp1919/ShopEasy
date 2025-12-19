package com.shopeasy.data.repository

import com.shopeasy.data.local.dao.UserDao
import com.shopeasy.data.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val userDao: UserDao
) {
    private val _currentUser = MutableStateFlow<UserEntity?>(null)
    val currentUser: StateFlow<UserEntity?> = _currentUser
    
    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn
    
    // Admin credentials
    private val ADMIN_EMAIL = "admin@shopeasy.com"
    private val ADMIN_PASSWORD = "admin123"
    
    // Mock OTP for testing
    private val MOCK_OTP = "123456"
    
    suspend fun login(email: String, password: String): Result<UserEntity> {
        // Check if admin login
        if (email == ADMIN_EMAIL && password == ADMIN_PASSWORD) {
            val adminUser = UserEntity(
                id = "admin",
                name = "Admin",
                email = ADMIN_EMAIL,
                password = ADMIN_PASSWORD,
                isAdmin = true,
                isVerified = true
            )
            _currentUser.value = adminUser
            _isLoggedIn.value = true
            return Result.success(adminUser)
        }
        
        // Regular user login
        val user = userDao.getUserByEmail(email)
        return if (user != null && user.password == password) {
            _currentUser.value = user
            _isLoggedIn.value = true
            Result.success(user)
        } else {
            Result.failure(Exception("Invalid email or password"))
        }
    }
    
    suspend fun signup(name: String, email: String, phone: String, password: String): Result<UserEntity> {
        // Check if email already exists
        val existingUser = userDao.getUserByEmail(email)
        if (existingUser != null) {
            return Result.failure(Exception("Email already registered"))
        }
        
        val newUser = UserEntity(
            id = UUID.randomUUID().toString(),
            name = name,
            email = email,
            phone = phone,
            password = password,
            isVerified = false
        )
        
        userDao.insertUser(newUser)
        return Result.success(newUser)
    }
    
    fun verifyOtp(otp: String): Boolean {
        return otp == MOCK_OTP
    }
    
    suspend fun markUserVerified(userId: String) {
        val user = userDao.getUserById(userId)
        if (user != null) {
            val verifiedUser = user.copy(isVerified = true)
            userDao.updateUser(verifiedUser)
            _currentUser.value = verifiedUser
            _isLoggedIn.value = true
        }
    }
    
    fun logout() {
        _currentUser.value = null
        _isLoggedIn.value = false
    }
    
    fun isAdmin(): Boolean {
        return _currentUser.value?.isAdmin == true
    }
    
    fun requiresAuth(): Boolean {
        return _currentUser.value == null || !_isLoggedIn.value
    }
}
