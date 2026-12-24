package com.example.gamepay_project.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DataUser(
    val id: Int = 0,
    val nama: String,
    val email: String = "",
    @SerialName("no_hp") val noHp: String = "",
    val role: String = "PELANGGAN",
    @SerialName("is_active") val isActive: Boolean = true
)

@Serializable
data class ResponLogin(
    val accessToken: String,
    val refreshToken: String,
    val user: DataUser
)

@Serializable
data class ResponToken(val accessToken: String)

@Serializable
data class RequestLogin(val email: String, val password: String)

@Serializable
data class RequestRegister(
    val nama: String,
    val email: String,
    @SerialName("no_hp") val noHp: String,
    val password: String
)

@Serializable
data class RequestRefresh(val refreshToken: String)

@Serializable
data class RequestProfil(
    val nama: String,
    @SerialName("no_hp") val noHp: String,
    @SerialName("password_lama") val passwordLama: String? = null,
    @SerialName("password_baru") val passwordBaru: String? = null
)

@Serializable
data class RequestUser(
    val nama: String,
    val email: String? = null,
    @SerialName("no_hp") val noHp: String,
    val password: String? = null,
    val role: String,
    @SerialName("is_active") val isActive: Boolean = true
)

data class UIStateUser(
    val detailUser: DetailUser = DetailUser(),
    val isEntryValid: Boolean = false
)

data class DetailUser(
    val id: Int = 0,
    val nama: String = "",
    val email: String = "",
    val noHp: String = "",
    val password: String = "",
    val role: String = "PELANGGAN",
    val isActive: Boolean = true
)

fun DetailUser.toRequestUser(): RequestUser = RequestUser(
    nama = nama.trim(),
    email = email.trim().ifBlank { null },
    noHp = noHp.trim(),
    password = password.ifBlank { null },
    role = role,
    isActive = isActive
)

fun DataUser.toDetailUser(): DetailUser = DetailUser(id, nama, email, noHp, "", role, isActive)

fun DataUser.toUiStateUser(isEntryValid: Boolean = false) = UIStateUser(toDetailUser(), isEntryValid)