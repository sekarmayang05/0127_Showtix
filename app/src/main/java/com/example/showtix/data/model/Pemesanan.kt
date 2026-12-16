package com.example.showtix.data.model

data class Pemesanan(
    val id: Int,
    val user_id: Int,
    val tipe_tiket_id: Int,
    val kode_pesanan: String,
    val nama_pemesan: String,
    val email: String,
    val no_telp: String? = null,
    val jumlah: Int,
    val total_harga: Double,
    val metode_bayar: String,
    val bukti_bayar: String? = null,
    val status: String,
    val catatan_admin: String? = null,
    val tanggal_pesan: String? = null
)
