package com.example.authtestapp.data.api

import com.example.authtestapp.data.model.LoginRequest
import com.example.authtestapp.data.model.LoginResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    @POST("backend/login")
    suspend fun login(
        @Body request: LoginRequest
    ): LoginResponse
}
