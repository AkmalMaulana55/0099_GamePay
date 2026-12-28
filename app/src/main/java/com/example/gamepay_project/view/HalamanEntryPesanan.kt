package com.example.gamepay_project.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gamepay_project.R
import com.example.gamepay_project.penyimpanan.rupiah
import com.example.gamepay_project.uicontroller.route.DestinasiEntryPesanan
import com.example.gamepay_project.viewmodel.EntryPesananViewModel
import com.example.gamepay_project.viewmodel.PenyediaViewModel
import com.example.gamepay_project.viewmodel.StatusUi
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntryPesananScreen(
    navigateToDetailPesanan: (Int) -> Unit,
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EntryPesananViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val coroutineScope = rememberCoroutineScope()
    Scaffold(
        modifier = modifier,
        topBar = {
            GamePayTopAppBar(
                title = stringResource(DestinasiEntryPesanan.titleRes),
                canNavigateBack = true,
                navigateUp = navigateBack
            )
        }
    ) { innerPadding ->
        Column(
            Modifier.padding(innerPadding).verticalScroll(rememberScrollState()).padding(dimensionResource(R.dimen.padding_medium)),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_medium))
        ) {
            when (val s = viewModel.statusPaket) {
                is StatusUi.Loading -> LoadingScreen(Modifier.fillMaxWidth().height(120.dp))
                is StatusUi.Error -> Text(s.pesan, color = MaterialTheme.colorScheme.error)
                is StatusUi.Success -> Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(dimensionResource(R.dimen.padding_medium))) {
                        BarisDetailData("Paket", s.data.namaPaket)
                        BarisDetailData("Jumlah", s.data.jumlah.toString())
                        BarisDetailData("Total", rupiah(s.data.harga))
                    }
                }
            }
            OutlinedTextField(
                value = viewModel.idAkun, onValueChange = viewModel::ubahIdAkun,
                label = { Text("ID Akun Game (5-20 huruf/angka)") }, singleLine = true, modifier = Modifier.fillMaxWidth()
            )
            viewModel.pesanGalat?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            BannerSimulasi()
            Button(
                onClick = { coroutineScope.launch { viewModel.buatPesanan()?.let(navigateToDetailPesanan) } },
                enabled = viewModel.isEntryValid && !viewModel.sedangProses,
                shape = MaterialTheme.shapes.small, modifier = Modifier.fillMaxWidth()
            ) { Text("Buat Pesanan") }
        }
    }
}