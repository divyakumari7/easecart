package com.divyakumari.easecart.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.divyakumari.easecart.presentation.auth.login.LoginScreen
import com.divyakumari.easecart.presentation.auth.signup.SignupScreen
import com.divyakumari.easecart.presentation.splash.SplashScreen

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {

        composable(Screen.Splash.route) {

            SplashScreen(

                onNavigate = {

                    navController.navigate(Screen.Login.route) {

                        popUpTo(Screen.Splash.route) {
                            inclusive = true
                        }

                    }

                }

            )

        }

        composable(Screen.Login.route) {
            LoginScreen(
                navController = navController
            )
        }

        composable(Screen.Signup.route) {
            SignupScreen(
                navController = navController
            )
        }

    }

}