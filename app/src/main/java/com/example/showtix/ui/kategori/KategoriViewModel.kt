package com.example.showtix.ui.kategori

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.showtix.R
import com.example.showtix.data.model.Kategori
import com.example.showtix.repository.KategoriRepository
import kotlinx.coroutines.launch
import org.json.JSONObject

class KategoriViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = KategoriRepository()

    var daftarKategori by mutableStateOf<List<Kategori>>(emptyList())
        private set
    var kataKunci by mutableStateOf("")
    var sedangMemuat by mutableStateOf(false)
        private set
    var pesanError by mutableStateOf<String?>(null)
        private set
    var pesanSukses by mutableStateOf<String?>(null)
        private set

    // Form tambah / ubah
    var formTerbuka by mutableStateOf(false)
        private set
    var namaKategori by mutableStateOf("")
    var kategoriYangDiubah by mutableStateOf<Kategori?>(null)
        private set

    // Konfirmasi hapus
    var kategoriYangDihapus by mutableStateOf<Kategori?>(null)
        private set

    init {
        muatKategori()
    }

    private fun teks(id: Int): String = getApplication<Application>().getString(id)

    fun muatKategori() {
        viewModelScope.launch {
            sedangMemuat = true
            pesanError = null
            try {
                val response = if (kataKunci.isBlank()) {
                    repository.getAllKategori()
                } else {
                    repository.cariKategori(kataKunci.trim())
                }
                if (response.isSuccessful) {
                    daftarKategori = response.body() ?: emptyList()
                } else {
                    pesanError = bacaPesanError(response.errorBody()?.string())
                }
            } catch (e: Exception) {
                pesanError = e.message ?: teks(R.string.error_umum)
            }
            sedangMemuat = false
        }
    }

    fun bukaFormTambah() {
        kategoriYangDiubah = null
        namaKategori = ""
        pesanError = null
        formTerbuka = true
    }

    fun bukaFormUbah(kategori: Kategori) {
        kategoriYangDiubah = kategori
        namaKategori = kategori.nama_kategori
        pesanError = null
        formTerbuka = true
    }

    fun tutupForm() {
        formTerbuka = false
        namaKategori = ""
        kategoriYangDiubah = null
        pesanError = null
    }

    fun simpanKategori() {
        pesanError = null

        if (namaKategori.isBlank()) {
            pesanError = teks(R.string.error_field_kosong)
            return
        }
        if (!Regex("^[A-Za-z\\s]+$").matches(namaKategori)) {
            pesanError = teks(R.string.error_nama_kategori_simbol)
            return
        }

        viewModelScope.launch {
            sedangMemuat = true
            try {
                val target = kategoriYangDiubah
                val response = if (target == null) {
                    repository.tambahKategori(namaKategori.trim())
                } else {
                    repository.ubahKategori(target.id, namaKategori.trim())
                }

                if (response.isSuccessful) {
                    pesanSukses = if (target == null) {
                        teks(R.string.kategori_berhasil_ditambah)
                    } else {
                        teks(R.string.kategori_berhasil_diubah)
                    }
                    tutupForm()
                    muatKategori()
                } else {
                    pesanError = bacaPesanError(response.errorBody()?.string())
                }
            } catch (e: Exception) {
                pesanError = e.message ?: teks(R.string.error_umum)
            }
            sedangMemuat = false
        }
    }

    fun mintaHapus(kategori: Kategori) {
        kategoriYangDihapus = kategori
    }

    fun batalHapus() {
        kategoriYangDihapus = null
    }

    fun konfirmasiHapus() {
        val target = kategoriYangDihapus ?: return
        viewModelScope.launch {
            sedangMemuat = true
            try {
                val response = repository.hapusKategori(target.id)
                if (response.isSuccessful) {
                    pesanSukses = teks(R.string.kategori_berhasil_dihapus)
                    muatKategori()
                } else {
                    pesanError = bacaPesanError(response.errorBody()?.string())
                }
            } catch (e: Exception) {
                pesanError = e.message ?: teks(R.string.error_umum)
            }
            kategoriYangDihapus = null
            sedangMemuat = false
        }
    }

    private fun bacaPesanError(errorBody: String?): String = try {
        JSONObject(errorBody ?: "").getString("message")
    } catch (e: Exception) {
        teks(R.string.error_umum)
    }

    fun bersihkanPesan() {
        pesanError = null
        pesanSukses = null
    }
}