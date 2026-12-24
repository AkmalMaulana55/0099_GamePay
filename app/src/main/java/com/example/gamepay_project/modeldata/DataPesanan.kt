package com.example.gamepay_project.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DataPesanan(
    val id: Int,
    @SerialName("user_id") val userId: Int = 0,
    @SerialName("paket_id") val paketId: Int = 0,
    @SerialName("id_akun_game") val idAkunGame: String,
    val total: Int,
    @SerialName("bukti_path") val buktiPath: String? = null,
    val status: String,
    @SerialName("alasan_tolak") val alasanTolak: String? = null,
    @SerialName("created_at") val createdAt: String = "",
    @SerialName("nama_pelanggan") val namaPelanggan: String? = null,
    @SerialName("nama_paket") val namaPaket: String? = null,
    val jumlah: Int? = null,
    @SerialName("nama_game") val namaGame: String? = null
) {
    val nomor: String get() = "GP-" + id.toString().padStart(6, '0')
}

@Serializable
data class RequestPesanan(
    @SerialName("paket_id") val paketId: Int,
    @SerialName("id_akun_game") val idAkunGame: String
)

@Serializable
data class RequestAkun(
    @SerialName("id_akun_game") val idAkunGame: String
)

@Serializable
data class RequestStatus(
    val status: String,
    @SerialName("alasan_tolak") val alasanTolak: String? = null
)

val DAFTAR_STATUS = listOf(
    "MENUNGGU_PEMBAYARAN",
    "MENUNGGU_VERIFIKASI",
    "DIPROSES",
    "SELESAI",
    "DITOLAK",
    "DIBATALKAN"
)

val STATUS_AKHIR = listOf("SELESAI", "DITOLAK", "DIBATALKAN")

fun labelStatus(s: String) =
    s.replace('_', ' ').lowercase().replaceFirstChar { it.uppercase() }