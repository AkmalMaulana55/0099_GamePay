package com.example.gamepay_project.viewmodel

import android.content.Context
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gamepay_project.modeldata.DataPesanan
import com.example.gamepay_project.modeldata.ResponTulis
import com.example.gamepay_project.modeldata.pesanGalat
import com.example.gamepay_project.penyimpanan.PenyimpananFile
import com.example.gamepay_project.repositori.RepositoryPesanan
import com.example.gamepay_project.uicontroller.route.DestinasiDetailPesanan
import kotlinx.coroutines.launch
import java.io.File
import java.io.IOException

class DetailPesananViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryPesanan: RepositoryPesanan
) : ViewModel() {
    private val idPesanan: Int = checkNotNull(savedStateHandle[DestinasiDetailPesanan.itemIdArg])
    var statusPesanan: StatusUi<DataPesanan> by mutableStateOf(StatusUi.Loading)
        private set
    var buktiLokal: File? by mutableStateOf(null)
        private set
    var pesan: String? by mutableStateOf(null)
        private set
    var sedangProses by mutableStateOf(false)
        private set
    var sudahDihapus by mutableStateOf(false)
        private set

    init { muat() }

    fun muat() { viewModelScope.launch { statusPesanan = muatData { repositoryPesanan.getSatuPesanan(idPesanan) } } }
    fun pesanDitampilkan() { pesan = null }

    fun pilihBukti(context: Context, uri: Uri) { // validasi, lalu salin ke penyimpanan internal
        PenyimpananFile.validasiGambar(context, uri)?.let { pesan = it; return }
        buktiLokal = PenyimpananFile.salinBukti(context, uri, idPesanan)
    }

    fun kirimBukti() {
        val file = buktiLokal ?: run { pesan = "Pilih bukti pembayaran dulu"; return }
        jalankan("Bukti terkirim, menunggu verifikasi") { repositoryPesanan.kirimBukti(idPesanan, file) }
    }

    fun ubahIdAkun(akun: String) {
        if (!REGEX_AKUN.matches(akun)) { pesan = "ID akun game wajib 5-20 karakter huruf/angka"; return }
        jalankan("ID akun diperbarui") { repositoryPesanan.editAkunPesanan(idPesanan, akun) }
    }

    fun batalkan() = jalankan("Pesanan dibatalkan") { repositoryPesanan.ubahStatus(idPesanan, "DIBATALKAN") }
    fun setujui() = jalankan("Pesanan diproses") { repositoryPesanan.ubahStatus(idPesanan, "DIPROSES") }
    fun selesai() = jalankan("Pesanan selesai") { repositoryPesanan.ubahStatus(idPesanan, "SELESAI") }
    fun tolak(alasan: String) {
        if (alasan.isBlank()) { pesan = "Alasan penolakan wajib diisi"; return }
        jalankan("Pesanan ditolak") { repositoryPesanan.ubahStatus(idPesanan, "DITOLAK", alasan.trim()) }
    }

    fun hapus() {
        if (sedangProses) return
        viewModelScope.launch {
            sedangProses = true
            try {
                val respon = repositoryPesanan.hapusPesanan(idPesanan)
                if (respon.isSuccessful) sudahDihapus = true else pesan = respon.pesanGalat()
            } catch (e: IOException) {
                pesan = "Tidak dapat terhubung ke server"
            } finally {
                sedangProses = false
            }
        }
    }

    fun simpanStruk(context: Context) { // hanya saat status SELESAI
        val pesanan = (statusPesanan as? StatusUi.Success)?.data ?: return
        pesan = runCatching { PenyimpananFile.simpanStruk(context, pesanan) }
            .fold({ "Struk tersimpan: ${it.name}" }, { "Gagal menyimpan struk" })
    }

    private fun jalankan(pesanSukses: String, aksi: suspend () -> ResponTulis) {
        if (sedangProses) return
        viewModelScope.launch {
            sedangProses = true
            try {
                val respon = aksi()
                if (respon.isSuccessful) { pesan = pesanSukses; muat() } else pesan = respon.pesanGalat()
            } catch (e: IOException) {
                pesan = "Tidak dapat terhubung ke server"
            } finally {
                sedangProses = false
            }
        }
    }
}