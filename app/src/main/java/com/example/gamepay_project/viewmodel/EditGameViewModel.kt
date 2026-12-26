package com.example.gamepay_project.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gamepay_project.modeldata.DetailGame
import com.example.gamepay_project.modeldata.UIStateGame
import com.example.gamepay_project.modeldata.pesanGalat
import com.example.gamepay_project.modeldata.toDataGame
import com.example.gamepay_project.modeldata.toUiStateGame
import com.example.gamepay_project.repositori.RepositoryGame
import com.example.gamepay_project.uicontroller.route.DestinasiEditGame
import kotlinx.coroutines.launch
import java.io.IOException

class EditGameViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryGame: RepositoryGame
) : ViewModel() {
    var uiStateGame by mutableStateOf(UIStateGame())
        private set
    var pesanGalat by mutableStateOf<String?>(null)
        private set
    private val idGame: Int = checkNotNull(savedStateHandle[DestinasiEditGame.itemIdArg])

    init {
        viewModelScope.launch {
            runCatching { repositoryGame.getSatuGame(idGame) }
                .onSuccess { uiStateGame = it.toUiStateGame(true) }
                .onFailure { pesanGalat = "Gagal memuat data" }
        }
    }

    fun updateUiState(detailGame: DetailGame) {
        uiStateGame = UIStateGame(detailGame = detailGame, isEntryValid = validasiInput(detailGame))
        pesanGalat = null
    }

    private fun validasiInput(uiState: DetailGame = uiStateGame.detailGame): Boolean {
        return with(uiState) { nama.isNotBlank() && developer.isNotBlank() && kategori.isNotBlank() }
    }

    suspend fun editSatuGame(): Boolean {
        if (!validasiInput(uiStateGame.detailGame)) return false
        return try {
            val respon = repositoryGame.editSatuGame(idGame, uiStateGame.detailGame.toDataGame())
            if (respon.isSuccessful) true else { pesanGalat = respon.pesanGalat(); false }
        } catch (e: IOException) {
            pesanGalat = "Tidak dapat terhubung ke server"; false
        }
    }
}