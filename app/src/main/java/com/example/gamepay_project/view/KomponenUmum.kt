package com.example.gamepay_project.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.gamepay_project.R
import com.example.gamepay_project.modeldata.labelStatus
import com.example.gamepay_project.uicontroller.route.DestinasiHome
import com.example.gamepay_project.uicontroller.route.DestinasiHomeAdmin
import com.example.gamepay_project.uicontroller.route.DestinasiPengguna
import com.example.gamepay_project.uicontroller.route.DestinasiPesananAdmin
import com.example.gamepay_project.uicontroller.route.DestinasiProfil
import com.example.gamepay_project.uicontroller.route.DestinasiRiwayat
import com.example.gamepay_project.uicontroller.route.DestinasiStruk

@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) { CircularProgressIndicator() }
}

@Composable
fun ErrorScreen(pesan: String, retryAction: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = pesan, modifier = Modifier.padding(16.dp), textAlign = TextAlign.Center)
        Button(onClick = retryAction) { Text(stringResource(R.string.coba_lagi)) }
    }
}

@Composable
fun DialogKonfirmasi(onKonfirmasi: () -> Unit, onBatal: () -> Unit, modifier: Modifier = Modifier) {
    AlertDialog(
        onDismissRequest = { /* Do nothing */ },
        title = { Text(stringResource(R.string.perhatian)) },
        text = { Text(stringResource(R.string.tanya_hapus)) },
        modifier = modifier,
        dismissButton = { TextButton(onClick = onBatal) { Text(stringResource(R.string.tidak)) } },
        confirmButton = { TextButton(onClick = onKonfirmasi) { Text(stringResource(R.string.ya)) } }
    )
}

@Composable
fun BarisDetailData(label: String, isi: String, modifier: Modifier = Modifier) {
    Row(modifier = modifier) {
        Text(label)
        Spacer(modifier = Modifier.weight(1f))
        Text(text = isi, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun KolomCari(nilai: String, onUbah: (String) -> Unit, petunjuk: String) = OutlinedTextField(
    value = nilai,
    onValueChange = onUbah,
    singleLine = true,
    placeholder = { Text(petunjuk) },
    leadingIcon = { Icon(Icons.Default.Search, null) },
    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)
)

@Composable
fun BannerSimulasi() = Card(Modifier.fillMaxWidth().padding(16.dp, 8.dp)) {
    Text(stringResource(R.string.simulasi), Modifier.padding(12.dp), style = MaterialTheme.typography.bodySmall)
}

@Composable
fun ChipStatus(status: String) {
    val warna = when (status) {
        "SELESAI" -> Color(0xFF2E7D32)
        "DITOLAK", "DIBATALKAN" -> Color(0xFFC62828)
        "DIPROSES" -> Color(0xFF1565C0)
        else -> Color(0xFFEF6C00)
    }
    Text(labelStatus(status), color = warna, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelLarge)
}

@Composable
fun BilahNavigasi(admin: Boolean, ruteAktif: String, onPilih: (String) -> Unit) {
    data class Tab(val rute: String, val label: String, val ikon: ImageVector)
    val tab = if (admin) listOf(
        Tab(DestinasiHomeAdmin.route, "Game", Icons.Default.SportsEsports),
        Tab(DestinasiPesananAdmin.route, "Pesanan", Icons.Default.Receipt),
        Tab(DestinasiPengguna.route, "Pengguna", Icons.Default.People),
        Tab(DestinasiProfil.route, "Profil", Icons.Default.Person)
    ) else listOf(
        Tab(DestinasiHome.route, "Beranda", Icons.Default.Home),
        Tab(DestinasiRiwayat.route, "Riwayat", Icons.Default.History),
        Tab(DestinasiStruk.route, "Struk", Icons.Default.Description),
        Tab(DestinasiProfil.route, "Profil", Icons.Default.Person)
    )
    NavigationBar {
        tab.forEach { t ->
            NavigationBarItem(
                selected = ruteAktif == t.rute,
                onClick = { onPilih(t.rute) },
                icon = { Icon(t.ikon, contentDescription = null) },
                label = { Text(t.label) }
            )
        }
    }
}

// Menampilkan pesan sekali lewat Snackbar (SRS 4.1)
@Composable
fun EfekPesan(pesan: String?, host: SnackbarHostState, onSelesai: () -> Unit) {
    LaunchedEffect(pesan) { if (pesan != null) { host.showSnackbar(pesan); onSelesai() } }
}