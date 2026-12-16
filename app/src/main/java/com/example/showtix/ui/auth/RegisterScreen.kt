package com.example.showtix.ui.auth

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.showtix.R
import com.example.showtix.ui.theme.BorderLight
import com.example.showtix.ui.theme.Maroon
import com.example.showtix.ui.theme.TextSecondary

@Composable
fun RegisterScreen(
    onRegisterBerhasil: () -> Unit,
    onKembali: () -> Unit,
    viewModel: AuthViewModel = viewModel()
) {
    val context = LocalContext.current
    var passwordTerlihat by remember { mutableStateOf(false) }

    LaunchedEffect(viewModel.registerBerhasil) {
        if (viewModel.registerBerhasil) {
            Toast.makeText(context, "Registrasi berhasil, silakan masuk", Toast.LENGTH_SHORT).show()
            viewModel.bersihkanStatus()
            viewModel.kosongkanForm()
            onRegisterBerhasil()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(
                horizontal = dimensionResource(R.dimen.padding_layar_auth),
                vertical = 32.dp
            )
    ) {

        IconButton(
            onClick = onKembali,
            modifier = Modifier.size(dimensionResource(R.dimen.ukuran_tombol_ikon))
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Kembali"
            )
        }

        Spacer(Modifier.height(16.dp))

        Text(
            text = stringResource(R.string.register_judul),
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = stringResource(R.string.register_subjudul),
            fontSize = 14.sp,
            color = TextSecondary
        )

        Spacer(Modifier.height(24.dp))

        KolomIsian(
            label = stringResource(R.string.label_nama),
            nilai = viewModel.nama,
            onNilaiBerubah = { viewModel.nama = it },
            contoh = "Nama lengkap"
        )

        Spacer(Modifier.height(16.dp))

        KolomIsian(
            label = stringResource(R.string.label_email),
            nilai = viewModel.email,
            onNilaiBerubah = { viewModel.email = it },
            contoh = "nama@email.com",
            tipeKeyboard = KeyboardType.Email
        )

        Spacer(Modifier.height(16.dp))

        KolomIsian(
            label = stringResource(R.string.label_no_telp),
            nilai = viewModel.noTelp,
            onNilaiBerubah = { viewModel.noTelp = it },
            contoh = "08xxxxxxxxxx",
            tipeKeyboard = KeyboardType.Number
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = stringResource(R.string.label_password),
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextSecondary
        )
        Spacer(Modifier.height(6.dp))
        OutlinedTextField(
            value = viewModel.password,
            onValueChange = { viewModel.password = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(stringResource(R.string.error_password_pendek)) },
            singleLine = true,
            shape = MaterialTheme.shapes.medium,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = if (passwordTerlihat) VisualTransformation.None
            else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = { passwordTerlihat = !passwordTerlihat }) {
                    Icon(
                        imageVector = if (passwordTerlihat) Icons.Default.VisibilityOff
                        else Icons.Default.Visibility,
                        contentDescription = null,
                        tint = TextSecondary
                    )
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = Maroon,
                unfocusedBorderColor = BorderLight
            )
        )

        viewModel.pesanError?.let { pesan ->
            Spacer(Modifier.height(10.dp))
            Text(text = pesan, color = MaterialTheme.colorScheme.error, fontSize = 13.sp)
        }

        Spacer(Modifier.height(26.dp))

        Button(
            onClick = { viewModel.register() },
            enabled = !viewModel.sedangMemuat,
            modifier = Modifier
                .fillMaxWidth()
                .height(dimensionResource(R.dimen.tinggi_tombol)),
            shape = MaterialTheme.shapes.medium,
            colors = ButtonDefaults.buttonColors(containerColor = Maroon)
        ) {
            if (viewModel.sedangMemuat) {
                CircularProgressIndicator(
                    color = Color.White,
                    strokeWidth = 2.dp,
                    modifier = Modifier.size(22.dp)
                )
            } else {
                Text(
                    text = stringResource(R.string.register_btn),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Spacer(Modifier.height(18.dp))

        TextButton(onClick = onKembali, modifier = Modifier.fillMaxWidth()) {
            Text(
                text = stringResource(R.string.register_sudah_punya_akun),
                color = TextSecondary,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
private fun KolomIsian(
    label: String,
    nilai: String,
    onNilaiBerubah: (String) -> Unit,
    contoh: String,
    tipeKeyboard: KeyboardType = KeyboardType.Text
) {
    Column {
        Text(
            text = label,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextSecondary
        )
        Spacer(Modifier.height(6.dp))
        OutlinedTextField(
            value = nilai,
            onValueChange = onNilaiBerubah,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(contoh) },
            singleLine = true,
            shape = MaterialTheme.shapes.medium,
            keyboardOptions = KeyboardOptions(keyboardType = tipeKeyboard),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = Maroon,
                unfocusedBorderColor = BorderLight
            )
        )
    }
}