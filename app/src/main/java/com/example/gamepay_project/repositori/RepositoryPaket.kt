package com.example.gamepay_project.repositori

import com.example.gamepay_project.apiservice.ServiceApiGamePay
import com.example.gamepay_project.modeldata.DataPaket
import com.example.gamepay_project.modeldata.ResponTulis
import java.io.IOException

interface RepositoryPaket {
    suspend fun getDataPaket(gameId: Int?, q: String? = null): List<DataPaket>
    suspend fun postDataPaket(dataPaket: DataPaket): ResponTulis
    suspend fun getSatuPaket(id: Int): DataPaket
    suspend fun editSatuPaket(id: Int, dataPaket: DataPaket): ResponTulis
    suspend fun hapusSatuPaket(id: Int): ResponTulis
}

class JaringanRepositoryPaket(private val service: ServiceApiGamePay) : RepositoryPaket {
    override suspend fun getDataPaket(gameId: Int?, q: String?) = service.getPaket(gameId, q).data.orEmpty()
    override suspend fun postDataPaket(dataPaket: DataPaket) = service.postPaket(dataPaket)
    override suspend fun getSatuPaket(id: Int): DataPaket =
        service.getSatuPaket(id).data ?: throw IOException("Data tidak ditemukan")
    override suspend fun editSatuPaket(id: Int, dataPaket: DataPaket) = service.editSatuPaket(id, dataPaket)
    override suspend fun hapusSatuPaket(id: Int) = service.hapusSatuPaket(id)
}