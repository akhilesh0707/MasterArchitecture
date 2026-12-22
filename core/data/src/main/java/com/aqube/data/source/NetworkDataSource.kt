package com.aqube.data.source

import com.aqube.data.constants.LOCATION_HEADERS
import com.aqube.data.error.getDefaultErrorResponse
import com.aqube.data.error.getErrorResponse
import com.aqube.data.interceptors.NoConnectivityException
import com.aqube.data.mapper.toDomain
import com.aqube.data.response.ErrorResponse
import com.aqube.data.source.DataSource.Companion.NO_INTERNET
import com.aqube.data.source.DataSource.Companion.SEE_OTHERS
import com.aqube.data.source.DataSource.Companion.SSL_PINNING
import com.aqube.data.source.DataSource.Companion.TIMEOUT
import com.aqube.data.source.DataSource.Companion.UNKNOWN
import com.aqube.domain.result.OutCome
import com.google.gson.Gson
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.net.ssl.SSLHandshakeException
import javax.net.ssl.SSLPeerUnverifiedException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.isActive
import okhttp3.Headers
import retrofit2.Response

class NetworkDataSource<SERVICE>(
  private val service: SERVICE,
  private val gson: Gson,
  private val userIdProvider: () -> String
) : DataSource {

  suspend fun <R, T> performRequest(
    request: suspend SERVICE.(String) -> Response<R>,
    onSuccess: suspend (R, Headers) -> OutCome<T> = { _, _ -> OutCome.empty() },
    onRedirect: suspend (String, Int) -> OutCome<T> = { _, _ -> OutCome.empty() },
    onEmpty: suspend () -> OutCome<T> = { OutCome.empty() },
    onError: suspend (ErrorResponse, Int) -> OutCome<T> = { errorResponse, code ->
      OutCome.error(errorResponse.toDomain(code = code))
    }
  ): OutCome<T> =
    try {
      val response = service.request(userIdProvider())
      val responseCode = response.code()

      if (response.isSuccessful || responseCode == SEE_OTHERS) {
        val body = response.body()
        if (body != null && body != Unit) {
          if (currentCoroutineContext().isActive) {
            onSuccess(body, response.headers())
          } else {
            onEmpty()
          }
        } else {
          val location = response.headers()[LOCATION_HEADERS]
          if (location != null) {
            onRedirect(location, responseCode)
          } else {
            onEmpty()
          }
        }
      } else {
        val errorBody = response.errorBody()?.string()
        if (errorBody.isNullOrBlank()) {
          onError(getDefaultErrorResponse(), responseCode)
        } else {
          onError(getErrorResponse(gson, errorBody), responseCode)
        }
      }
    } catch (exception: CancellationException) {
      throw exception
    } catch (exception: Exception) {
      val errorCode = when (exception) {
        is NoConnectivityException, is UnknownHostException -> NO_INTERNET
        is SocketTimeoutException -> TIMEOUT
        is SSLPeerUnverifiedException, is SSLHandshakeException -> SSL_PINNING
        else -> UNKNOWN
      }
      val errorResponse =
        if (errorCode == NO_INTERNET) {
          ErrorResponse(errorMessage = NO_INTERNET_MESSAGE)
        } else {
          getDefaultErrorResponse()
        }
      onError(errorResponse, errorCode)
    }

  private companion object {
    const val NO_INTERNET_MESSAGE = "No internet connection. Please check your connection."
  }
}
