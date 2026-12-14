package com.aqube.datastore.settings

import androidx.datastore.core.Serializer
import kotlinx.serialization.SerializationException
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.Json
import java.io.InputStream
import java.io.OutputStream


class AppSettingsSerializer : Serializer<AppSettings> {
  override val defaultValue: AppSettings
    get() = AppSettings()

  override suspend fun readFrom(input: InputStream): AppSettings {
    return try {
      Json.decodeFromString(
        deserializer = AppSettings.serializer(),
        string = input.readBytes().decodeToString()
      )
    } catch (exception: SerializationException) {
      exception.printStackTrace()
      defaultValue
    }
  }

  override suspend fun writeTo(t: AppSettings, output: OutputStream) {
    output.write(
      Json.encodeToString(
        serializer = AppSettings.serializer(),
        value = t
      ).encodeToByteArray()
    )
  }
}
