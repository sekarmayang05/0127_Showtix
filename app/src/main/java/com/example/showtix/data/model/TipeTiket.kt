package com.example.showtix.data.model

data class TipeTiket(
    val id: Int,
    val event_id: Int,
    val nama_tipe: String,
    val harga: Double,
    val kuota_total: Int,
    val tiket_terjual: Int
) {
    val sisaKuota: Int
        get() = kuota_total - tiket_terjual
}
