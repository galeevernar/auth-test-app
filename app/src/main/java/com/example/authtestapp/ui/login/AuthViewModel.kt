package com.example.authtestapp.ui.login

import android.util.Log
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.authtestapp.data.api.RetrofitInstance
import com.example.authtestapp.data.model.LoginRequest
import com.example.authtestapp.data.prefs.AuthPrefs
import kotlinx.coroutines.launch

class AuthViewModel(
    private val prefs: AuthPrefs
) : ViewModel() {

    var loading by mutableStateOf(false)
        private set

    var error by mutableStateOf<String?>(null)
        private set

    fun isLoggedIn(): Boolean =
        prefs.getToken() != null

    fun login(
        login: String,
        password: String,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            loading = true
            error = null

            try {
                val response = RetrofitInstance.api.login(
                    LoginRequest(login, password)
                )
                val token = response.token ?: "authorized"
                Log.d("AUTH", "login success: $response")

                prefs.saveToken(token)
                onSuccess()

            } catch (e: Exception) {
                Log.e("AUTH", "login error", e)
                error = e.message ?: "Ошибка авторизации"
            }
            finally {
                loading = false
            }

        }
    }

    fun logout() {
        prefs.logout()
    }
}
