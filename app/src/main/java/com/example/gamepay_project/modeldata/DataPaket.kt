package com.example.gamepay_project.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DataPaket(
    val id: Int = 0,
    @SerialName("game_id") val gameId: Int,
    @SerialName("nama_paket") val namaPaket: String,
    val jumlah: Int,
    val harga: Int,
    @SerialName("is_active") val isActive: Boolean = true
)

data class UIStatePaket(val detailPaket: DetailPaket = DetailPaket(), val isEntryValid: Boolean = false)

// jumlah dan harga berupa String karena berasal dari kolom input
data class DetailPaket(
    val id: Int = 0, val gameId: Int = 0, val namaPaket: String = "",
    val jumlah: String = "", val harga: String = "", val isActive: Boolean = true
)

fun DetailPaket.toDataPaket(): DataPaket = DataPaket(
    id = id, gameId = gameId, namaPaket = namaPaket.trim(),
    jumlah = jumlah.toIntOrNull() ?: 0, harga = harga.toIntOrNull() ?: 0, isActive = isActive
)

fun DataPaket.toDetailPaket(): DetailPaket = DetailPaket(
    id = id, gameId = gameId, namaPaket = namaPaket,
    jumlah = jumlah.toString(), harga = harga.toString(), isActive = isActive
)

fun DataPaket.toUiStatePaket(isEntryValid: Boolean = false) = UIStatePaket(toDetailPaket(), isEntryValid)