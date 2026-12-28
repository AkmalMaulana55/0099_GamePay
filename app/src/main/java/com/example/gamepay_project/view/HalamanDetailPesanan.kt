package com.example.gamepay_project.view

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.gamepay_project.R
import com.example.gamepay_project.modeldata.DataPesanan
import com.example.gamepay_project.modeldata.STATUS_AKHIR
import com.example.gamepay_project.penyimpanan.rupiah
import com.example.gamepay_project.penyimpanan.tanggalIndonesia
import com.example.gamepay_project.uicontroller.route.DestinasiDetailPesanan
import com.example.gamepay_project.viewmodel.DetailPesananViewModel
import com.example.gamepay_project.viewmodel.PenyediaViewModel
import com.example.gamepay_project.viewmodel.StatusUi
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailPesananScreen(
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailPesananViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val context = LocalContext.current
    val snackbarHost = remember { SnackbarHostState() }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) viewModel.pilihBukti(context, uri)
    }
    EfekPesan(viewModel.pesan, snackbarHost) { viewModel.pesanDitampilkan() }
    LaunchedEffect(viewModel.sudahDihapus) { if (viewModel.sudahDihapus) navigateBack() }

    Scaffold(
        modifier = modifier,
        topBar = {
            GamePayTopAppBar(
                title = stringResource(DestinasiDetailPesanan.titleRes),
                canNavigateBack = true,
                navigateUp = navigateBack
            )
        },
        snackbarHost = { SnackbarHost(snackbarHost) }
    ) { innerPadding ->
        when (val s = viewModel.statusPesanan) {
            is StatusUi.Loading -> LoadingScreen(Modifier.padding(innerPadding).fillMaxSize())
            is StatusUi.Error -> ErrorScreen(s.pesan, viewModel::muat, Modifier.padding(innerPadding).fillMaxSize())
            is StatusUi.Success -> BodyDetailPesanan(
                pesanan = s.data,
                buktiLokal = viewModel.buktiLokal,
                sedangProses = viewModel.sedangProses,
                onPilihBukti = { picker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) },
                onKirimBukti = viewModel::kirimBukti,
                onUbahAkun = viewModel::ubahIdAkun,
                onBatalkan = viewModel::batalkan,
                onSimpanStruk = { viewModel.simpanStruk(context) },
                onHapus = viewModel::hapus,
                modifier = Modifier.padding(innerPadding).verticalScroll(rememberScrollState())
            )
        }
    }
}

@Composable
private fun BodyDetailPesanan(
    pesanan: DataPesanan,
    buktiLokal: File?,
    sedangProses: Boolean,
    onPilihBukti: () -> Unit,
    onKirimBukti: () -> Unit,
    onUbahAkun: (String) -> Unit,
    onBatalkan: () -> Unit,
    onSimpanStruk: () -> Unit,
    onHapus: () -> Unit,
    modifier: Modifier = Modifier
) {
    var dialogBatal by rememberSaveable { mutableStateOf(false) }
    var dialogHapus by rememberSaveable { mutableStateOf(false) }
    var akunBaru by rememberSaveable(pesanan.idAkunGame) { mutableStateOf(pesanan.idAkunGame) }
    val bisaKirimBukti = pesanan.status == "MENUNGGU_PEMBAYARAN" || pesanan.status == "DITOLAK"
    val bisaBatal = pesanan.status in listOf("MENUNGGU_PEMBAYARAN", "MENUNGGU_VERIFIKASI", "DITOLAK")

    Column(
        modifier.padding(dimensionResource(R.dimen.padding_medium)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_medium))
    ) {
        Card(
            Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
        ) {
            Column(
                Modifier.padding(dimensionResource(R.dimen.padding_medium)),
                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))
            ) {
                BarisDetailData("Nomor", pesanan.nomor)
                BarisDetailData("Tanggal", tanggalIndonesia(pesanan.createdAt))
                BarisDetailData("Game", pesanan.namaGame.orEmpty())
                BarisDetailData("Paket", pesanan.namaPaket.orEmpty())
                BarisDetailData("Total", rupiah(pesanan.total))
                Row { Text("Status"); Spacer(Modifier.weight(1f)); ChipStatus(pesanan.status) }
                pesanan.alasanTolak?.let { if (pesanan.status == "DITOLAK") Text("Alasan ditolak: $it") }
            }
        }
        BannerSimulasi()
        if (pesanan.status == "MENUNGGU_PEMBAYARAN") { // REQ-TRX-04: ubah ID akun
            OutlinedTextField(
                akunBaru, { akunBaru = it }, label = { Text("ID Akun Game") },
                singleLine = true, modifier = Modifier.fillMaxWidth()
            )
            OutlinedButton(
                onClick = { onUbahAkun(akunBaru) },
                enabled = !sedangProses,
                modifier = Modifier.fillMaxWidth()
            ) { Text("Simpan ID Akun") }
        } else {
            BarisDetailData("ID Akun Game", pesanan.idAkunGame)
        }
        if (bisaKirimBukti) { // REQ-TRX-02
            buktiLokal?.let {
                AsyncImage(
                    model = it,
                    contentDescription = "Pratinjau bukti",
                    modifier = Modifier.fillMaxWidth().heightIn(max = 240.dp)
                )
            }
            OutlinedButton(onClick = onPilihBukti, modifier = Modifier.fillMaxWidth()) { Text("Pilih Bukti Pembayaran") }
            Button(
                onClick = onKirimBukti,
                enabled = buktiLokal != null && !sedangProses,
                modifier = Modifier.fillMaxWidth()
            ) { Text("Kirim Bukti") }
        }
        if (pesanan.status == "SELESAI") { // REQ-FILE-02
            Button(onClick = onSimpanStruk, modifier = Modifier.fillMaxWidth()) { Text("Simpan Struk") }
        }
        if (bisaBatal) {
            OutlinedButton(onClick = { dialogBatal = true }, modifier = Modifier.fillMaxWidth()) { Text("Batalkan Pesanan") }
        }
        if (pesanan.status in STATUS_AKHIR) { // REQ-TRX-05
            OutlinedButton(onClick = { dialogHapus = true }, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.hapus)) }
        }
    }
    if (dialogBatal) DialogKonfirmasi(onKonfirmasi = { dialogBatal = false; onBatalkan() }, onBatal = { dialogBatal = false })
    if (dialogHapus) DialogKonfirmasi(onKonfirmasi = { dialogHapus = false; onHapus() }, onBatal = { dialogHapus = false })
}