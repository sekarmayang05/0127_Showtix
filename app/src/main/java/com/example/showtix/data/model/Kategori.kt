package com.example.showtix.data.model

data class Kategori(
    val id: Int,
    val nama_kategori: String
)

data class KategoriRequest(
    val nama_kategori: String
)

data class KategoriResponse(
    val message: String,
    val kategori: Kategori
)