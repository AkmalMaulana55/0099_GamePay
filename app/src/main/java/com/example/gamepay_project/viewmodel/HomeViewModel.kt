package com.example.gamepay_project.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gamepay_project.modeldata.DataGame
import com.example.gamepay_project.repositori.RepositoryGame
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class HomeViewModel(private val repositoryGame: RepositoryGame) : ViewModel() {
    var listGame: StatusUi<List<DataGame>> by mutableStateOf(StatusUi.Loading)
        private set
    var kataKunci by mutableStateOf("")
        private set
    private var pekerjaan: Job? = null

    init { loadGame() }

    fun ubahKataKunci(nilai: String) {
        kataKunci = nilai
        pekerjaan?.cancel()
        pekerjaan = viewModelScope.launch { delay(400); loadGame() } // tunda 400 ms agar tidak spam request
    }

    fun loadGame() {
        viewModelScope.launch {
            listGame = StatusUi.Loading
            listGame = muatData { repositoryGame.getDataGame(kataKunci.ifBlank { null }) }
        }
    }
}