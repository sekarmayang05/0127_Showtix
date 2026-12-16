package com.example.showtix.data.model

data class RegisterRequest(
    val nama: String,
    val email: String,
    val password: String,
    val no_telp: String
)

data class RegisterResponse(
    val message: String,
    val user: User
)

data class LoginRequest(
    val email: String,
    val password: String
)

data class LoginResponse(
    val message: String,
    val accessToken: String,
    val refreshToken: String,
    val user: User
)

data class RefreshTokenRequest(
    val refreshToken: String
)

data class RefreshTokenResponse(
    val accessToken: String
)

data class MessageResponse(
    val message: String
)