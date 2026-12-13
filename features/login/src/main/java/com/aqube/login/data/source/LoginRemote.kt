package com.aqube.login.data.source

import com.aqube.data.result.OutCome
import com.aqube.login.data.requests.LoginRequestBody
import com.aqube.login.domain.model.User

interface LoginRemote {
  suspend fun login(loginRequestBody: LoginRequestBody): OutCome<User>
}
