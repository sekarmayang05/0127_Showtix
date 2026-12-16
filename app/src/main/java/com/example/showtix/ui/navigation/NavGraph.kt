package com.example.showtix.ui.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.showtix.data.local.TokenManager
import com.example.showtix.ui.admin.DashboardAdminScreen
import com.example.showtix.ui.auth.LoginScreen
import com.example.showtix.ui.auth.RegisterScreen
import com.example.showtix.ui.kategori.KategoriScreen
import com.example.showtix.ui.theme.Maroon
import kotlinx.coroutines.launch

object Rute {
    const val PEMBUKA = "pembuka"
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val BERANDA = "beranda"
    const val DASHBOARD_ADMIN = "dashboard_admin"
    const val KELOLA_KATEGORI = "kelola_kategori"
    const val KELOLA_EVENT = "kelola_event"
    const val KELOLA_TIPE_TIKET = "kelola_tipe_tiket"
    const val KELOLA_PESANAN = "kelola_pesanan"
}

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    fun keluar() {
        scope.launch {
            TokenManager(context).clearSession()
            navController.navigate(Rute.LOGIN) { popUpTo(0) { inclusive = true } }
        }
    }

    NavHost(navController = navController, startDestination = Rute.PEMBUKA) {

        composable(Rute.PEMBUKA) {
            LaunchedEffect(Unit) {
                val tokenManager = TokenManager(context)
                val tujuan = when {
                    !tokenManager.isLoggedIn() -> Rute.LOGIN
                    tokenManager.getUserRole() == "admin" -> Rute.DASHBOARD_ADMIN
                    else -> Rute.BERANDA
                }
                navController.navigate(tujuan) { popUpTo(Rute.PEMBUKA) { inclusive = true } }
            }
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Maroon)
            }
        }

        composable(Rute.LOGIN) {
            LoginScreen(
                onLoginBerhasil = { role ->
                    val tujuan = if (role == "admin") Rute.DASHBOARD_ADMIN else Rute.BERANDA
                    navController.navigate(tujuan) { popUpTo(Rute.LOGIN) { inclusive = true } }
                },
                onKeDaftar = { navController.navigate(Rute.REGISTER) }
            )
        }

        composable(Rute.REGISTER) {
            RegisterScreen(
                onRegisterBerhasil = { navController.popBackStack() },
                onKembali = { navController.popBackStack() }
            )
        }

        composable(Rute.DASHBOARD_ADMIN) {
            DashboardAdminScreen(
                onKeKategori = { navController.navigate(Rute.KELOLA_KATEGORI) },
                onKeEvent = { navController.navigate(Rute.KELOLA_EVENT) },
                onKeTipeTiket = { navController.navigate(Rute.KELOLA_TIPE_TIKET) },
                onKePesanan = { navController.navigate(Rute.KELOLA_PESANAN) },
                onLogout = { keluar() }
            )
        }

        composable(Rute.KELOLA_KATEGORI) {
            KategoriScreen(onKembali = { navController.popBackStack() })
        }

        // Layar yang belum dibuat, menyusul di fitur berikutnya
        composable(Rute.KELOLA_EVENT) { LayarSementara("Kelola Event", navController) }
        composable(Rute.KELOLA_TIPE_TIKET) { LayarSementara("Kelola Tipe Tiket", navController) }
        composable(Rute.KELOLA_PESANAN) { LayarSementara("Kelola Pesanan", navController) }
        composable(Rute.BERANDA) { LayarSementara("Beranda Pengguna", navController) }
    }
}

@Composable
private fun LayarSementara(judul: String, navController: NavHostController) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = judul, style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(20.dp))
        OutlinedButton(onClick = { navController.popBackStack() }) { Text("Kembali") }
        Spacer(Modifier.height(10.dp))
        OutlinedButton(onClick = {
            scope.launch {
                TokenManager(context).clearSession()
                navController.navigate(Rute.LOGIN) { popUpTo(0) { inclusive = true } }
            }
        }) { Text("Keluar") }
    }
}