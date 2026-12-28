package com.example.gamepay_project.viewmodel

import android.util.Patterns
import androidx.compose.runtime.*
import androidx.lifecycle.*
import kotlinx.coroutines.launch
import java.io.IOException
import com.example.gamepay_project.modeldata.*
import com.example.gamepay_project.repositori.*
import com.example.gamepay_project.uicontroller.route.*

class PaketAdminViewModel(saved: SavedStateHandle, private val repo: RepositoryPaket) : ViewModel() {
    private val idGame: Int = checkNotNull(saved[DestinasiPaketAdmin.itemIdArg])
    var listPaket: StatusUi<List<DataPaket>> by mutableStateOf(StatusUi.Loading)
        private set
    var kataKunci by mutableStateOf("")
        private set
    var pesan by mutableStateOf<String?>(null)
        private set

    fun ubahKataKunci(v: String) { kataKunci = v; muat() }
    fun muat() = viewModelScope.launch {
        listPaket = muatData { repo.getDataPaket(idGame, kataKunci.ifBlank { null }) }
    }
    fun hapus(id: Int) = viewModelScope.launch {
        try {
            val r = repo.hapusSatuPaket(id)
            if (r.isSuccessful) { pesan = null; muat() } else pesan = r.pesanGalat()
        } catch (e: IOException) { pesan = "Tidak dapat terhubung ke server" }
    }
}

// Dasar untuk form tambah/ubah
abstract class FormViewModel : ViewModel() {
    var pesanGalat by mutableStateOf<String?>(null)
        protected set
    var sedangProses by mutableStateOf(false)
        private set

    protected suspend fun kirim(aksi: suspend () -> ResponTulis): Boolean {
        if (sedangProses) return false
        sedangProses = true
        return try {
            val r = aksi()
            if (!r.isSuccessful) pesanGalat = r.pesanGalat()
            r.isSuccessful
        } catch (e: IOException) {
            pesanGalat = "Tidak dapat terhubung ke server"; false
        } finally { sedangProses = false }
    }
}

private fun DetailPaket.valid() = namaPaket.isNotBlank() &&
    (jumlah.toIntOrNull() ?: 0) > 0 && (harga.toIntOrNull() ?: 0) > 0

class EntryPaketViewModel(saved: SavedStateHandle, private val repo: RepositoryPaket) : FormViewModel() {
    private val idGame: Int = checkNotNull(saved[DestinasiEntryPaket.itemIdArg])
    var form by mutableStateOf(DetailPaket())
        private set
    val valid get() = form.valid()
    fun ubah(d: DetailPaket) { form = d; pesanGalat = null }
    suspend fun simpan() = valid && kirim { repo.postDataPaket(form.copy(gameId = idGame).toDataPaket()) }
}

class EditPaketViewModel(saved: SavedStateHandle, private val repo: RepositoryPaket) : FormViewModel() {
    private val idPaket: Int = checkNotNull(saved[DestinasiEditPaket.itemIdArg])
    var form by mutableStateOf(DetailPaket())
        private set
    val valid get() = form.valid()

    init {
        viewModelScope.launch {
            runCatching { repo.getSatuPaket(idPaket) }
                .onSuccess { form = it.toDetailPaket() }
                .onFailure { pesanGalat = "Gagal memuat data" }
        }
    }
    fun ubah(d: DetailPaket) { form = d; pesanGalat = null }
    suspend fun simpan() = valid && kirim { repo.editSatuPaket(idPaket, form.toDataPaket()) }
}

class PenggunaViewModel(private val repo: RepositoryUser) : ViewModel() {
    var listUser: StatusUi<List<DataUser>> by mutableStateOf(StatusUi.Loading)
        private set
    var kataKunci by mutableStateOf("")
        private set
    var pesan by mutableStateOf<String?>(null)
        private set

    fun ubahKataKunci(v: String) { kataKunci = v; muat() }
    fun muat() = viewModelScope.launch {
        listUser = muatData { repo.getDataUser(kataKunci.ifBlank { null }) }
    }
    fun hapus(id: Int) = viewModelScope.launch {
        try {
            val r = repo.hapusSatuUser(id)
            if (r.isSuccessful) { pesan = null; muat() } else pesan = r.pesanGalat()
        } catch (e: IOException) { pesan = "Tidak dapat terhubung ke server" }
    }
}

class EntryPenggunaViewModel(private val repo: RepositoryUser) : FormViewModel() {
    var form by mutableStateOf(DetailUser())
        private set
    val valid get() = form.nama.isNotBlank() && form.noHp.isNotBlank() &&
        Patterns.EMAIL_ADDRESS.matcher(form.email).matches() && form.password.length >= 8
    fun ubah(d: DetailUser) { form = d; pesanGalat = null }
    suspend fun simpan() = valid && kirim { repo.postDataUser(form.toRequestUser()) }
}

class EditPenggunaViewModel(saved: SavedStateHandle, private val repo: RepositoryUser) : FormViewModel() {
    private val idUser: Int = checkNotNull(saved[DestinasiEditPengguna.itemIdArg])
    var form by mutableStateOf(DetailUser())
        private set
    val valid get() = form.nama.isNotBlank() && form.noHp.isNotBlank() &&
        (form.password.isEmpty() || form.password.length >= 8)

    init {
        viewModelScope.launch {
            runCatching { repo.getSatuUser(idUser) }
                .onSuccess { form = it.toDetailUser() }
                .onFailure { pesanGalat = "Gagal memuat data" }
        }
    }
    fun ubah(d: DetailUser) { form = d; pesanGalat = null }
    suspend fun simpan() = valid && kirim { repo.editSatuUser(idUser, form.toRequestUser()) }
}
