package com.example.gamepay_project.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.gamepay_project.modeldata.DetailGame
import com.example.gamepay_project.modeldata.UIStateGame
import com.example.gamepay_project.modeldata.pesanGalat
import com.example.gamepay_project.modeldata.toDataGame
import com.example.gamepay_project.repositori.RepositoryGame
import java.io.IOException

class EntryGameViewModel(private val repositoryGame: RepositoryGame) : ViewModel() {
    var uiStateGame by mutableStateOf(UIStateGame())
        private set
    var pesanGalat by mutableStateOf<String?>(null)
        private set

    /* Fungsi untuk memvalidasi input */
    private fun validasiInput(uiState: DetailGame = uiStateGame.detailGame): Boolean {
        return with(uiState) { nama.isNotBlank() && developer.isNotBlank() && kategori.isNotBlank() }
    }

    fun updateUiState(detailGame: DetailGame) {
        uiStateGame = UIStateGame(detailGame = detailGame, isEntryValid = validasiInput(detailGame))
        pesanGalat = null
    }

    /* Fungsi untuk menyimpan data yang di-entry; true bila sukses */
    suspend fun addGame(): Boolean {
        if (!validasiInput()) return false
        return try {
            val respon = repositoryGame.postDataGame(uiStateGame.detailGame.toDataGame())
            if (respon.isSuccessful) true else { pesanGalat = respon.pesanGalat(); false }
        } catch (e: IOException) {
            pesanGalat = "Tidak dapat terhubung ke server"; false
        }
    }
}