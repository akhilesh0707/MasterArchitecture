package com.aqube.masterarchitecture

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aqube.datastore.settings.AppSettings
import com.aqube.datastore.settings.Language
import com.aqube.datastore.source.AppSettingsDataSource
import com.aqube.masterarchitecture.ui.theme.MasterArchitectureTheme
import com.aqube.protodatasource.manager.preferences.PreferencesDataStore
import com.aqube.protodatasource.manager.session.SessionDataStore
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
  @Inject
  lateinit var appSettingsDataSource: AppSettingsDataSource

  @Inject
  lateinit var sessionDataStore: SessionDataStore

  @Inject
  lateinit var preferencesDataStore: PreferencesDataStore

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MasterArchitectureTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
          Column(
            modifier = Modifier
              .fillMaxSize()
              .padding(innerPadding)
          ) {
            SettingsScreen(
              modifier = Modifier.fillMaxWidth(),
              appSettingsDataSource = appSettingsDataSource,
              sessionDataStore = sessionDataStore,
              preferencesDataStore = preferencesDataStore
            )
            HorizontalDivider(modifier = Modifier.padding(top = 16.dp, bottom = 16.dp))

            Greeting()
          }
        }
      }
    }
  }

}

@Composable
fun SettingsScreen(
  modifier: Modifier = Modifier,
  appSettingsDataSource: AppSettingsDataSource,
  sessionDataStore: SessionDataStore,
  preferencesDataStore: PreferencesDataStore
) {
  val scope = rememberCoroutineScope()
  val appSettings by appSettingsDataSource.appSettingsFlow.collectAsState(initial = AppSettings())
  var languageMenuExpanded by remember { mutableStateOf(false) }
  val accessTokenFlow = sessionDataStore.getAccessTokenFlow().collectAsState(initial = "")
  var accessTokenValue by remember { mutableStateOf("") }

  Column(
    modifier = modifier
      .padding(16.dp)
      .fillMaxWidth()
  ) {
    Text(text = "Access token flow: ${accessTokenFlow.value}")
    Spacer(modifier = Modifier.height(8.dp))
    LaunchedEffect(Unit) {
      scope.launch {
        accessTokenValue = sessionDataStore.getAccessToken()
      }
    }
    Text(text = "Access token value: $accessTokenValue")
    Spacer(modifier = Modifier.height(8.dp))

    Button(onClick = {
      scope.launch { sessionDataStore.setAccessToken("${System.currentTimeMillis()}") }
    }) {
      Text(text = "Set Access Token")
    }

    HorizontalDivider(modifier = modifier.padding(top = 16.dp, bottom = 16.dp))
    Text(text = "App language")
    Spacer(modifier = Modifier.height(8.dp))
    Button(onClick = { languageMenuExpanded = true }) {
      Text(text = appSettings.appLanguage.displayName)
    }
    DropdownMenu(
      expanded = languageMenuExpanded,
      onDismissRequest = { languageMenuExpanded = false }
    ) {
      Language.entries.forEach { language ->
        DropdownMenuItem(
          text = { Text(text = language.displayName) },
          onClick = {
            languageMenuExpanded = false
            scope.launch {
              appSettingsDataSource.updateLanguage(language)
            }
          }
        )
      }
    }

    HorizontalDivider(modifier = modifier.padding(top = 16.dp, bottom = 16.dp))

    Text(text = "Last known locations:")
    appSettings.lastKnownLocations.forEach { location ->
      Text(text = "Lat: ${location.lat} Long: ${location.long}")
    }
  }
}

private val Language.displayName: String
  get() = when (this) {
    Language.ENGLISH -> "English"
    Language.HINDI -> "Hindi"
    Language.ARABIC -> "Arabic"
    Language.SPANISH -> "Spanish"
  }

@Composable
fun Greeting(modifier: Modifier = Modifier) {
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
    Greeting()
  }
}
