package com.example.gamepay_project.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gamepay_project.R
import com.example.gamepay_project.viewmodel.LoginViewModel
import com.example.gamepay_project.viewmodel.PenyediaViewModel
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    navigateToHome: (String) -> Unit,
    navigateToRegister: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: LoginViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val coroutineScope = rememberCoroutineScope()
    Column(
        modifier = modifier.fillMaxSize().padding(dimensionResource(R.dimen.padding_large)),
        verticalArrangement = Arrangement.Center
    ) {
        Text("GamePay", style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(dimensionResource(R.dimen.padding_large)))
        OutlinedTextField(
            value = viewModel.email, onValueChange = viewModel::ubahEmail,
            label = { Text("Email") }, singleLine = true, modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(dimensionResource(R.dimen.padding_small)))
        OutlinedTextField(
            value = viewModel.password, onValueChange = viewModel::ubahPassword,
            label = { Text("Password") }, singleLine = true,
            visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth()
        )
        viewModel.pesanGalat?.let {
            Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 8.dp))
        }
        Spacer(Modifier.height(dimensionResource(R.dimen.padding_medium)))
        Button(
            onClick = { coroutineScope.launch { viewModel.login()?.let(navigateToHome) } },
            enabled = !viewModel.sedangProses,
            shape = MaterialTheme.shapes.small, modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.login)) }
        TextButton(onClick = navigateToRegister, modifier = Modifier.fillMaxWidth()) {
            Text("Belum punya akun? Daftar")
        }
    }
}