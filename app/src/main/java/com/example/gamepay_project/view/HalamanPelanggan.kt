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

@Composable
fun RegisterScreen(navigateBack: () -> Unit, vm: RegisterViewModel = viewModel(factory = PenyediaViewModel.Factory)) {
    val scope = rememberCoroutineScope()
    Formulir("Daftar", navigateBack, vm.pesanGalat, !vm.sedangProses, "Daftar",
        { scope.launch { if (vm.daftar()) navigateBack() } }) {
        Isian("Nama", vm.nama) { vm.ubahNama(it) }
        Isian("Email", vm.email) { vm.ubahEmail(it) }
        Isian("No HP", vm.noHp) { vm.ubahNoHp(it) }
        Isian("Password", vm.password, true) { vm.ubahPassword(it) }
    }
}

@Composable
fun DetailGameScreen(
    navigateToEntryPesanan: (Int) -> Unit, navigateBack: () -> Unit,
    vm: DetailGameViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val judul = (vm.statusGame as? StatusUi.Success)?.data?.nama ?: "Detail Game"
    Halaman(judul, navigateBack) {
        KolomCari(vm.kataKunci, { vm.ubahKataKunci(it) }, "Cari paket")
        Daftar(vm.listPaket, { vm.muat() }) { p ->
            Kartu({ navigateToEntryPesanan(p.id) }) {
                Text(p.namaPaket, style = MaterialTheme.typography.titleMedium)
                Text("${p.jumlah} - ${rupiah(p.harga)}")
            }
        }
    }
}

@Composable
fun DaftarPesanan(vm: RiwayatViewModel, onKlik: (Int) -> Unit) {
    LaunchedEffect(Unit) { vm.muat() }
    KolomCari(vm.kataKunci, { vm.ubahKataKunci(it) }, "Cari pesanan")
    LazyRow(contentPadding = PaddingValues(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(listOf<String?>(null) + DAFTAR_STATUS) { s ->
            FilterChip(selected = vm.filterStatus == s, onClick = { vm.ubahFilter(s) },
                label = { Text(s?.let { labelStatus(it) } ?: "Semua") })
        }
    }
    Daftar(vm.listPesanan, { vm.muat() }) { p ->
        Kartu({ onKlik(p.id) }) {
            Text("${p.nomor} - ${p.namaGame.orEmpty()}", style = MaterialTheme.typography.titleMedium)
            Text("${p.namaPaket.orEmpty()} - ${rupiah(p.total)}")
            ChipStatus(p.status)
        }
    }
}

@Composable
fun RiwayatScreen(
    navigateToDetail: (Int) -> Unit, bottomBar: @Composable () -> Unit,
    vm: RiwayatViewModel = viewModel(factory = PenyediaViewModel.Factory)
) = Halaman("Riwayat Pesanan", bottomBar = bottomBar) { DaftarPesanan(vm, navigateToDetail) }

@Composable
fun StrukScreen(bottomBar: @Composable () -> Unit) {
    val context = LocalContext.current
    val berkas = remember { PenyimpananFile.daftarStruk(context) }
    var isi by remember { mutableStateOf<String?>(null) }
    Halaman("Struk Tersimpan", bottomBar = bottomBar) {
        if (berkas.isEmpty()) Text("Belum ada struk", Modifier.padding(16.dp))
        LazyColumn {
            items(berkas) { f ->
                Kartu({ isi = PenyimpananFile.bacaStruk(context, f.name).getOrElse { it.message ?: "Gagal membaca" } }) {
                    Text(f.name)
                }
            }
        }
    }
    isi?.let {
        AlertDialog(onDismissRequest = { isi = null }, text = { Text(it) },
            confirmButton = { TextButton(onClick = { isi = null }) { Text("Tutup") } })
    }
}

@Composable
fun ProfilScreen(
    navigateToLogin: () -> Unit, bottomBar: @Composable () -> Unit,
    vm: ProfilViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val scope = rememberCoroutineScope()
    Halaman("Profil", bottomBar = bottomBar) {
        Column(Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)) {
            when (val s = vm.statusProfil) {
                is StatusUi.Loading -> LoadingScreen(Modifier.fillMaxWidth())
                is StatusUi.Error -> ErrorScreen(s.pesan, { vm.muat() })
                is StatusUi.Success -> {
                    var nama by remember(s.data) { mutableStateOf(s.data.nama) }
                    var hp by remember(s.data) { mutableStateOf(s.data.noHp) }
                    var lama by remember { mutableStateOf("") }
                    var baru by remember { mutableStateOf("") }
                    Text(s.data.email)
                    Isian("Nama", nama) { nama = it }
                    Isian("No HP", hp) { hp = it }
                    Isian("Password lama", lama, true) { lama = it }
                    Isian("Password baru", baru, true) { baru = it }
                    Button(onClick = { vm.simpan(nama, hp, lama, baru) }, modifier = Modifier.fillMaxWidth()) { Text("Simpan") }
                }
            }
            vm.pesan?.let { Text(it) }
            OutlinedButton(onClick = { scope.launch { vm.logout(); navigateToLogin() } },
                modifier = Modifier.fillMaxWidth()) { Text("Keluar") }
        }
    }
}
