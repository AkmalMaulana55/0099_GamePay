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
fun PesananAdminScreen(
    navigateToDetail: (Int) -> Unit, bottomBar: @Composable () -> Unit,
    vm: RiwayatViewModel = viewModel(factory = PenyediaViewModel.Factory)
) = Halaman("Pesanan Masuk", bottomBar = bottomBar) { DaftarPesanan(vm, navigateToDetail) }

@Composable
fun DetailPesananAdminScreen(
    navigateBack: () -> Unit,
    vm: DetailPesananViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    var alasan by remember { mutableStateOf("") }
    Halaman("Verifikasi Pesanan", navigateBack) {
        when (val s = vm.statusPesanan) {
            is StatusUi.Loading -> LoadingScreen(Modifier.fillMaxSize())
            is StatusUi.Error -> ErrorScreen(s.pesan, { vm.muat() })
            is StatusUi.Success -> Column(
                Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                val p = s.data
                BarisDetailData("Nomor", p.nomor)
                BarisDetailData("Pelanggan", p.namaPelanggan.orEmpty())
                BarisDetailData("Game", p.namaGame.orEmpty())
                BarisDetailData("Paket", p.namaPaket.orEmpty())
                BarisDetailData("ID Akun", p.idAkunGame)
                BarisDetailData("Total", rupiah(p.total))
                ChipStatus(p.status)
                p.buktiPath?.let {
                    AsyncImage(model = DefaultContainerApp.ALAMAT_SERVER + it.replace('\\', '/').removePrefix("/"),
                        contentDescription = "Bukti pembayaran", modifier = Modifier.fillMaxWidth().heightIn(max = 280.dp))
                }
                vm.pesan?.let { Text(it) }
                if (p.status == "MENUNGGU_VERIFIKASI") {
                    Button(onClick = { vm.setujui() }, modifier = Modifier.fillMaxWidth()) { Text("Setujui") }
                    Isian("Alasan penolakan", alasan) { alasan = it }
                    OutlinedButton(onClick = { vm.tolak(alasan) }, modifier = Modifier.fillMaxWidth()) { Text("Tolak") }
                }
                if (p.status == "DIPROSES")
                    Button(onClick = { vm.selesai() }, modifier = Modifier.fillMaxWidth()) { Text("Tandai Selesai") }
            }
        }
    }
}

// ===== Pengguna =====
@Composable
fun PenggunaScreen(
    navigateToEntry: () -> Unit, navigateToEdit: (Int) -> Unit, bottomBar: @Composable () -> Unit,
    vm: PenggunaViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    var hapusId by remember { mutableStateOf<Int?>(null) }
    LaunchedEffect(Unit) { vm.muat() }
    Halaman("Kelola Pengguna", bottomBar = bottomBar, tambah = navigateToEntry) {
        KolomCari(vm.kataKunci, { vm.ubahKataKunci(it) }, "Cari nama atau email")
        vm.pesan?.let { Text(it, Modifier.padding(16.dp), color = MaterialTheme.colorScheme.error) }
        Daftar(vm.listUser, { vm.muat() }) { u ->
            Kartu({ navigateToEdit(u.id) }) {
                Text(u.nama, style = MaterialTheme.typography.titleMedium)
                Text("${u.email} - ${u.role}")
                TextButton(onClick = { hapusId = u.id }) { Text("Hapus") }
            }
        }
    }
    hapusId?.let { id -> DialogKonfirmasi({ hapusId = null; vm.hapus(id) }, { hapusId = null }) }
}

@Composable
private fun IsianUser(d: DetailUser, baru: Boolean, ubah: (DetailUser) -> Unit) {
    Isian("Nama", d.nama) { ubah(d.copy(nama = it)) }
    if (baru) Isian("Email", d.email) { ubah(d.copy(email = it)) }
    Isian("No HP", d.noHp) { ubah(d.copy(noHp = it)) }
    Isian(if (baru) "Password (min. 8)" else "Password baru (boleh kosong)", d.password, true) { ubah(d.copy(password = it)) }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        listOf("PELANGGAN", "ADMIN").forEach { r ->
            FilterChip(selected = d.role == r, onClick = { ubah(d.copy(role = r)) }, label = { Text(r) })
        }
    }
    Row { Text("Aktif"); Spacer(Modifier.weight(1f)); Switch(d.isActive, { ubah(d.copy(isActive = it)) }) }
}

@Composable
fun EntryPenggunaScreen(navigateBack: () -> Unit, vm: EntryPenggunaViewModel = viewModel(factory = PenyediaViewModel.Factory)) {
    val scope = rememberCoroutineScope()
    Formulir("Tambah Pengguna", navigateBack, vm.pesanGalat, vm.valid && !vm.sedangProses, "Simpan",
        { scope.launch { if (vm.simpan()) navigateBack() } }) { IsianUser(vm.form, true) { vm.ubah(it) } }
}

@Composable
fun EditPenggunaScreen(navigateBack: () -> Unit, vm: EditPenggunaViewModel = viewModel(factory = PenyediaViewModel.Factory)) {
    val scope = rememberCoroutineScope()
    Formulir("Ubah Pengguna", navigateBack, vm.pesanGalat, vm.valid && !vm.sedangProses, "Simpan",
        { scope.launch { if (vm.simpan()) navigateBack() } }) { IsianUser(vm.form, false) { vm.ubah(it) } }
}
