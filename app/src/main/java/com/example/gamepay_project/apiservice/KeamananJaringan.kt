package com.example.gamepay_project.apiservice

import com.example.gamepay_project.modeldata.RequestRefresh
import com.example.gamepay_project.penyimpanan.PenyimpananSesi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route

object PeristiwaSesi {
    val berakhir = MutableSharedFlow<Unit>(extraBufferCapacity = 1)
}

class AuthInterceptor(private val sesi: PenyimpananSesi) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val token = runBlocking { sesi.accessToken() }
        val request = chain.request().newBuilder().apply {
            if (token != null) header("Authorization", "Bearer $token")
        }.build()
        return chain.proceed(request)
    }
}

class AuthenticatorToken(
    private val sesi: PenyimpananSesi,
    private val serviceAuth: ServiceApiAuth
) : Authenticator {
    override fun authenticate(route: Route?, response: Response): Request? {
        if (response.priorResponse != null) return null // sudah dicoba sekali
        val refresh = runBlocking { sesi.refreshToken() } ?: return null
        val hasil = runCatching { serviceAuth.refreshSync(RequestRefresh(refresh)).execute() }.getOrNull()
        val tokenBaru = hasil?.body()?.data?.accessToken
        if (tokenBaru == null) { // sesi berakhir, kembali ke Login
            runBlocking { sesi.hapus() }
            PeristiwaSesi.berakhir.tryEmit(Unit)
            return null
        }
        runBlocking { sesi.simpanAccess(tokenBaru) }
        return response.request.newBuilder().header("Authorization", "Bearer $tokenBaru").build()
    }
}