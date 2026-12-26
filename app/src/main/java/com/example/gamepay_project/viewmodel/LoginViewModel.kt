package com.example.gamepay_project.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.gamepay_project.modeldata.pesanGalat
import com.example.gamepay_project.repositori.RepositoryAuth
import java.io.IOException

class LoginViewModel(private val repositoryAuth: RepositoryAuth) : ViewModel() {
    var email by mutableStateOf("")
        private set
    var password by mutableStateOf("")
        private set
    var pesanGalat by mutableStateOf<String?>(null)
        private set
    var sedangProses by mutableStateOf(false)
        private set

    fun ubahEmail(nilai: String) { email = nilai; pesanGalat = null }
    fun ubahPassword(nilai: String) { password = nilai; pesanGalat = null }

    /* Mengembalikan peran (ADMIN/PELANGGAN) bila sukses, null bila gagal */
    suspend fun login(): String? {
        if (email.isBlank() || password.isBlank()) { pesanGalat = "Email dan password wajib diisi"; return null }
        if (sedangProses) return null // cegah tekan berulang
        sedangProses = true
        return try {
            val respon = repositoryAuth.login(email.trim(), password)
            val user = respon.body()?.data?.user
            if (respon.isSuccessful && user != null) user.role else { pesanGalat = respon.pesanGalat(); null }
        } catch (e: IOException) {
            pesanGalat = "Tidak dapat terhubung ke server"; null
        } finally {
            sedangProses = false
        }
    }
}