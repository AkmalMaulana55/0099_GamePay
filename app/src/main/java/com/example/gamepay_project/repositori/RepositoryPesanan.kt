package com.example.gamepay_project.repositori

import com.example.gamepay_project.apiservice.ServiceApiGamePay
import com.example.gamepay_project.modeldata.DataPesanan
import com.example.gamepay_project.modeldata.RequestAkun
import com.example.gamepay_project.modeldata.RequestPesanan
import com.example.gamepay_project.modeldata.RequestStatus
import com.example.gamepay_project.modeldata.ResponApi
import com.example.gamepay_project.modeldata.ResponTulis
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import retrofit2.Response
import java.io.File
import java.io.IOException

interface RepositoryPesanan {
    suspend fun getDataPesanan(q: String? = null, status: String? = null): List<DataPesanan>
    suspend fun postPesanan(paketId: Int, idAkunGame: String): Response<ResponApi<DataPesanan>>
    suspend fun getSatuPesanan(id: Int): DataPesanan
    suspend fun editAkunPesanan(id: Int, idAkunGame: String): ResponTulis
    suspend fun kirimBukti(id: Int, file: File): ResponTulis
    suspend fun ubahStatus(id: Int, status: String, alasan: String? = null): ResponTulis
    suspend fun hapusPesanan(id: Int): ResponTulis
}

class JaringanRepositoryPesanan(private val service: ServiceApiGamePay) : RepositoryPesanan {
    override suspend fun getDataPesanan(q: String?, status: String?) = service.getPesanan(q, status).data.orEmpty()
    override suspend fun postPesanan(paketId: Int, idAkunGame: String) =
        service.postPesanan(RequestPesanan(paketId, idAkunGame))
    override suspend fun getSatuPesanan(id: Int): DataPesanan =
        service.getSatuPesanan(id).data ?: throw IOException("Data tidak ditemukan")
    override suspend fun editAkunPesanan(id: Int, idAkunGame: String) = service.editAkunPesanan(id, RequestAkun(idAkunGame))
    override suspend fun kirimBukti(id: Int, file: File): ResponTulis {
        val mime = if (file.extension == "png") "image/png" else "image/jpeg"
        val part = MultipartBody.Part.createFormData("bukti", file.name, file.asRequestBody(mime.toMediaType()))
        return service.kirimBukti(id, part)
    }
    override suspend fun ubahStatus(id: Int, status: String, alasan: String?) =
        service.ubahStatus(id, RequestStatus(status, alasan))
    override suspend fun hapusPesanan(id: Int) = service.hapusPesanan(id)
}