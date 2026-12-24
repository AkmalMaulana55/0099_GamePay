package com.example.gamepay_project.penyimpanan

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

private val Context.dataStoreSesi by preferencesDataStore("sesi_gamepay")

class PenyimpananSesi(private val context: Context) {
    private val ACCESS = stringPreferencesKey("access")
    private val REFRESH = stringPreferencesKey("refresh")
    private val PERAN = stringPreferencesKey("peran")
    private val NAMA = stringPreferencesKey("nama")

    suspend fun simpan(access: String, refresh: String, peran: String, nama: String) {
        context.dataStoreSesi.edit {
            it[ACCESS] = access
            it[REFRESH] = refresh
            it[PERAN] = peran
            it[NAMA] = nama
        }
    }

    suspend fun simpanAccess(access: String) {
        context.dataStoreSesi.edit { it[ACCESS] = access }
    }

    suspend fun accessToken(): String? = context.dataStoreSesi.data.first()[ACCESS]
    suspend fun refreshToken(): String? = context.dataStoreSesi.data.first()[REFRESH]
    suspend fun peran(): String? = context.dataStoreSesi.data.first()[PERAN]
    suspend fun hapus() {
        context.dataStoreSesi.edit { it.clear() }
    }
}