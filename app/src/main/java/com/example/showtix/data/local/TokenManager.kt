package com.example.showtix.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

val Context.dataStore by preferencesDataStore(name = "showtix_prefs")

class TokenManager(private val context: Context) {

    companion object {
        val ACCESS_TOKEN = stringPreferencesKey("access_token")
        val REFRESH_TOKEN = stringPreferencesKey("refresh_token")
        val USER_ID = intPreferencesKey("user_id")
        val USER_NAMA = stringPreferencesKey("user_nama")
        val USER_EMAIL = stringPreferencesKey("user_email")
        val USER_ROLE = stringPreferencesKey("user_role")
    }

    suspend fun saveSession(
        accessToken: String,
        refreshToken: String,
        id: Int,
        nama: String,
        email: String,
        role: String
    ) {
        context.dataStore.edit { prefs ->
            prefs[ACCESS_TOKEN] = accessToken
            prefs[REFRESH_TOKEN] = refreshToken
            prefs[USER_ID] = id
            prefs[USER_NAMA] = nama
            prefs[USER_EMAIL] = email
            prefs[USER_ROLE] = role
        }
    }

    suspend fun getAccessToken(): String? = context.dataStore.data.first()[ACCESS_TOKEN]

    suspend fun getRefreshToken(): String? = context.dataStore.data.first()[REFRESH_TOKEN]

    suspend fun getUserNama(): String? = context.dataStore.data.first()[USER_NAMA]

    suspend fun getUserEmail(): String? = context.dataStore.data.first()[USER_EMAIL]

    suspend fun getUserRole(): String? = context.dataStore.data.first()[USER_ROLE]

    suspend fun isLoggedIn(): Boolean = getAccessToken() != null

    suspend fun clearSession() {
        context.dataStore.edit { it.clear() }
    }
}