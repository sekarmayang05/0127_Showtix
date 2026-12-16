package com.example.showtix.ui.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.showtix.R
import com.example.showtix.ui.theme.AccentPink
import com.example.showtix.ui.theme.BorderLight
import com.example.showtix.ui.theme.Maroon
import com.example.showtix.ui.theme.TextSecondary

@Composable
fun DashboardAdminScreen(
    onKeKategori: () -> Unit,
    onKeEvent: () -> Unit,
    onKeTipeTiket: () -> Unit,
    onKePesanan: () -> Unit,
    onLogout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.padding_layar))
    ) {
        Text(
            text = stringResource(R.string.admin_sapaan),
            fontSize = 13.sp,
            color = TextSecondary
        )
        Text(
            text = stringResource(R.string.admin_dashboard_judul),
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(22.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
            KartuMenu(
                judul = stringResource(R.string.admin_menu_kategori),
                keterangan = "Tambah, ubah, hapus, dan cari kategori",
                ikon = Icons.Default.GridView,
                modifier = Modifier.weight(1f),
                onClick = onKeKategori
            )
            KartuMenu(
                judul = stringResource(R.string.admin_menu_event),
                keterangan = "Kelola data event dan posternya",
                ikon = Icons.Default.CalendarMonth,
                modifier = Modifier.weight(1f),
                onClick = onKeEvent
            )
        }

        Spacer(Modifier.height(14.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
            KartuMenu(
                judul = stringResource(R.string.admin_menu_tipe_tiket),
                keterangan = "Atur tipe tiket, harga, dan kuota",
                ikon = Icons.Default.ConfirmationNumber,
                modifier = Modifier.weight(1f),
                onClick = onKeTipeTiket
            )
            KartuMenu(
                judul = stringResource(R.string.admin_menu_pesanan),
                keterangan = "Verifikasi dan tolak pesanan tiket",
                ikon = Icons.AutoMirrored.Filled.ReceiptLong,
                modifier = Modifier.weight(1f),
                onClick = onKePesanan
            )
        }

        Spacer(Modifier.weight(1f))

        OutlinedButton(
            onClick = onLogout,
            modifier = Modifier
                .fillMaxWidth()
                .height(dimensionResource(R.dimen.tinggi_tombol)),
            shape = MaterialTheme.shapes.medium,
            colors = ButtonDefaults.outlinedButtonColors(contentColor = Maroon)
        ) {
            Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null)
            Spacer(Modifier.width(9.dp))
            Text(
                text = stringResource(R.string.btn_logout),
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun KartuMenu(
    judul: String,
    keterangan: String,
    ikon: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .background(Color.White, RoundedCornerShape(18.dp))
            .border(1.dp, BorderLight, RoundedCornerShape(18.dp))
            .clickable { onClick() }
            .padding(16.dp)
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .background(AccentPink, RoundedCornerShape(13.dp)),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {
            Icon(ikon, contentDescription = null, tint = Maroon)
        }
        Spacer(Modifier.height(10.dp))
        Text(text = judul, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(4.dp))
        Text(text = keterangan, fontSize = 11.sp, color = TextSecondary, lineHeight = 15.sp)
    }
}