package com.example.gamepay_project.repositori

import com.example.gamepay_project.apiservice.ServiceApiGamePay
import com.example.gamepay_project.modeldata.DataGame
import com.example.gamepay_project.modeldata.ResponTulis
import java.io.IOException

interface RepositoryGame {
    suspend fun getDataGame(q: String? = null): List<DataGame>
    suspend fun postDataGame(dataGame: DataGame): ResponTulis
    suspend fun getSatuGame(id: Int): DataGame
    suspend fun editSatuGame(id: Int, dataGame: DataGame): ResponTulis
    suspend fun hapusSatuGame(id: Int): ResponTulis
}

class JaringanRepositoryGame(private val service: ServiceApiGamePay) : RepositoryGame {
    override suspend fun getDataGame(q: String?): List<DataGame> = service.getGame(q).data.orEmpty()
    override suspend fun postDataGame(dataGame: DataGame): ResponTulis = service.postGame(dataGame)
    override suspend fun getSatuGame(id: Int): DataGame =
        service.getSatuGame(id).data ?: throw IOException("Data tidak ditemukan")
    override suspend fun editSatuGame(id: Int, dataGame: DataGame): ResponTulis = service.editSatuGame(id, dataGame)
    override suspend fun hapusSatuGame(id: Int): ResponTulis = service.hapusSatuGame(id)
}