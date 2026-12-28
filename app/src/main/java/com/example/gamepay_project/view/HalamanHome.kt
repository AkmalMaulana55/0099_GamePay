package com.example.gamepay_project.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gamepay_project.R
import com.example.gamepay_project.modeldata.DataGame
import com.example.gamepay_project.uicontroller.route.DestinasiHome
import com.example.gamepay_project.viewmodel.HomeViewModel
import com.example.gamepay_project.viewmodel.PenyediaViewModel
import com.example.gamepay_project.viewmodel.StatusUi

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navigateToDetailGame: (Int) -> Unit,
    bottomBar: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
    Scaffold(
        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            GamePayTopAppBar(
                title = stringResource(DestinasiHome.titleRes),
                canNavigateBack = false,
                scrollBehavior = scrollBehavior
            )
        },
        bottomBar = bottomBar
    ) { innerPadding ->
        Column(Modifier.padding(innerPadding).fillMaxSize()) {
            BannerSimulasi()
            KolomCari(viewModel.kataKunci, viewModel::ubahKataKunci, "Cari nama atau kategori game")
            HomeBody(
                statusGame = viewModel.listGame, onGameClick = navigateToDetailGame,
                retryAction = viewModel::loadGame, modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
fun HomeBody(
    statusGame: StatusUi<List<DataGame>>,
    onGameClick: (Int) -> Unit,
    retryAction: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = modifier) {
        when (statusGame) {
            is StatusUi.Loading -> LoadingScreen(modifier = Modifier.fillMaxSize())
            is StatusUi.Success ->
                if (statusGame.data.isEmpty()) Text("Game tidak ditemukan", Modifier.padding(16.dp))
                else DaftarGame(
                    itemGame = statusGame.data,
                    onGameClick = { onGameClick(it.id) },
                    modifier = Modifier.fillMaxWidth()
                )
            is StatusUi.Error -> ErrorScreen(pesan = statusGame.pesan, retryAction = retryAction, modifier = Modifier.fillMaxSize())
        }
    }
}

@Composable
fun DaftarGame(itemGame: List<DataGame>, onGameClick: (DataGame) -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(items = itemGame, key = { it.id }) { game ->
            ItemGame(
                game = game,
                modifier = Modifier
                    .padding(dimensionResource(id = R.dimen.padding_small))
                    .clickable { onGameClick(game) }
            )
        }
    }
}

@Composable
fun ItemGame(game: DataGame, modifier: Modifier = Modifier) {
    Card(modifier = modifier, elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)) {
        Column(
            Modifier.padding(dimensionResource(id = R.dimen.padding_large)),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.padding_small))
        ) {
            Text(game.nama + if (!game.isActive) " (nonaktif)" else "", style = MaterialTheme.typography.titleLarge)
            Text("${game.kategori} - ${game.developer}", style = MaterialTheme.typography.titleMedium)
        }
    }
}