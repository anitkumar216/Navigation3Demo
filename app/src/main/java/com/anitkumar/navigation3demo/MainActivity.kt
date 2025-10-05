package com.anitkumar.navigation3demo

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation3.runtime.NavKey
import com.anitkumar.navigation3demo.navigation.Navigation
import com.anitkumar.navigation3demo.ui.theme.Navigation3DemoTheme
import com.anitkumar.navigation3demo.navigation.WelcomeScreen

class MainActivity : ComponentActivity() {

    private val backStack by lazy { mutableStateListOf<NavKey>(WelcomeScreen) }

    @OptIn(ExperimentalMaterial3Api::class)
    @RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Navigation3DemoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Navigation(
                        modifier = Modifier
                            .background(color = Color.White)
                            .padding(innerPadding)
                            .fillMaxSize(),
                        backStack = backStack
                    )
                }
            }
        }
    }
}