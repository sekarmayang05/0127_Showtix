package com.example.showtix.data.remote

import com.example.showtix.data.model.LoginRequest
import com.example.showtix.data.model.LoginResponse
import com.example.showtix.data.model.MessageResponse
import com.example.showtix.data.model.RefreshTokenRequest
import com.example.showtix.data.model.RefreshTokenResponse
import com.example.showtix.data.model.RegisterRequest
import com.example.showtix.data.model.RegisterResponse
import com.example.showtix.data.model.Kategori
import com.example.showtix.data.model.KategoriRequest
import com.example.showtix.data.model.KategoriResponse
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<RegisterResponse>

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @POST("auth/refresh-token")
    suspend fun refreshToken(@Body request: RefreshTokenRequest): Response<RefreshTokenResponse>

    @POST("auth/logout")
    suspend fun logout(): Response<MessageResponse>

    // ---------- Kategori ----------

    @GET("kategori")
    suspend fun getAllKategori(): Response<List<Kategori>>

    @GET("kategori/search")
    suspend fun cariKategori(@Query("q") q: String): Response<List<Kategori>>

    @POST("kategori")
    suspend fun tambahKategori(@Body request: KategoriRequest): Response<KategoriResponse>

    @PUT("kategori/{id}")
    suspend fun ubahKategori(
        @Path("id") id: Int,
        @Body request: KategoriRequest
    ): Response<KategoriResponse>

    @DELETE("kategori/{id}")
    suspend fun hapusKategori(@Path("id") id: Int): Response<MessageResponse>
}