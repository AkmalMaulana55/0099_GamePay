package com.example.gamepay_project.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gamepay_project.modeldata.DataPesanan
import com.example.gamepay_project.modeldata.pesanGalat
import com.example.gamepay_project.repositori.RepositoryPesanan
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.io.IOException

class RiwayatViewModel(private val repositoryPesanan: RepositoryPesanan) : ViewModel() {
    var listPesanan: StatusUi<List<DataPesanan>> by mutableStateOf(StatusUi.Loading)
        private set
    var kataKunci by mutableStateOf("")
        private set
    var filterStatus: String? by mutableStateOf(null)
        private set
    var pesan: String? by mutableStateOf(null)
        private set
    private var pekerjaan: Job? = null

    init { muat() }

    fun ubahKataKunci(nilai: String) {
        kataKunci = nilai
        pekerjaan?.cancel()
        pekerjaan = viewModelScope.launch { delay(400); muat() }
    }

    fun ubahFilter(status: String?) { filterStatus = status; muat() }

    fun muat() {
        viewModelScope.launch {
            listPesanan = StatusUi.Loading
            listPesanan = muatData { repositoryPesanan.getDataPesanan(kataKunci.ifBlank { null }, filterStatus) }
        }
    }

    fun hapus(id: Int) {
        viewModelScope.launch {
            try {
                val respon = repositoryPesanan.hapusPesanan(id)
                if (respon.isSuccessful) { pesan = "Pesanan dihapus"; muat() } else pesan = respon.pesanGalat()
            } catch (e: IOException) {
                pesan = "Tidak dapat terhubung ke server"
            }
        }
    }

    fun pesanDitampilkan() { pesan = null }
}