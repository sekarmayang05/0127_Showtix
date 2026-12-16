package com.example.showtix.data.model

data class Event(
    val id: Int,
    val kategori_id: Int,
    val nama_event: String,
    val deskripsi: String? = null,
    val lokasi: String? = null,
    val poster: String? = null,
    val tanggal_event: String,
    val jam: String,
    val tanggal_tutup: String,
    val info_rekening: String? = null,
    val nama_kategori: String? = null,
    val favorit_id: Int? = null
)
