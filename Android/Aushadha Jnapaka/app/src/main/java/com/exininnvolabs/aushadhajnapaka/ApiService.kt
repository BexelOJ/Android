package com.exininnvolabs.aushadhajnapaka.data.model

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

// ApiService.kt
interface ApiService {
    @POST("user/register")
    fun registerUser(@Body request: RegisterRequest): Call<RegisterResponse>

    @POST("user/login")
    fun loginUser(@Body request: LoginRequest): Call<LoginResponse>
}

