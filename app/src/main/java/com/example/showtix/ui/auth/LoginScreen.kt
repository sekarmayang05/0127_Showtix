package com.example.showtix.ui.auth

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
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
fun LoginScreen(
    onLoginBerhasil: (String) -> Unit,
    onKeDaftar: () -> Unit,
    viewModel: AuthViewModel = viewModel()
) {
    var passwordTerlihat by remember { mutableStateOf(false) }

    LaunchedEffect(viewModel.loginBerhasil) {
        if (viewModel.loginBerhasil) {
            val role = viewModel.roleUser ?: "pengguna"
            viewModel.bersihkanStatus()
            viewModel.kosongkanForm()
            onLoginBerhasil(role)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = dimensionResource(R.dimen.padding_layar_auth)),
        verticalArrangement = Arrangement.Center
    ) {

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_ticket),
                contentDescription = null,
                tint = Color.Unspecified,
                modifier = Modifier.size(dimensionResource(R.dimen.ikon_logo))
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.app_name),
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = stringResource(R.string.login_subjudul),
                fontSize = 15.sp,
                color = TextSecondary
            )
        }

        Spacer(Modifier.height(36.dp))

        Text(
            text = stringResource(R.string.label_email),
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextSecondary
        )
        Spacer(Modifier.height(6.dp))
        OutlinedTextField(
            value = viewModel.email,
            onValueChange = { viewModel.email = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("nama@email.com") },
            singleLine = true,
            shape = MaterialTheme.shapes.medium,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = Maroon,
                unfocusedBorderColor = BorderLight
            )
        )

        Spacer(Modifier.height(18.dp))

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
            Text(
                text = pesan,
                color = MaterialTheme.colorScheme.error,
                fontSize = 13.sp
            )
        }

        Spacer(Modifier.height(28.dp))

        Button(
            onClick = { viewModel.login() },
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
                    text = stringResource(R.string.login_btn),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Spacer(Modifier.height(22.dp))

        TextButton(
            onClick = onKeDaftar,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(R.string.login_belum_punya_akun),
                color = TextSecondary,
                fontSize = 14.sp
            )
        }
    }
}