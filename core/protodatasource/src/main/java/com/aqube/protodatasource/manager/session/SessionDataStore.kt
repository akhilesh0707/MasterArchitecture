package com.aqube.protodatasource.manager.session

import kotlinx.coroutines.flow.Flow

interface SessionDataStore {
  suspend fun setAccessToken(accessToken: String)
  suspend fun setRefreshToken(refreshToken: String)
  suspend fun setUserId(userId: String)

  suspend fun getAccessToken(): String
  fun getAccessTokenFlow(): Flow<String>

  suspend fun getRefreshToken(): String
  fun getRefreshTokenFlow(): Flow<String>

  suspend fun getUserId(): String
  fun getUserIdFlow(): Flow<String>
}
