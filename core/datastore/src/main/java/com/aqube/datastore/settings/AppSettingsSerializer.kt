package com.aqube.datastore.settings

import androidx.datastore.core.CorruptionException
import androidx.datastore.core.Serializer
import java.io.InputStream
import java.io.OutputStream
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json

object AppSettingsSerializer : Serializer<AppSettings> {
  override val defaultValue: AppSettings = AppSettings()

  override suspend fun readFrom(input: InputStream): AppSettings =
    try {
      Json.decodeFromString(
        deserializer = AppSettings.serializer(),
        string = input.readBytes().decodeToString()
      )
    } catch (exception: SerializationException) {
      throw CorruptionException("Unable to deserialize app settings", exception)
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
