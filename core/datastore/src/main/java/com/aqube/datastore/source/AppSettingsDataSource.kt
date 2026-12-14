package com.aqube.datastore.source

import androidx.datastore.core.DataStore
import com.aqube.datastore.settings.AppSettings
import com.aqube.datastore.settings.Language
import com.aqube.datastore.settings.Location
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch

@Singleton
class AppSettingsDataSource @Inject constructor(private val dataStore: DataStore<AppSettings>) {
  val appSettingsFlow: Flow<AppSettings> = dataStore.data
    .catch { exception ->
      if (exception is IOException) {
        emit(AppSettings())
      } else {
        throw exception
      }
    }

  suspend fun updateLanguage(language: Language) {
    dataStore.updateData { current ->
      current.copy(appLanguage = language)
    }
  }

  suspend fun addLocation(location: Location, maxLocations: Int = 10) {
    dataStore.updateData { current ->
      val updated = (listOf(location) + current.lastKnownLocations)
        .distinct()
        .take(maxLocations)
      current.copy(lastKnownLocations = updated)
    }
  }

  suspend fun clearLocations() {
    dataStore.updateData { current ->
      current.copy(lastKnownLocations = emptyList())
    }
  }
}
