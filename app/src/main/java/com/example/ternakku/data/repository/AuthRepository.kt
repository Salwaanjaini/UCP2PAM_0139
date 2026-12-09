
package com.example.ternakku.data.repository

import android.content.Context
import android.util.Log
import com.example.ternakku.data.model.AuthResponse
import com.example.ternakku.data.model.LoginRequest
import com.example.ternakku.data.model.RegisterRequest
import com.example.ternakku.data.remote.RetrofitClient
import org.json.JSONObject

class AuthRepository(context: Context) {

    private val api = RetrofitClient.apiService

    private val preferences = context.getSharedPreferences(
        "ternakku_preferences",
        Context.MODE_PRIVATE
    )

    // LOGIN
    suspend fun login(
        email: String,
        password: String
    ): Result<AuthResponse> {

        return try {
            val response = api.login(
                LoginRequest(email.trim(), password)
            )

            if (response.isSuccessful) {
                val body = response.body()
                    ?: return Result.failure(
                        Exception("Respons login kosong")
                    )

                val token = body.token

                if (token.isNullOrBlank()) {
                    return Result.failure(
                        Exception("Token JWT tidak ditemukan")
                    )
                }

                // Simpan token dan identitas pengguna
                preferences.edit()
                    .putString("jwt_token", token)
                    .putString("username", body.user?.username)
                    .putString(
                        "user_id",
                        body.user?.id?.toString()
                    )
                    .apply()

                Log.d(
                    "TERNakku_AUTH",
                    "Login berhasil, JWT tersimpan"
                )

                Result.success(body)

            } else {
                Result.failure(
                    Exception(
                        parseError(
                            response.errorBody()?.string(),
                            "Login gagal"
                        )
                    )
                )
            }

        } catch (e: Exception) {
            Log.e("TERNakku_AUTH", "Login error", e)

            Result.failure(
                Exception(
                    e.message ?: "Tidak dapat terhubung ke server"
                )
            )
        }
    }

    // REGISTER
    suspend fun register(
        username: String,
        email: String,
        password: String
    ): Result<AuthResponse> {

        return try {
            val response = api.register(
                RegisterRequest(
                    username.trim(),
                    email.trim(),
                    password
                )
            )

            if (response.isSuccessful) {
                val body = response.body()

                if (body != null) {
                    Result.success(body)
                } else {
                    Result.failure(
                        Exception("Respons register kosong")
                    )
                }

            } else {
                Result.failure(
                    Exception(
                        parseError(
                            response.errorBody()?.string(),
                            "Registrasi gagal"
                        )
                    )
                )
            }

        } catch (e: Exception) {
            Log.e("TERNakku_AUTH", "Register error", e)

            Result.failure(
                Exception(
                    e.message ?: "Tidak dapat terhubung ke server"
                )
            )
        }
    }

    // AMBIL JWT
    fun getToken(): String? {
        return preferences.getString("jwt_token", null)
    }

    // AMBIL USERNAME
    fun getUsername(): String {
        return preferences.getString("username", "") ?: ""
    }

    // AMBIL USER ID
    fun getUserId(): String? {
        return preferences.getString("user_id", null)
    }

    // CEK STATUS LOGIN
    fun isLoggedIn(): Boolean {
        return !getToken().isNullOrBlank()
    }

    // LOGOUT
    fun logout() {
        preferences.edit().clear().apply()
    }

    // PARSE ERROR
    private fun parseError(
        errorBody: String?,
        defaultMessage: String
    ): String {
        return try {
            JSONObject(errorBody ?: "{}")
                .optString("message", defaultMessage)
        } catch (e: Exception) {
            defaultMessage
        }
    }
}
