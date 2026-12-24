package com.example.gamepay_project.apiservice

import com.example.gamepay_project.modeldata.DataGame
import com.example.gamepay_project.modeldata.DataPaket
import com.example.gamepay_project.modeldata.DataPesanan
import com.example.gamepay_project.modeldata.DataUser
import com.example.gamepay_project.modeldata.RequestAkun
import com.example.gamepay_project.modeldata.RequestPesanan
import com.example.gamepay_project.modeldata.RequestProfil
import com.example.gamepay_project.modeldata.RequestRefresh
import com.example.gamepay_project.modeldata.RequestStatus
import com.example.gamepay_project.modeldata.RequestUser
import com.example.gamepay_project.modeldata.ResponApi
import com.example.gamepay_project.modeldata.ResponTulis
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query

interface ServiceApiGamePay {
    // Game
    @GET("games")
    suspend fun getGame(@Query("q") q: String?): ResponApi<List<DataGame>>
    @GET("games/{id}")
    suspend fun getSatuGame(@Path("id") id: Int): ResponApi<DataGame>
    @POST("games")
    suspend fun postGame(@Body dataGame: DataGame): ResponTulis
    @PUT("games/{id}")
    suspend fun editSatuGame(@Path("id") id: Int, @Body dataGame: DataGame): ResponTulis
    @DELETE("games/{id}")
    suspend fun hapusSatuGame(@Path("id") id: Int): ResponTulis

    // Paket
    @GET("packages")
    suspend fun getPaket(@Query("game_id") gameId: Int?, @Query("q") q: String?): ResponApi<List<DataPaket>>
    @GET("packages/{id}")
    suspend fun getSatuPaket(@Path("id") id: Int): ResponApi<DataPaket>
    @POST("packages")
    suspend fun postPaket(@Body dataPaket: DataPaket): ResponTulis
    @PUT("packages/{id}")
    suspend fun editSatuPaket(@Path("id") id: Int, @Body dataPaket: DataPaket): ResponTulis
    @DELETE("packages/{id}")
    suspend fun hapusSatuPaket(@Path("id") id: Int): ResponTulis

    // Pesanan
    @POST("transactions")
    suspend fun postPesanan(@Body data: RequestPesanan): Response<ResponApi<DataPesanan>>
    @GET("transactions")
    suspend fun getPesanan(@Query("q") q: String?, @Query("status") status: String?): ResponApi<List<DataPesanan>>
    @GET("transactions/{id}")
    suspend fun getSatuPesanan(@Path("id") id: Int): ResponApi<DataPesanan>
    @PUT("transactions/{id}")
    suspend fun editAkunPesanan(@Path("id") id: Int, @Body data: RequestAkun): ResponTulis
    @Multipart
    @POST("transactions/{id}/proof")
    suspend fun kirimBukti(@Path("id") id: Int, @Part bukti: MultipartBody.Part): ResponTulis
    @PATCH("transactions/{id}/status")
    suspend fun ubahStatus(@Path("id") id: Int, @Body data: RequestStatus): ResponTulis
    @DELETE("transactions/{id}")
    suspend fun hapusPesanan(@Path("id") id: Int): ResponTulis

    // Pengguna dan profil
    @GET("users")
    suspend fun getUser(@Query("q") q: String?): ResponApi<List<DataUser>>
    @POST("users")
    suspend fun postUser(@Body data: RequestUser): ResponTulis
    @PUT("users/{id}")
    suspend fun editSatuUser(@Path("id") id: Int, @Body data: RequestUser): ResponTulis
    @DELETE("users/{id}")
    suspend fun hapusSatuUser(@Path("id") id: Int): ResponTulis
    @GET("profile")
    suspend fun getProfil(): ResponApi<DataUser>
    @PUT("profile")
    suspend fun editProfil(@Body data: RequestProfil): ResponTulis
    @POST("auth/logout")
    suspend fun logout(@Body data: RequestRefresh): ResponTulis
}