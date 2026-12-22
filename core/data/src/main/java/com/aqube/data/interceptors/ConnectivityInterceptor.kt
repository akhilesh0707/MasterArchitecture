package com.aqube.data.interceptors

import com.aqube.data.connectivity.NetworkMonitorInterface
import java.io.IOException
import okhttp3.Interceptor
import okhttp3.Response

class ConnectivityInterceptor(private val networkMonitorInterface: NetworkMonitorInterface) : Interceptor {
  override fun intercept(chain: Interceptor.Chain): Response =
    if (networkMonitorInterface.hasConnectivity()) {
      chain.proceed(chain.request())
    } else {
      throw NoConnectivityException()
    }
}

class NoConnectivityException : IOException("No network connection available")
