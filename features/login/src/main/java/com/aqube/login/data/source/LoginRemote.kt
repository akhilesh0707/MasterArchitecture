package com.aqube.login.data.source

import com.aqube.domain.model.User
import com.aqube.domain.result.OutCome

interface LoginRemote {
  suspend fun login(username: String, password: String): OutCome<User>
}
