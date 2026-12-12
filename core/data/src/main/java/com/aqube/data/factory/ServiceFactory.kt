package com.aqube.data.factory

import retrofit2.Retrofit

class ServiceFactory(private val retrofit: Retrofit) {
  fun <T> create(service: Class<T>): T =
    retrofit.create(service)
}
