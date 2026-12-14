package com.example.project_mobile

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.project_mobile.data.UserPreferences
import com.example.project_mobile.navigation.JibonBottomBar
import com.example.project_mobile.navigation.JibonNavGraph
import com.example.project_mobile.ui.screens.SplashScreen
import com.example.project_mobile.ui.theme.ZeyTheme

class MainActivity : ComponentActivity() {

    private lateinit var userPreferences: UserPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        userPreferences = UserPreferences(this)

        // Security Guard: Jika belum login, alihkan ke LoginActivity
        if (!userPreferences.isLogin) {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        setContent {
            ZeyTheme {
                MainAppFlow()
            }
        }
    }
}

@Composable
fun MainAppFlow() {
    var showSplash by remember { mutableStateOf(true) }

    if (showSplash) {
        SplashScreen(
            onNavigateToHome = {
                showSplash = false
            }
        )
    } else {
        MainContainerScreen()
    }
}

@Composable
fun MainContainerScreen() {
    val navController = rememberNavController()
    Scaffold(
        bottomBar = {
            JibonBottomBar(navController = navController)
        }
    ) { innerPadding ->
        JibonNavGraph(
            navController = navController,
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MainPreview() {
    ZeyTheme {
        MainContainerScreen()
    }
}
