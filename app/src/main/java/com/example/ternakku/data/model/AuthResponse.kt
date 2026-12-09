
package com.example.ternakku.data.model

import com.google.gson.annotations.SerializedName

data class UserData(
    @SerializedName("id")
    val id: Int,

    @SerializedName("username")
    val username: String,

    @SerializedName("email")
    val email: String? = null
)

data class AuthResponse(
    @SerializedName("message")
    val message: String,

    @SerializedName("token")
    val token: String? = null,

    @SerializedName("user")
    val user: UserData? = null,

    @SerializedName("data")
    val data: UserData? = null
)
