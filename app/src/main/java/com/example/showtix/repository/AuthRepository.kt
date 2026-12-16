package com.example.showtix.repository

import com.example.showtix.data.model.LoginRequest
import com.example.showtix.data.model.LoginResponse
import com.example.showtix.data.model.MessageResponse
import com.example.showtix.data.model.RefreshTokenRequest
import com.example.showtix.data.model.RefreshTokenResponse
import com.example.showtix.data.model.RegisterRequest
import com.example.showtix.data.model.RegisterResponse
import com.example.showtix.data.remote.RetrofitClient
import retrofit2.Response

class AuthRepository {

    private val api = RetrofitClient.instance

    suspend fun register(request: RegisterRequest): Response<RegisterResponse> =
        api.register(request)

    suspend fun login(request: LoginRequest): Response<LoginResponse> =
        api.login(request)

    suspend fun refreshToken(request: RefreshTokenRequest): Response<RefreshTokenResponse> =
        api.refreshToken(request)

    suspend fun logout(): Response<MessageResponse> =
        api.logout()
}