package com.aqube.login.domain.mapper

import com.aqube.login.data.responses.UserResponse
import com.aqube.login.domain.model.User
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

class LoginMapperImp(private val defaultDispatcher: CoroutineDispatcher) : LoginMapper {
  override suspend fun toDomain(userResponse: UserResponse): User =
    withContext(defaultDispatcher) {
      User(
        id = userResponse.id,
        fullName = userResponse.fullName,
        email = userResponse.email,
        photo = userResponse.photo
      )
    }
}
