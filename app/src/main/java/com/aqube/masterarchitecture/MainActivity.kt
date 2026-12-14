package com.aqube.masterarchitecture

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.aqube.datastore.source.AppSettingsDataSource
import com.aqube.masterarchitecture.ui.theme.MasterArchitectureTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject
    lateinit var appSettingsDataSource: AppSettingsDataSource

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MasterArchitectureTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SettingsScreen()
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }

    fun mainActionName() {
    }
}

@Composable
fun SettingsScreen(modifier: Modifier = Modifier) {

}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column(modifier) {
        Text(text = "BaseURL: ${BuildConfig.BASE_URL}")
        Text(text = "Database Version: ${BuildConfig.DB_VERSION}")
        Text(text = "MAP Key: ${BuildConfig.MAP_KEY}")
        Text(text = "Clear Cache: ${BuildConfig.CLEAR_CACHE}")
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MasterArchitectureTheme {
        Greeting("Android")
    }
}


