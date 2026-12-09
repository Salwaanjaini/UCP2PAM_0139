
package com.example.ternakku.data.remote

import com.example.ternakku.data.model.AuthResponse
import com.example.ternakku.data.model.LoginRequest
import com.example.ternakku.data.model.RegisterRequest
import com.example.ternakku.data.model.HewanRequest
import com.example.ternakku.data.model.HewanResponse
import com.example.ternakku.data.model.HewanListResponse

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.DELETE
import retrofit2.http.Path
import retrofit2.http.Header

interface ApiService {

    // =========================
    // AUTH LOGIN & REGISTER
    // =========================

    @POST("api/v1/auth/register")
    suspend fun register(
        @Body request: RegisterRequest
    ): Response<AuthResponse>

    @POST("api/v1/auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<AuthResponse>


    // =========================
    // CRUD HEWAN
    // =========================

    @GET("api/v1/hewan")
    suspend fun getAllHewan(
        @Header("Authorization") token: String
    ): Response<HewanListResponse>


    @GET("api/v1/hewan/{id}")
    suspend fun getHewanById(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<HewanResponse>


    @POST("api/v1/hewan")
    suspend fun createHewan(
        @Header("Authorization") token: String,
        @Body request: HewanRequest
    ): Response<HewanResponse>


    @PUT("api/v1/hewan/{id}")
    suspend fun updateHewan(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body request: HewanRequest
    ): Response<HewanResponse>


    @DELETE("api/v1/hewan/{id}")
    suspend fun deleteHewan(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<HewanResponse>
}
