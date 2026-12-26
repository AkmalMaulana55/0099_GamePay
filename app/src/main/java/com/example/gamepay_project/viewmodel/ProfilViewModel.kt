package com.example.gamepay_project.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gamepay_project.modeldata.DataUser
import com.example.gamepay_project.modeldata.RequestProfil
import com.example.gamepay_project.modeldata.pesanGalat
import com.example.gamepay_project.repositori.RepositoryAuth
import com.example.gamepay_project.repositori.RepositoryUser
import kotlinx.coroutines.launch
import java.io.IOException

class ProfilViewModel(
    private val repositoryUser: RepositoryUser,
    private val repositoryAuth: RepositoryAuth
) : ViewModel() {
    var statusProfil: StatusUi<DataUser> by mutableStateOf(StatusUi.Loading)
        private set
    var pesan: String? by mutableStateOf(null)
        private set

    init { muat() }

    fun muat() { viewModelScope.launch { statusProfil = muatData { repositoryUser.getProfil() } } }
    fun pesanDitampilkan() { pesan = null }

    fun simpan(nama: String, noHp: String, passLama: String, passBaru: String) {
        pesan = when {
            nama.isBlank() || noHp.isBlank() -> "Nama dan nomor HP wajib diisi"
            passBaru.isNotBlank() && passLama.isBlank() -> "Password lama wajib diisi"
            passBaru.isNotBlank() && passBaru.length < 8 -> "Password baru minimal 8 karakter"
            else -> null
        }
        if (pesan != null) return
        viewModelScope.launch {
            try {
                val respon = repositoryUser.editProfil(
                    RequestProfil(nama.trim(), noHp.trim(), passLama.ifBlank { null }, passBaru.ifBlank { null })
                )
                if (respon.isSuccessful) { pesan = "Profil diperbarui"; muat() } else pesan = respon.pesanGalat()
            } catch (e: IOException) {
                pesan = "Tidak dapat terhubung ke server"
            }
        }
    }

    suspend fun logout() = repositoryAuth.logout()
}