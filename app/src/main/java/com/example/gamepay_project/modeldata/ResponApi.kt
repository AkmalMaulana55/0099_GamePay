package com.example.gamepay_project.modeldata

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import retrofit2.Response

@Serializable
data class ResponApi<T>(
    val success: Boolean = false,
    val message: String = "",
    val data: T? = null
)

// data apa pun pada operasi tulis (id baru, bukti_path, dll) cukup dibaca id-nya
@Serializable
data class HasilTulis(val id: Int = 0)

typealias ResponTulis = Response<ResponApi<HasilTulis>>

private val jsonGalat = Json { ignoreUnknownKeys = true; isLenient = true }

// Mengambil pesan galat dari body error server
fun Response<*>.pesanGalat(): String {
    val pesan = runCatching {
        jsonGalat.decodeFromString<ResponApi<HasilTulis>>(errorBody()?.string().orEmpty()).message
    }.getOrNull()
    return if (pesan.isNullOrBlank()) "Terjadi kesalahan (${code()})" else pesan
}