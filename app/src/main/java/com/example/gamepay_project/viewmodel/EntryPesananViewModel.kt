package com.example.gamepay_project.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gamepay_project.modeldata.DataPaket
import com.example.gamepay_project.modeldata.pesanGalat
import com.example.gamepay_project.repositori.RepositoryPaket
import com.example.gamepay_project.repositori.RepositoryPesanan
import com.example.gamepay_project.uicontroller.route.DestinasiEntryPesanan
import kotlinx.coroutines.launch
import java.io.IOException

val REGEX_AKUN = Regex("^[A-Za-z0-9]{5,20}$")

class EntryPesananViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryPaket: RepositoryPaket,
    private val repositoryPesanan: RepositoryPesanan
) : ViewModel() {
    private val idPaket: Int = checkNotNull(savedStateHandle[DestinasiEntryPesanan.itemIdArg])
    var statusPaket: StatusUi<DataPaket> by mutableStateOf(StatusUi.Loading)
        private set
    var idAkun by mutableStateOf("")
        private set
    var pesanGalat by mutableStateOf<String?>(null)
        private set
    var sedangProses by mutableStateOf(false)
        private set
    val isEntryValid: Boolean get() = REGEX_AKUN.matches(idAkun)

    init { viewModelScope.launch { statusPaket = muatData { repositoryPaket.getSatuPaket(idPaket) } } }

    fun ubahIdAkun(nilai: String) { idAkun = nilai; pesanGalat = null }

    /* Mengembalikan id pesanan baru bila sukses */
    suspend fun buatPesanan(): Int? {
        if (!isEntryValid) { pesanGalat = "ID akun game wajib 5-20 karakter huruf/angka"; return null }
        if (sedangProses) return null // anti tekan berulang (SRS 5.2)
        sedangProses = true
        return try {
            val respon = repositoryPesanan.postPesanan(idPaket, idAkun)
            if (respon.isSuccessful) respon.body()?.data?.id else { pesanGalat = respon.pesanGalat(); null }
        } catch (e: IOException) {
            pesanGalat = "Tidak dapat terhubung ke server"; null
        } finally {
            sedangProses = false
        }
    }
}