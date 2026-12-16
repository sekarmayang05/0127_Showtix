package com.example.showtix.ui.auth

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.showtix.R
import com.example.showtix.data.local.TokenManager
import com.example.showtix.data.model.LoginRequest
import com.example.showtix.data.model.RegisterRequest
import com.example.showtix.repository.AuthRepository
import kotlinx.coroutines.launch
import org.json.JSONObject

class AuthViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = AuthRepository()
    private val tokenManager = TokenManager(application)

    // Isian form
    var nama by mutableStateOf("")
    var email by mutableStateOf("")
    var password by mutableStateOf("")
    var noTelp by mutableStateOf("")

    // Status proses
    var sedangMemuat by mutableStateOf(false)
        private set
    var pesanError by mutableStateOf<String?>(null)
        private set
    var loginBerhasil by mutableStateOf(false)
        private set
    var registerBerhasil by mutableStateOf(false)
        private set
    var roleUser by mutableStateOf<String?>(null)
        private set

    private fun teks(id: Int): String = getApplication<Application>().getString(id)

    private fun emailValid(email: String): Boolean =
        email.length >= 3 && Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$").matches(email)

    fun login() {
        pesanError = null

        if (email.isBlank() || password.isBlank()) {
            pesanError = teks(R.string.error_field_kosong)
            return
        }
        if (!emailValid(email)) {
            pesanError = teks(R.string.error_email_salah)
            return
        }
        if (password.length < 8) {
            pesanError = teks(R.string.error_password_pendek)
            return
        }

        viewModelScope.launch {
            sedangMemuat = true
            try {
                val response = repository.login(LoginRequest(email.trim(), password))
                if (response.isSuccessful && response.body() != null) {
                    val data = response.body()!!
                    tokenManager.saveSession(
                        accessToken = data.accessToken,
                        refreshToken = data.refreshToken,
                        id = data.user.id,
                        nama = data.user.nama,
                        email = data.user.email,
                        role = data.user.role
                    )
                    roleUser = data.user.role
                    loginBerhasil = true
                } else {
                    pesanError = bacaPesanError(response.errorBody()?.string())
                }
            } catch (e: Exception) {
                pesanError = teks(R.string.error_umum)
            }
            sedangMemuat = false
        }
    }

    fun register() {
        pesanError = null

        if (nama.isBlank() || email.isBlank() || password.isBlank() || noTelp.isBlank()) {
            pesanError = teks(R.string.error_field_kosong)
            return
        }
        if (!Regex("^[A-Za-z\\s]+$").matches(nama)) {
            pesanError = teks(R.string.error_nama_simbol)
            return
        }
        if (!emailValid(email)) {
            pesanError = teks(R.string.error_email_salah)
            return
        }
        if (password.length < 8) {
            pesanError = teks(R.string.error_password_pendek)
            return
        }
        if (!Regex("^[0-9]{10,}$").matches(noTelp)) {
            pesanError = teks(R.string.error_no_telp_salah)
            return
        }

        viewModelScope.launch {
            sedangMemuat = true
            try {
                val response = repository.register(
                    RegisterRequest(nama.trim(), email.trim(), password, noTelp.trim())
                )
                if (response.isSuccessful) {
                    registerBerhasil = true
                } else {
                    pesanError = bacaPesanError(response.errorBody()?.string())
                }
            } catch (e: Exception) {
                pesanError = teks(R.string.error_umum)
            }
            sedangMemuat = false
        }
    }

    // Membaca pesan error dari backend, contoh: {"message":"Email sudah terdaftar"}
    private fun bacaPesanError(errorBody: String?): String = try {
        JSONObject(errorBody ?: "").getString("message")
    } catch (e: Exception) {
        teks(R.string.error_umum)
    }

    fun bersihkanStatus() {
        pesanError = null
        loginBerhasil = false
        registerBerhasil = false
    }

    fun kosongkanForm() {
        nama = ""
        email = ""
        password = ""
        noTelp = ""
    }
}