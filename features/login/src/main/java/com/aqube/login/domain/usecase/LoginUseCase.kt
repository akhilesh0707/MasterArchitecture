package com.aqube.login.domain.usecase

import com.aqube.domain.result.OutCome
import com.aqube.domain.usecase.AsyncUseCase
import com.aqube.login.data.source.LoginRemote
import com.aqube.login.domain.model.User
import javax.inject.Inject

class LoginUseCase @Inject constructor(private val loginRemote: LoginRemote) :
  AsyncUseCase<LoginUseCase.Input, User>() {
  override suspend fun run(input: Input): OutCome<User> =
    loginRemote.login(input.username, input.password)

  data class Input(val username: String, val password: String)
}
