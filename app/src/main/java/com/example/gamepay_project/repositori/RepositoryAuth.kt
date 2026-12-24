package com.example.gamepay_project.repositori

import com.example.gamepay_project.apiservice.ServiceApiAuth
import com.example.gamepay_project.apiservice.ServiceApiGamePay
import com.example.gamepay_project.modeldata.RequestLogin
import com.example.gamepay_project.modeldata.RequestRefresh
import com.example.gamepay_project.modeldata.RequestRegister
import com.example.gamepay_project.modeldata.ResponApi
import com.example.gamepay_project.modeldata.ResponLogin
import com.example.gamepay_project.modeldata.ResponTulis
import com.example.gamepay_project.penyimpanan.PenyimpananSesi
import retrofit2.Response

interface RepositoryAuth {
    suspend fun login(email: String, password: String): Response<ResponApi<ResponLogin>>
    suspend fun register(data: RequestRegister): ResponTulis
    suspend fun logout() // REQ-AUTH-05
    suspend fun peran(): String?
}

class JaringanRepositoryAuth(
    private val serviceAuth: ServiceApiAuth,
    private val service: ServiceApiGamePay,
    private val sesi: PenyimpananSesi
) : RepositoryAuth {
    override suspend fun login(email: String, password: String): Response<ResponApi<ResponLogin>> {
        val respon = serviceAuth.login(RequestLogin(email, password))
        respon.body()?.data?.let { sesi.simpan(it.accessToken, it.refreshToken, it.user.role, it.user.nama) }
        return respon
    }
    override suspend fun register(data: RequestRegister) = serviceAuth.register(data)
    override suspend fun logout() {
        sesi.refreshToken()?.let { runCatching { service.logout(RequestRefresh(it)) } }
        sesi.hapus() // hapus token apa pun hasilnya
    }
    override suspend fun peran(): String? = sesi.peran()
}