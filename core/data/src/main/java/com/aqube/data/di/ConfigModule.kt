package com.aqube.data.di

import com.aqube.data.constants.ACCESS_TOKEN_TAG
import com.aqube.data.constants.CLIENT_ID_TAG
import com.aqube.data.constants.LANGUAGE_TAG
import com.aqube.data.constants.USER_ID_TAG
import com.aqube.datastore.settings.toLocale
import com.aqube.datastore.source.AppSettingsDataSource
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import java.util.Locale
import java.util.concurrent.atomic.AtomicReference
import javax.inject.Named
import javax.inject.Singleton
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

@Module
@InstallIn(SingletonComponent::class)
class ConfigModule {

  @Provides
  @Singleton
  @Named(USER_ID_TAG)
  fun provideUserId(): () -> String {
    return { "" } // TODO Update it later to make this dynamic
  }

  @Provides
  @Singleton
  @Named(LANGUAGE_TAG)
  fun provideLanguage(appSettingsDataSource: AppSettingsDataSource): @JvmSuppressWildcards () -> Locale {
    val currentLocale = AtomicReference(Locale.ENGLISH)

    appSettingsDataSource.appSettingsFlow
      .onEach { settings ->
        currentLocale.set(settings.appLanguage.toLocale())
      }
      .launchIn(CoroutineScope(Dispatchers.IO + SupervisorJob()))

    return { currentLocale.get() }
  }

  @Provides
  @Singleton
  @Named(ACCESS_TOKEN_TAG)
  fun provideAccessToken(): () -> String {
    return { "" } // TODO Update it later to make this dynamic
  }

  @Provides
  @Singleton
  @Named(CLIENT_ID_TAG)
  fun provideClientId(): String {
    return "" // TODO Update it later to make this dynamic
  }
}
