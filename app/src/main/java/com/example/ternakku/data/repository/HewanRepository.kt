
package com.example.ternakku.data.repository

import android.content.Context
import com.example.ternakku.data.model.Hewan
import com.example.ternakku.data.model.HewanRequest
import com.example.ternakku.data.remote.RetrofitClient
import org.json.JSONObject

class HewanRepository(context: Context) {

    private val api = RetrofitClient.apiService

    private val preferences = context.getSharedPreferences(
        "ternakku_preferences",
        Context.MODE_PRIVATE
    )

    private fun getAuthToken(): String {
        val token = preferences.getString("jwt_token", null)

        if (token.isNullOrBlank()) {
            throw Exception("Silakan login terlebih dahulu")
        }

        return "Bearer $token"
    }

    suspend fun getAllHewan(): Result<List<Hewan>> {
        return try {
            val response = api.getAllHewan(getAuthToken())

            if (response.isSuccessful) {
                val body = response.body()

                if (body != null && body.success) {
                    Result.success(body.data)
                } else {
                    Result.failure(
                        Exception(body?.message ?: "Gagal mengambil data hewan")
                    )
                }
            } else {
                Result.failure(
                    Exception(parseError(response.errorBody()?.string()))
                )
            }
        } catch (e: Exception) {
            Result.failure(
                Exception(e.message ?: "Terjadi kesalahan")
            )
        }
    }

    suspend fun getHewanById(id: Int): Result<Hewan> {
        return try {
            val response = api.getHewanById(
                getAuthToken(),
                id
            )

            if (response.isSuccessful) {
                val body = response.body()

                if (body != null && body.success && body.data != null) {
                    Result.success(body.data)
                } else {
                    Result.failure(
                        Exception(body?.message ?: "Data hewan tidak ditemukan")
                    )
                }
            } else {
                Result.failure(
                    Exception(parseError(response.errorBody()?.string()))
                )
            }
        } catch (e: Exception) {
            Result.failure(
                Exception(e.message ?: "Terjadi kesalahan")
            )
        }
    }

    suspend fun createHewan(
        request: HewanRequest
    ): Result<Hewan> {
        return try {
            val response = api.createHewan(
                getAuthToken(),
                request
            )

            if (response.isSuccessful) {
                val body = response.body()

                if (body != null && body.success && body.data != null) {
                    Result.success(body.data)
                } else {
                    Result.failure(
                        Exception(body?.message ?: "Gagal menambahkan hewan")
                    )
                }
            } else {
                Result.failure(
                    Exception(parseError(response.errorBody()?.string()))
                )
            }
        } catch (e: Exception) {
            Result.failure(
                Exception(e.message ?: "Terjadi kesalahan")
            )
        }
    }

    suspend fun updateHewan(
        id: Int,
        request: HewanRequest
    ): Result<Hewan> {
        return try {
            val response = api.updateHewan(
                getAuthToken(),
                id,
                request
            )

            if (response.isSuccessful) {
                val body = response.body()

                if (body != null && body.success && body.data != null) {
                    Result.success(body.data)
                } else {
                    Result.failure(
                        Exception(body?.message ?: "Gagal memperbarui hewan")
                    )
                }
            } else {
                Result.failure(
                    Exception(parseError(response.errorBody()?.string()))
                )
            }
        } catch (e: Exception) {
            Result.failure(
                Exception(e.message ?: "Terjadi kesalahan")
            )
        }
    }

    suspend fun deleteHewan(id: Int): Result<String> {
        return try {
            val response = api.deleteHewan(
                getAuthToken(),
                id
            )

            if (response.isSuccessful) {
                val body = response.body()

                if (body != null && body.success) {
                    Result.success(body.message)
                } else {
                    Result.failure(
                        Exception(body?.message ?: "Gagal menghapus hewan")
                    )
                }
            } else {
                Result.failure(
                    Exception(parseError(response.errorBody()?.string()))
                )
            }
        } catch (e: Exception) {
            Result.failure(
                Exception(e.message ?: "Terjadi kesalahan")
            )
        }
    }

    private fun parseError(errorBody: String?): String {
        return try {
            JSONObject(errorBody ?: "{}")
                .optString("message", "Terjadi kesalahan pada server")
        } catch (e: Exception) {
            "Terjadi kesalahan pada server"
        }
    }
}
