package com.example.gamepay_project.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gamepay_project.modeldata.DataGame
import com.example.gamepay_project.modeldata.pesanGalat
import com.example.gamepay_project.repositori.RepositoryGame
import com.example.gamepay_project.uicontroller.route.DestinasiDetailGameAdmin
import kotlinx.coroutines.launch
import java.io.IOException

class DetailGameAdminViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryGame: RepositoryGame
) : ViewModel() {
    private val idGame: Int = checkNotNull(savedStateHandle[DestinasiDetailGameAdmin.itemIdArg])
    var statusUIDetail: StatusUi<DataGame> by mutableStateOf(StatusUi.Loading)
        private set
    var pesanGalat by mutableStateOf<String?>(null)
        private set

    init { getSatuGame() }

    fun getSatuGame() { viewModelScope.launch { statusUIDetail = muatData { repositoryGame.getSatuGame(idGame) } } }

    /* true bila sukses; bila ditolak server (mis. game sudah punya transaksi) pesannya masuk ke pesanGalat */
    suspend fun hapusSatuGame(): Boolean = try {
        val respon = repositoryGame.hapusSatuGame(idGame)
        if (respon.isSuccessful) true else { pesanGalat = respon.pesanGalat(); false }
    } catch (e: IOException) {
        pesanGalat = "Tidak dapat terhubung ke server"; false
    }
}