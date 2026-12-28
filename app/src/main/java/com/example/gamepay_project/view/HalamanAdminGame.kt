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
fun HomeAdminScreen(
    navigateToEntryGame: () -> Unit, navigateToDetailGame: (Int) -> Unit,
    bottomBar: @Composable () -> Unit,
    vm: HomeViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    LaunchedEffect(Unit) { vm.loadGame() }
    Halaman("Daftar Game", bottomBar = bottomBar, tambah = navigateToEntryGame) {
        KolomCari(vm.kataKunci, { vm.ubahKataKunci(it) }, "Cari game")
        Daftar(vm.listGame, { vm.loadGame() }) { g ->
            Kartu({ navigateToDetailGame(g.id) }) {
                Text(g.nama + if (g.isActive) "" else " (nonaktif)", style = MaterialTheme.typography.titleMedium)
                Text("${g.kategori} - ${g.developer}")
            }
        }
    }
}

@Composable
fun DetailGameAdminScreen(
    navigateToEditItem: (Int) -> Unit, navigateToPaket: () -> Unit, navigateBack: () -> Unit,
    vm: DetailGameAdminViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val scope = rememberCoroutineScope()
    var tanya by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { vm.getSatuGame() }
    Halaman("Detail Game", navigateBack) {
        when (val s = vm.statusUIDetail) {
            is StatusUi.Loading -> LoadingScreen(Modifier.fillMaxSize())
            is StatusUi.Error -> ErrorScreen(s.pesan, { vm.getSatuGame() })
            is StatusUi.Success -> Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                BarisDetailData("Nama", s.data.nama)
                BarisDetailData("Developer", s.data.developer)
                BarisDetailData("Kategori", s.data.kategori)
                Text(s.data.deskripsi.orEmpty())
                vm.pesanGalat?.let { Text(it, color = MaterialTheme.colorScheme.error) }
                Button(onClick = navigateToPaket, modifier = Modifier.fillMaxWidth()) { Text("Kelola Paket") }
                Button(onClick = { navigateToEditItem(s.data.id) }, modifier = Modifier.fillMaxWidth()) { Text("Ubah") }
                OutlinedButton(onClick = { tanya = true }, modifier = Modifier.fillMaxWidth()) { Text("Hapus") }
            }
        }
    }
    if (tanya) DialogKonfirmasi(
        onKonfirmasi = { tanya = false; scope.launch { if (vm.hapusSatuGame()) navigateBack() } },
        onBatal = { tanya = false })
}

@Composable
private fun IsianGame(d: DetailGame, ubah: (DetailGame) -> Unit) {
    Isian("Nama", d.nama) { ubah(d.copy(nama = it)) }
    Isian("Developer", d.developer) { ubah(d.copy(developer = it)) }
    Isian("Kategori", d.kategori) { ubah(d.copy(kategori = it)) }
    Isian("Deskripsi", d.deskripsi) { ubah(d.copy(deskripsi = it)) }
    Row { Text("Aktif"); Spacer(Modifier.weight(1f)); Switch(d.isActive, { ubah(d.copy(isActive = it)) }) }
}

@Composable
fun EntryGameScreen(navigateBack: () -> Unit, vm: EntryGameViewModel = viewModel(factory = PenyediaViewModel.Factory)) {
    val scope = rememberCoroutineScope()
    Formulir("Tambah Game", navigateBack, vm.pesanGalat, vm.uiStateGame.isEntryValid, "Simpan",
        { scope.launch { if (vm.addGame()) navigateBack() } }) {
        IsianGame(vm.uiStateGame.detailGame) { vm.updateUiState(it) }
    }
}

@Composable
fun EditGameScreen(
    navigateBack: () -> Unit, onNavigateUp: () -> Unit,
    vm: EditGameViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val scope = rememberCoroutineScope()
    Formulir("Ubah Game", onNavigateUp, vm.pesanGalat, vm.uiStateGame.isEntryValid, "Simpan",
        { scope.launch { if (vm.editSatuGame()) navigateBack() } }) {
        IsianGame(vm.uiStateGame.detailGame) { vm.updateUiState(it) }
    }
}

// ===== Paket =====
@Composable
fun PaketAdminScreen(
    navigateToEntryPaket: () -> Unit, navigateToEditPaket: (Int) -> Unit, navigateBack: () -> Unit,
    vm: PaketAdminViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    var hapusId by remember { mutableStateOf<Int?>(null) }
    LaunchedEffect(Unit) { vm.muat() }
    Halaman("Kelola Paket", navigateBack, tambah = navigateToEntryPaket) {
        KolomCari(vm.kataKunci, { vm.ubahKataKunci(it) }, "Cari paket")
        vm.pesan?.let { Text(it, Modifier.padding(16.dp), color = MaterialTheme.colorScheme.error) }
        Daftar(vm.listPaket, { vm.muat() }) { p ->
            Kartu({ navigateToEditPaket(p.id) }) {
                Text(p.namaPaket, style = MaterialTheme.typography.titleMedium)
                Text("${p.jumlah} - ${rupiah(p.harga)}")
                TextButton(onClick = { hapusId = p.id }) { Text("Hapus") }
            }
        }
    }
    hapusId?.let { id -> DialogKonfirmasi({ hapusId = null; vm.hapus(id) }, { hapusId = null }) }
}

@Composable
private fun IsianPaket(d: DetailPaket, ubah: (DetailPaket) -> Unit) {
    Isian("Nama paket", d.namaPaket) { ubah(d.copy(namaPaket = it)) }
    Isian("Jumlah", d.jumlah) { ubah(d.copy(jumlah = it)) }
    Isian("Harga", d.harga) { ubah(d.copy(harga = it)) }
    Row { Text("Aktif"); Spacer(Modifier.weight(1f)); Switch(d.isActive, { ubah(d.copy(isActive = it)) }) }
}

@Composable
fun EntryPaketScreen(navigateBack: () -> Unit, vm: EntryPaketViewModel = viewModel(factory = PenyediaViewModel.Factory)) {
    val scope = rememberCoroutineScope()
    Formulir("Tambah Paket", navigateBack, vm.pesanGalat, vm.valid && !vm.sedangProses, "Simpan",
        { scope.launch { if (vm.simpan()) navigateBack() } }) { IsianPaket(vm.form) { vm.ubah(it) } }
}

@Composable
fun EditPaketScreen(navigateBack: () -> Unit, vm: EditPaketViewModel = viewModel(factory = PenyediaViewModel.Factory)) {
    val scope = rememberCoroutineScope()
    Formulir("Ubah Paket", navigateBack, vm.pesanGalat, vm.valid && !vm.sedangProses, "Simpan",
        { scope.launch { if (vm.simpan()) navigateBack() } }) { IsianPaket(vm.form) { vm.ubah(it) } }
}
