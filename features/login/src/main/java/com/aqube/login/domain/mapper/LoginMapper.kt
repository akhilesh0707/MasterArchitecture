package com.aqube.login.domain.mapper

import com.aqube.login.data.responses.UserResponse
import com.aqube.login.domain.model.User

interface LoginMapper {
  suspend fun toDomain(userResponse: UserResponse): User
}
