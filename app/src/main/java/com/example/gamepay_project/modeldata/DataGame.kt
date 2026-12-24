package com.example.gamepay_project.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DataGame(
    val id: Int = 0,
    val nama: String,
    val developer: String,
    val kategori: String,
    val deskripsi: String? = null,
    @SerialName("is_active") val isActive: Boolean = true
)

data class UIStateGame(
    val detailGame: DetailGame = DetailGame(),
    val isEntryValid: Boolean = false
)

data class DetailGame(
    val id: Int = 0,
    val nama: String = "",
    val developer: String = "",
    val kategori: String = "",
    val deskripsi: String = "",
    val isActive: Boolean = true
)

fun DetailGame.toDataGame(): DataGame = DataGame(
    id = id, nama = nama.trim(), developer = developer.trim(),
    kategori = kategori.trim(), deskripsi = deskripsi, isActive = isActive
)

fun DataGame.toDetailGame(): DetailGame = DetailGame(
    id = id, nama = nama, developer = developer, kategori = kategori,
    deskripsi = deskripsi.orEmpty(), isActive = isActive
)

fun DataGame.toUiStateGame(isEntryValid: Boolean = false): UIStateGame = UIStateGame(
    detailGame = this.toDetailGame(), isEntryValid = isEntryValid
)