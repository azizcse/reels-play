package com.tecfort.quranlight

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tecfort.quranlight.navigation.QuranMazidApp
import com.tecfort.quranlight.ui.theme.QuranMazidTheme
import com.tecfort.quranlight.viewmodel.SettingsViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val application = application as QuranMazidApplication

        setContent {
            val settingsViewModel: SettingsViewModel = viewModel(
                factory = application.viewModelFactory
            )
            val userPreferences by settingsViewModel.userPreferences.collectAsState()

            QuranMazidTheme(appTheme = userPreferences.theme) {
                QuranMazidApp(viewModelFactory = application.viewModelFactory)
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {

}