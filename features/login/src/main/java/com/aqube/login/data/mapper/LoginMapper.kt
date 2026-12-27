package com.aqube.login.data.mapper

import com.aqube.domain.model.User
import com.aqube.login.data.responses.UserResponse

interface LoginMapper {
  suspend fun toDomain(userResponse: UserResponse): User
}
