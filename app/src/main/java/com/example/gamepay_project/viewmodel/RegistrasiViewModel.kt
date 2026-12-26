package com.example.gamepay_project.viewmodel

import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.gamepay_project.modeldata.RequestRegister
import com.example.gamepay_project.modeldata.pesanGalat
import com.example.gamepay_project.repositori.RepositoryAuth
import java.io.IOException

class RegisterViewModel(private val repositoryAuth: RepositoryAuth) : ViewModel() {
    var nama by mutableStateOf("")
        private set
    var email by mutableStateOf("")
        private set
    var noHp by mutableStateOf("")
        private set
    var password by mutableStateOf("")
        private set
    var pesanGalat by mutableStateOf<String?>(null)
        private set
    var sedangProses by mutableStateOf(false)
        private set

    fun ubahNama(v: String) { nama = v; pesanGalat = null }
    fun ubahEmail(v: String) { email = v; pesanGalat = null }
    fun ubahNoHp(v: String) { noHp = v; pesanGalat = null }
    fun ubahPassword(v: String) { password = v; pesanGalat = null }

    suspend fun daftar(): Boolean {
        pesanGalat = when {
            nama.isBlank() || email.isBlank() || noHp.isBlank() || password.isBlank() -> "Semua field wajib diisi"
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Format email tidak valid"
            password.length < 8 -> "Password minimal 8 karakter"
            else -> null
        }
        if (pesanGalat != null || sedangProses) return false
        sedangProses = true
        return try {
            val respon = repositoryAuth.register(RequestRegister(nama.trim(), email.trim(), noHp.trim(), password))
            if (respon.isSuccessful) true else { pesanGalat = respon.pesanGalat(); false }
        } catch (e: IOException) {
            pesanGalat = "Tidak dapat terhubung ke server"; false
        } finally {
            sedangProses = false
        }
    }
}