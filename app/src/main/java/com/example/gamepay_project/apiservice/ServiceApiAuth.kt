package com.example.gamepay_project.apiservice

import com.example.gamepay_project.modeldata.RequestLogin
import com.example.gamepay_project.modeldata.RequestRefresh
import com.example.gamepay_project.modeldata.RequestRegister
import com.example.gamepay_project.modeldata.ResponApi
import com.example.gamepay_project.modeldata.ResponLogin
import com.example.gamepay_project.modeldata.ResponToken
import com.example.gamepay_project.modeldata.ResponTulis
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ServiceApiAuth {
    @POST("auth/login")
    suspend fun login(@Body data: RequestLogin): Response<ResponApi<ResponLogin>>
    @POST("auth/register")
    suspend fun register(@Body data: RequestRegister): ResponTulis
    @POST("auth/refresh")
    fun refreshSync(@Body data: RequestRefresh): Call<ResponApi<ResponToken>>
}