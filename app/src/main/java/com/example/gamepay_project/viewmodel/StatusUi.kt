package com.example.gamepay_project.viewmodel

import kotlinx.coroutines.CancellationException
import retrofit2.HttpException
import java.io.IOException

sealed interface StatusUi<out T> {
    data class Success<T>(val data: T) : StatusUi<T>
    data class Error(val pesan: String) : StatusUi<Nothing>
    object Loading : StatusUi<Nothing>
}

// Membungkus pemanggilan repository: galat jaringan jadi status Error, aplikasi tidak crash (SRS 5.4)
suspend fun <T> muatData(ambil: suspend () -> T): StatusUi<T> = try {
    StatusUi.Success(ambil())
} catch (e: CancellationException) {
    throw e
} catch (e: IOException) {
    StatusUi.Error("Tidak dapat terhubung ke server. Periksa koneksi.")
} catch (e: HttpException) {
    StatusUi.Error("Terjadi kesalahan (${e.code()})")
} catch (e: Exception) {
    StatusUi.Error(e.message ?: "Terjadi kesalahan")
}