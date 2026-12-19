package com.aqube.protodatasource.manager.preferences

import androidx.datastore.core.DataStore
import com.aqube.proto.Preferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class PreferencesDataStoreImp(private val preferencesDataStore: DataStore<Preferences>) : PreferencesDataStore {
  override suspend fun setLanguage(language: String) {
    preferencesDataStore.updateData { currentPreferencesData ->
      currentPreferencesData.toBuilder().setLanguage(language).build()
    }
  }

  override suspend fun setIsAppLockEnabled(isAppLockEnabled: Boolean) {
    preferencesDataStore.updateData { currentPreferencesData ->
      currentPreferencesData.toBuilder().setIsAppLockEnabled(isAppLockEnabled).build()
    }
  }

  override suspend fun setNotificationCount(notificationCount: Int) {
    preferencesDataStore.updateData { currentPreferencesData ->
      currentPreferencesData.toBuilder().setNotificationCount(notificationCount).build()
    }
  }

  override suspend fun setMoneyBalance(moneyBalance: Long) {
    preferencesDataStore.updateData { currentPreferencesData ->
      currentPreferencesData.toBuilder().setMoneyBalance(moneyBalance).build()
    }
  }

  override suspend fun getLanguage(): String =
    preferencesDataStore.data.first().language

  override fun getLanguageFlow(): Flow<String> =
    preferencesDataStore.data.map { preferences ->
      preferences.language
    }

  override suspend fun isAppLockEnabled(): Boolean =
    preferencesDataStore.data.first().isAppLockEnabled

  override fun isAppLockEnabledFlow(): Flow<Boolean> =
    preferencesDataStore.data.map { preferences ->
      preferences.isAppLockEnabled
    }

  override suspend fun getNotificationCount(): Int =
    preferencesDataStore.data.first().notificationCount

  override fun getNotificationCountFlow(): Flow<Int> =
    preferencesDataStore.data.map { preferences ->
      preferences.notificationCount
    }

  override suspend fun getMoneyBalance(): Long =
    preferencesDataStore.data.first().moneyBalance

  override fun getMoneyBalanceFlow(): Flow<Long> =
    preferencesDataStore.data.map { preferences ->
      preferences.moneyBalance
    }
}
