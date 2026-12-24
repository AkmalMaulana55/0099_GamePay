package com.example.gamepay_project.repositori

import com.example.gamepay_project.apiservice.ServiceApiGamePay
import com.example.gamepay_project.modeldata.DataUser
import com.example.gamepay_project.modeldata.RequestProfil
import com.example.gamepay_project.modeldata.RequestUser
import com.example.gamepay_project.modeldata.ResponTulis
import java.io.IOException

interface RepositoryUser {
    suspend fun getDataUser(q: String? = null): List<DataUser>
    suspend fun getSatuUser(id: Int): DataUser
    suspend fun postDataUser(data: RequestUser): ResponTulis
    suspend fun editSatuUser(id: Int, data: RequestUser): ResponTulis
    suspend fun hapusSatuUser(id: Int): ResponTulis
    suspend fun getProfil(): DataUser
    suspend fun editProfil(data: RequestProfil): ResponTulis
}

class JaringanRepositoryUser(private val service: ServiceApiGamePay) : RepositoryUser {
    override suspend fun getDataUser(q: String?) = service.getUser(q).data.orEmpty()
    // API tidak punya GET /users/:id, jadi diambil dari daftar
    override suspend fun getSatuUser(id: Int): DataUser =
        service.getUser(null).data.orEmpty().firstOrNull { it.id == id } ?: throw IOException("Data tidak ditemukan")
    override suspend fun postDataUser(data: RequestUser) = service.postUser(data)
    override suspend fun editSatuUser(id: Int, data: RequestUser) = service.editSatuUser(id, data)
    override suspend fun hapusSatuUser(id: Int) = service.hapusSatuUser(id)
    override suspend fun getProfil(): DataUser = service.getProfil().data ?: throw IOException("Data tidak ditemukan")
    override suspend fun editProfil(data: RequestProfil) = service.editProfil(data)
}