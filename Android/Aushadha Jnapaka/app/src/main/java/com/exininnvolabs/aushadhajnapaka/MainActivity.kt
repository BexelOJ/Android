package com.exininnvolabs.aushadhajnapaka.data.model

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.exininnvolabs.aushadhajnapaka.ui.theme.AushadhaJnapakaTheme
import com.exininnvolabs.aushadhajnapaka.data.model.RegisterScreen
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.exininnvolabs.aushadhajnapaka.data.model.HomeScreen
import com.exininnvolabs.aushadhajnapaka.data.model.LoginScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AushadhaJnapakaTheme {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = "login") {
                    composable("login") {
                        LoginScreen(
                            onLoginSuccess = {
                                // Navigate to home and clear back stack so user can't go back
                                navController.navigate("home") {
                                    popUpTo("login") { inclusive = true }
                                }
                            },
                            onRegisterClick = {
                                navController.navigate("register")
                            }
                        )
                    }
                    composable("register") {
                        RegisterScreen(
                            onLoginClick = {
                                navController.navigate("login")
                            },
                            onRegisterSuccess = {
                                // After registration, go to home
                                navController.navigate("home") {
                                    popUpTo("register") { inclusive = true }
                                }
                            }
                        )
                    }
                    composable("home") {
                        HomeScreen()
                    }
                    }
                }
            }
        }
    }
