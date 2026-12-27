package com.aqube.login.data.mapper

import com.aqube.login.data.responses.UserResponse
import com.aqube.domain.model.User

interface LoginMapper {
  suspend fun toDomain(userResponse: UserResponse): User
}
