package com.aqube.datastore.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.core.DataStoreFactory
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.dataStoreFile
import com.aqube.datastore.settings.AppSettings
import com.aqube.datastore.settings.AppSettingsSerializer
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob

@Module
@InstallIn(SingletonComponent::class)
object DataStoreModule {

  private const val APP_SETTINGS_FILE_NAME = "app_settings.json"

  @Provides
  @Singleton
  fun provideAppSettingsDataStore(@ApplicationContext context: Context): DataStore<AppSettings> =
    DataStoreFactory.create(
      serializer = AppSettingsSerializer,
      corruptionHandler = ReplaceFileCorruptionHandler { AppSettings() },
      produceFile = { context.dataStoreFile(APP_SETTINGS_FILE_NAME) },
      scope = CoroutineScope(Dispatchers.IO + SupervisorJob())
    )
}
