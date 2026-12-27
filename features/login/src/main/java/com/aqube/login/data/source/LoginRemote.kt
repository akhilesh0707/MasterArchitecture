package com.aqube.login.data.source

import com.aqube.domain.result.OutCome
import com.aqube.domain.model.User

interface LoginRemote {
  suspend fun login(username: String, password: String): OutCome<User>
}
