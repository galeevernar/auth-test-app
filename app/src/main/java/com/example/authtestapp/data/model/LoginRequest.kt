package com.example.authtestapp.data.model

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    @SerializedName("username")
    val login: String,

    @SerializedName("password")
    val password: String
)
