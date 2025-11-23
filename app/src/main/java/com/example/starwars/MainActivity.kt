package com.example.starwars

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.core.view.WindowCompat
import com.example.starwars.home.HomeScreen
import com.example.starwars.theme.StarWarsTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * Activity principal de la aplicación
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent {
            StarWarsTheme {
                Surface {
                    HomeScreen()
                }
            }
        }
    }
}

