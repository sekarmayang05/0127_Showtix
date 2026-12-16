package com.example.showtix.ui.kategori

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.showtix.R
import com.example.showtix.data.model.Kategori
import com.example.showtix.ui.theme.BorderLight
import com.example.showtix.ui.theme.Maroon
import com.example.showtix.ui.theme.StatusDitolakText
import com.example.showtix.ui.theme.TextSecondary

@Composable
fun KategoriScreen(
    onKembali: () -> Unit,
    viewModel: KategoriViewModel = viewModel()
) {
    val context = LocalContext.current

    LaunchedEffect(viewModel.pesanSukses) {
        viewModel.pesanSukses?.let {
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
            viewModel.bersihkanPesan()
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {

        // Bagian atas: tombol kembali + judul
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(R.dimen.padding_layar)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onKembali,
                modifier = Modifier
                    .size(dimensionResource(R.dimen.ukuran_tombol_ikon))
                    .background(Color.White, RoundedCornerShape(12.dp))
                    .border(1.dp, BorderLight, RoundedCornerShape(12.dp))
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
            }
            Spacer(Modifier.width(12.dp))
            Text(
                text = stringResource(R.string.kategori_judul),
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // Kolom pencarian
        OutlinedTextField(
            value = viewModel.kataKunci,
            onValueChange = {
                viewModel.kataKunci = it
                if (it.isBlank()) viewModel.muatKategori()
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = dimensionResource(R.dimen.padding_layar)),
            placeholder = { Text(stringResource(R.string.kategori_cari_hint)) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = TextSecondary) },
            singleLine = true,
            shape = MaterialTheme.shapes.medium,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = { viewModel.muatKategori() }),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = Maroon,
                unfocusedBorderColor = BorderLight
            )
        )

        Spacer(Modifier.height(16.dp))

        // Daftar kategori
        Box(modifier = Modifier.weight(1f)) {
            when {
                viewModel.sedangMemuat && viewModel.daftarKategori.isEmpty() -> {
                    CircularProgressIndicator(
                        color = Maroon,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                viewModel.daftarKategori.isEmpty() -> {
                    Text(
                        text = stringResource(R.string.kategori_kosong),
                        color = TextSecondary,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                else -> {
                    LazyColumn(
                        contentPadding = PaddingValues(
                            horizontal = dimensionResource(R.dimen.padding_layar)
                        ),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(viewModel.daftarKategori) { kategori ->
                            BarisKategori(
                                kategori = kategori,
                                onUbah = { viewModel.bukaFormUbah(kategori) },
                                onHapus = { viewModel.mintaHapus(kategori) }
                            )
                        }
                    }
                }
            }
        }

        // Tombol tambah
        Button(
            onClick = { viewModel.bukaFormTambah() },
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(R.dimen.padding_layar))
                .height(dimensionResource(R.dimen.tinggi_tombol)),
            shape = MaterialTheme.shapes.medium,
            colors = ButtonDefaults.buttonColors(containerColor = Maroon)
        ) {
            Icon(Icons.Default.Add, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.kategori_tambah_judul),
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }

    // Dialog form tambah / ubah
    if (viewModel.formTerbuka) {
        AlertDialog(
            onDismissRequest = { viewModel.tutupForm() },
            title = {
                Text(
                    text = if (viewModel.kategoriYangDiubah == null)
                        stringResource(R.string.kategori_tambah_judul)
                    else
                        stringResource(R.string.kategori_edit_judul),
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column {
                    OutlinedTextField(
                        value = viewModel.namaKategori,
                        onValueChange = { viewModel.namaKategori = it },
                        label = { Text(stringResource(R.string.label_nama_kategori)) },
                        singleLine = true,
                        shape = MaterialTheme.shapes.medium,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = Maroon,
                            unfocusedBorderColor = BorderLight
                        )
                    )
                    viewModel.pesanError?.let {
                        Spacer(Modifier.height(8.dp))
                        Text(text = it, color = MaterialTheme.colorScheme.error, fontSize = 13.sp)
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { viewModel.simpanKategori() }) {
                    Text(stringResource(R.string.btn_simpan), color = Maroon)
                }
            },
            dismissButton = {
                TextButton(onClick = { viewModel.tutupForm() }) {
                    Text(stringResource(R.string.btn_batal), color = TextSecondary)
                }
            },
            containerColor = Color.White
        )
    }

    // Dialog konfirmasi hapus
    viewModel.kategoriYangDihapus?.let { kategori ->
        AlertDialog(
            onDismissRequest = { viewModel.batalHapus() },
            title = { Text(text = "Hapus Kategori?", fontWeight = FontWeight.Bold) },
            text = { Text(stringResource(R.string.kategori_hapus_konfirmasi)) },
            confirmButton = {
                TextButton(onClick = { viewModel.konfirmasiHapus() }) {
                    Text(stringResource(R.string.btn_hapus), color = StatusDitolakText)
                }
            },
            dismissButton = {
                TextButton(onClick = { viewModel.batalHapus() }) {
                    Text(stringResource(R.string.btn_batal), color = TextSecondary)
                }
            },
            containerColor = Color.White
        )
    }

    // Pesan error di luar form
    if (!viewModel.formTerbuka) {
        viewModel.pesanError?.let { pesan ->
            LaunchedEffect(pesan) {
                Toast.makeText(context, pesan, Toast.LENGTH_LONG).show()
                viewModel.bersihkanPesan()
            }
        }
    }
}

@Composable
private fun BarisKategori(
    kategori: Kategori,
    onUbah: () -> Unit,
    onHapus: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(dimensionResource(R.dimen.radius_kartu)))
            .border(
                1.dp,
                BorderLight,
                RoundedCornerShape(dimensionResource(R.dimen.radius_kartu))
            )
            .padding(start = 14.dp, end = 6.dp, top = 6.dp, bottom = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = kategori.nama_kategori,
            modifier = Modifier.weight(1f),
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold
        )
        IconButton(onClick = onUbah) {
            Icon(Icons.Default.Edit, contentDescription = "Ubah ${kategori.nama_kategori}", tint = Maroon)
        }
        IconButton(onClick = onHapus) {
            Icon(
                Icons.Default.Delete,
                contentDescription = "Hapus ${kategori.nama_kategori}",
                tint = StatusDitolakText
            )
        }
    }
}