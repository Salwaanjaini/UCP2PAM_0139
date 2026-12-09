
package com.example.ternakku.data.model

data class HewanResponse(
    val success: Boolean,
    val message: String,
    val data: Hewan? = null
)

data class HewanListResponse(
    val success: Boolean,
    val message: String,
    val data: List<Hewan> = emptyList()
)
