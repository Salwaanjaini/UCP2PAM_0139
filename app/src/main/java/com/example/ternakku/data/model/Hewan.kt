
package com.example.ternakku.data.model

import com.google.gson.annotations.SerializedName

data class Hewan(
    @SerializedName("id")
    val id: Int,

    @SerializedName("nama")
    val nama: String,

    @SerializedName("jenis")
    val jenis: String,

    @SerializedName("tanggal_lahir")
    val tanggalLahir: String?,

    @SerializedName("harga")
    val harga: Int,

    @SerializedName("status")
    val status: String,

    @SerializedName("createdAt")
    val createdAt: String? = null,

    @SerializedName("updatedAt")
    val updatedAt: String? = null
)
