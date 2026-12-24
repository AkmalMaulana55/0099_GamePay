package com.example.gamepay_project.repositori

import android.app.Application
import android.content.Context
import com.example.gamepay_project.apiservice.AuthInterceptor
import com.example.gamepay_project.apiservice.AuthenticatorToken
import com.example.gamepay_project.apiservice.ServiceApiAuth
import com.example.gamepay_project.apiservice.ServiceApiGamePay
import com.example.gamepay_project.penyimpanan.PenyimpananSesi
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import java.util.concurrent.TimeUnit

interface ContainerApp {
    val penyimpananSesi: PenyimpananSesi
    val repositoryAuth: RepositoryAuth
    val repositoryGame: RepositoryGame
    val repositoryPaket: RepositoryPaket
    val repositoryPesanan: RepositoryPesanan
    val repositoryUser: RepositoryUser
}

class DefaultContainerApp(context: Context) : ContainerApp {
    // Emulator: 10.0.2.2. HP fisik: ganti dengan IP laptop, mis. http://192.168.1.10:3000/
    companion object {
        const val ALAMAT_SERVER = "http://10.0.2.2:3000/"
    }

    private val baseurl = ALAMAT_SERVER + "api/"
    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        encodeDefaults = true
        coerceInputValues = true
    }

    private fun bangunKlien(sesi: PenyimpananSesi?, serviceAuth: ServiceApiAuth?): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY }
        return OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .addInterceptor(logging)
            .apply {
                if (sesi != null && serviceAuth != null) {
                    addInterceptor(AuthInterceptor(sesi))
                    authenticator(AuthenticatorToken(sesi, serviceAuth))
                }
            }.build()
    }

    private fun bangunRetrofit(klien: OkHttpClient): Retrofit = Retrofit.Builder()
        .baseUrl(baseurl)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .client(klien)
        .build()

    override val penyimpananSesi = PenyimpananSesi(context)
    private val serviceAuth: ServiceApiAuth by lazy {
        bangunRetrofit(bangunKlien(null, null)).create(ServiceApiAuth::class.java)
    }
    private val serviceGamePay: ServiceApiGamePay by lazy {
        bangunRetrofit(bangunKlien(penyimpananSesi, serviceAuth)).create(ServiceApiGamePay::class.java)
    }
    override val repositoryAuth: RepositoryAuth by lazy { JaringanRepositoryAuth(serviceAuth, serviceGamePay, penyimpananSesi) }
    override val repositoryGame: RepositoryGame by lazy { JaringanRepositoryGame(serviceGamePay) }
    override val repositoryPaket: RepositoryPaket by lazy { JaringanRepositoryPaket(serviceGamePay) }
    override val repositoryPesanan: RepositoryPesanan by lazy { JaringanRepositoryPesanan(serviceGamePay) }
    override val repositoryUser: RepositoryUser by lazy { JaringanRepositoryUser(serviceGamePay) }
}

class AplikasiGamePay : Application() {
    lateinit var container: ContainerApp
    override fun onCreate() {
        super.onCreate()
        this.container = DefaultContainerApp(this)
    }
}