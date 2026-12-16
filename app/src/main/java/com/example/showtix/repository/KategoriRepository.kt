package com.example.showtix.repository

import com.example.showtix.data.model.Kategori
import com.example.showtix.data.model.KategoriRequest
import com.example.showtix.data.model.KategoriResponse
import com.example.showtix.data.model.MessageResponse
import com.example.showtix.data.remote.RetrofitClient
import retrofit2.Response

class KategoriRepository {

    private val api = RetrofitClient.instance

    suspend fun getAllKategori(): Response<List<Kategori>> = api.getAllKategori()

    suspend fun cariKategori(q: String): Response<List<Kategori>> = api.cariKategori(q)

    suspend fun tambahKategori(nama: String): Response<KategoriResponse> =
        api.tambahKategori(KategoriRequest(nama))

    suspend fun ubahKategori(id: Int, nama: String): Response<KategoriResponse> =
        api.ubahKategori(id, KategoriRequest(nama))

    suspend fun hapusKategori(id: Int): Response<MessageResponse> = api.hapusKategori(id)
}