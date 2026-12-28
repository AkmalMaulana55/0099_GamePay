package com.example.gamepay_project.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import kotlinx.coroutines.launch
import com.example.gamepay_project.modeldata.*
import com.example.gamepay_project.penyimpanan.*
import com.example.gamepay_project.repositori.*
import com.example.gamepay_project.viewmodel.*

// Kerangka bersama
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Halaman(
    judul: String,
    kembali: (() -> Unit)? = null,
    bottomBar: @Composable () -> Unit = {},
    tambah: (() -> Unit)? = null,
    isi: @Composable ColumnScope.() -> Unit
) = Scaffold(
    topBar = { GamePayTopAppBar(title = judul, canNavigateBack = kembali != null, navigateUp = { kembali?.invoke() }) },
    bottomBar = bottomBar,
    floatingActionButton = {
        if (tambah != null) FloatingActionButton(onClick = tambah) { Icon(Icons.Default.Add, "Tambah") }
    }
) { p -> Column(Modifier.padding(p).fillMaxSize(), content = isi) }

@Composable
fun <T> Daftar(status: StatusUi<List<T>>, ulang: () -> Unit, item: @Composable (T) -> Unit) {
    when (status) {
        is StatusUi.Loading -> LoadingScreen(Modifier.fillMaxSize())
        is StatusUi.Error -> ErrorScreen(status.pesan, { ulang() }, Modifier.fillMaxSize())
        is StatusUi.Success ->
            if (status.data.isEmpty()) Text("Data kosong", Modifier.padding(16.dp))
            else LazyColumn { items(status.data) { item(it) } }
    }
}

@Composable
fun Kartu(onClick: () -> Unit = {}, isi: @Composable ColumnScope.() -> Unit) =
    Card(Modifier.fillMaxWidth().padding(16.dp, 6.dp).clickable { onClick() }) {
        Column(Modifier.padding(16.dp), content = isi)
    }

@Composable
fun Isian(label: String, nilai: String, rahasia: Boolean = false, onUbah: (String) -> Unit) =
    OutlinedTextField(
        value = nilai, onValueChange = onUbah, label = { Text(label) },
        visualTransformation = if (rahasia) PasswordVisualTransformation()
            else androidx.compose.ui.text.input.VisualTransformation.None,
        modifier = Modifier.fillMaxWidth()
    )

@Composable
fun Formulir(
    judul: String, kembali: () -> Unit, galat: String?, aktif: Boolean, tombol: String,
    onSimpan: () -> Unit, isi: @Composable ColumnScope.() -> Unit
) = Halaman(judul, kembali) {
    Column(
        Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        isi()
        galat?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        Button(onClick = onSimpan, enabled = aktif, modifier = Modifier.fillMaxWidth()) { Text(tombol) }
    }
}
