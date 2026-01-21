package com.example.authtestapp.data.prefs

import android.content.Context

class AuthPrefs(context: Context) {

    private val prefs =
        context.getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)

    fun saveToken(token: String) {
        prefs.edit().putString("token", token).apply()
    }

    fun getToken(): String? =
        prefs.getString("token", null)

    fun logout() {
        prefs.edit().clear().apply()
    }
}
