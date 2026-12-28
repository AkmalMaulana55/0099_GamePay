package com.example.gamepay_project.view

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.gamepay_project.R
import com.example.gamepay_project.modeldata.labelStatus
import com.example.gamepay_project.ui.theme.Amber
import com.example.gamepay_project.ui.theme.Biru
import com.example.gamepay_project.ui.theme.GarisTepi
import com.example.gamepay_project.ui.theme.Hijau
import com.example.gamepay_project.ui.theme.Merah
import com.example.gamepay_project.ui.theme.PermukaanCekung
import com.example.gamepay_project.ui.theme.PermukaanGelap
import com.example.gamepay_project.ui.theme.TeksDiAtasAmber
import com.example.gamepay_project.ui.theme.TeksRedup
import com.example.gamepay_project.uicontroller.route.DestinasiHome
import com.example.gamepay_project.uicontroller.route.DestinasiHomeAdmin
import com.example.gamepay_project.uicontroller.route.DestinasiPengguna
import com.example.gamepay_project.uicontroller.route.DestinasiPesananAdmin
import com.example.gamepay_project.uicontroller.route.DestinasiProfil
import com.example.gamepay_project.uicontroller.route.DestinasiRiwayat
import com.example.gamepay_project.uicontroller.route.DestinasiStruk

@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        CircularProgressIndicator(color = Amber)
    }
}

@Composable
fun ErrorScreen(pesan: String, retryAction: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = pesan, modifier = Modifier.padding(16.dp), textAlign = TextAlign.Center, color = TeksRedup)
        Button(onClick = retryAction) { Text(stringResource(R.string.coba_lagi)) }
    }
}

@Composable
fun DialogKonfirmasi(onKonfirmasi: () -> Unit, onBatal: () -> Unit, modifier: Modifier = Modifier) {
    AlertDialog(
        onDismissRequest = { /* Do nothing */ },
        title = { Text(stringResource(R.string.perhatian), fontWeight = FontWeight.Bold) },
        text = { Text(stringResource(R.string.tanya_hapus), color = TeksRedup) },
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        containerColor = PermukaanGelap,
        dismissButton = { TextButton(onClick = onBatal) { Text(stringResource(R.string.tidak), color = TeksRedup) } },
        confirmButton = { TextButton(onClick = onKonfirmasi) { Text(stringResource(R.string.ya)) } }
    )
}

@Composable
fun BarisDetailData(label: String, isi: String, modifier: Modifier = Modifier) {
    Row(modifier = modifier) {
        Text(label, color = TeksRedup)
        Spacer(modifier = Modifier.weight(1f))
        Text(text = isi, fontWeight = FontWeight.Bold)
    }
}

// Kolom cari: bulat, latar lebih gelap dari halaman, garis tepi tipis, ikon amber
@Composable
fun KolomCari(nilai: String, onUbah: (String) -> Unit, petunjuk: String) = OutlinedTextField(
    value = nilai,
    onValueChange = onUbah,
    singleLine = true,
    shape = RoundedCornerShape(16.dp),
    placeholder = { Text(petunjuk, color = TeksRedup) },
    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Amber) },
    colors = OutlinedTextFieldDefaults.colors(
        focusedContainerColor = PermukaanCekung,
        unfocusedContainerColor = PermukaanCekung,
        focusedBorderColor = Amber,
        unfocusedBorderColor = GarisTepi
    ),
    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)
)

@Composable
fun BannerSimulasi() = Card(
    modifier = Modifier.fillMaxWidth().padding(16.dp, 8.dp),
    shape = RoundedCornerShape(16.dp),
    border = BorderStroke(1.dp, GarisTepi),
    colors = CardDefaults.cardColors(containerColor = PermukaanGelap)
) {
    Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Default.Info, contentDescription = null, tint = Amber, modifier = Modifier.size(18.dp))
        Spacer(Modifier.size(10.dp))
        Text(stringResource(R.string.simulasi), style = MaterialTheme.typography.bodySmall, color = TeksRedup)
    }
}

// Lencana status seperti "END" pada referensi
@Composable
fun ChipStatus(status: String) {
    val warna = when (status) {
        "SELESAI" -> Hijau
        "DITOLAK", "DIBATALKAN" -> Merah
        "DIPROSES" -> Biru
        else -> Amber
    }
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(warna.copy(alpha = 0.16f))
            .border(1.dp, warna.copy(alpha = 0.45f), RoundedCornerShape(8.dp))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(labelStatus(status), color = warna, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelLarge)
    }
}

// Menu mengambang di bawah tengah: bentuk pil, tab aktif berlatar amber dan menampilkan label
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

    Box(
        modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            shape = CircleShape,
            color = PermukaanGelap,
            border = BorderStroke(1.dp, GarisTepi),
            shadowElevation = 12.dp
        ) {
            Row(
                modifier = Modifier.padding(6.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                tab.forEach { t ->
                    val aktif = ruteAktif == t.rute
                    val latar by animateColorAsState(if (aktif) Amber else Color.Transparent, label = "latarTab")
                    Row(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(latar)
                            .clickable { onPilih(t.rute) }
                            .padding(horizontal = if (aktif) 16.dp else 14.dp, vertical = 12.dp)
                            .animateContentSize(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = t.ikon,
                            contentDescription = t.label,
                            tint = if (aktif) TeksDiAtasAmber else TeksRedup,
                            modifier = Modifier.size(22.dp)
                        )
                        if (aktif) {
                            Text(t.label, color = TeksDiAtasAmber, style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }
            }
        }
    }
}

// Menampilkan pesan sekali lewat Snackbar
@Composable
fun EfekPesan(pesan: String?, host: SnackbarHostState, onSelesai: () -> Unit) {
    LaunchedEffect(pesan) {
        if (pesan != null) {
            host.showSnackbar(pesan)
            onSelesai()
        }
    }
}