package com.divyakumari.easecart

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.divyakumari.easecart.presentation.auth.login.LoginScreen
import com.divyakumari.easecart.presentation.auth.signup.SignupScreen
import com.divyakumari.easecart.presentation.navigation.NavGraph
import com.divyakumari.easecart.presentation.splash.SplashScreen
import com.divyakumari.easecart.ui.theme.EaseCartTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EaseCartTheme {
                NavGraph()
            }
        }
    }
}
