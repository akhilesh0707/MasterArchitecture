package com.aqube.login.data.source

import com.aqube.data.mapper.toDomain
import com.aqube.data.source.NetworkDataSource
import com.aqube.domain.result.OutCome
import com.aqube.login.data.mapper.LoginMapper
import com.aqube.login.data.requests.LoginRequestBody
import com.aqube.login.data.service.LoginServiceApi
import com.aqube.login.domain.model.User

class LoginRemoteImp(
  private val networkDataSource: NetworkDataSource<LoginServiceApi>,
  private val loginMapper: LoginMapper
) : LoginRemote {
  override suspend fun login(username: String, password: String): OutCome<User> =
    networkDataSource.performRequest(
      request = { login(LoginRequestBody(username = username, password = password)) },
      onSuccess = { response, _ -> OutCome.success(loginMapper.toDomain(response)) },
      onError = { errorResponse, code -> OutCome.error(errorResponse.toDomain(code)) }
    )
}
