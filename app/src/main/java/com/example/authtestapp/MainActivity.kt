package com.example.authtestapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.compose.*
import com.example.authtestapp.data.prefs.AuthPrefs
import com.example.authtestapp.ui.login.AuthViewModel
import com.example.authtestapp.ui.login.LoginScreen
import com.example.authtestapp.ui.main.MainScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = AuthPrefs(this)
        val viewModel = AuthViewModel(prefs)

        setContent {
            val navController = rememberNavController()

            LaunchedEffect(Unit) {
                if (viewModel.isLoggedIn()) {
                    navController.navigate("main") {
                        popUpTo(0)
                    }
                }
            }

            NavHost(
                navController = navController,
                startDestination = "login"
            ) {

                composable("login") {
                    LoginScreen(viewModel) {
                        navController.navigate("main") {
                            popUpTo(0)
                        }
                    }
                }

                composable("main") {
                    MainScreen {
                        viewModel.logout()
                        navController.navigate("login") {
                            popUpTo(0)
                        }
                    }
                }
            }
        }
    }
}
