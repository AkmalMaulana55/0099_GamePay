package com.example.gamepay_project.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gamepay_project.modeldata.DataGame
import com.example.gamepay_project.modeldata.DataPaket
import com.example.gamepay_project.repositori.RepositoryGame
import com.example.gamepay_project.repositori.RepositoryPaket
import com.example.gamepay_project.uicontroller.route.DestinasiDetailGame
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class DetailGameViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryGame: RepositoryGame,
    private val repositoryPaket: RepositoryPaket
) : ViewModel() {
    private val idGame: Int = checkNotNull(savedStateHandle[DestinasiDetailGame.itemIdArg])
    var statusGame: StatusUi<DataGame> by mutableStateOf(StatusUi.Loading)
        private set
    var listPaket: StatusUi<List<DataPaket>> by mutableStateOf(StatusUi.Loading)
        private set
    var kataKunci by mutableStateOf("")
        private set
    private var pekerjaan: Job? = null

    init { muat() }

    fun ubahKataKunci(nilai: String) {
        kataKunci = nilai
        pekerjaan?.cancel()
        pekerjaan = viewModelScope.launch { delay(400); muatPaket() }
    }

    fun muat() {
        viewModelScope.launch {
            statusGame = muatData { repositoryGame.getSatuGame(idGame) }
            muatPaket()
        }
    }

    private suspend fun muatPaket() {
        listPaket = muatData { repositoryPaket.getDataPaket(idGame, kataKunci.ifBlank { null }) }
    }
}