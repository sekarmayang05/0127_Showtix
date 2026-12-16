package com.example.showtix.data.remote

import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(private val ambilToken: () -> String?) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val token = ambilToken()
        val request = if (token.isNullOrEmpty()) {
            chain.request()
        } else {
            chain.request().newBuilder()
                .addHeader("Authorization", "Bearer $token")
                .build()
        }
        return chain.proceed(request)
    }
}