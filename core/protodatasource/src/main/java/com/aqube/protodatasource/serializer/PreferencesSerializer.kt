package com.aqube.protodatasource.serializer

import androidx.datastore.core.CorruptionException
import androidx.datastore.core.Serializer
import com.aqube.proto.Preferences
import com.google.protobuf.InvalidProtocolBufferException
import java.io.InputStream
import java.io.OutputStream

object PreferencesSerializer : Serializer<Preferences> {
  override val defaultValue: Preferences = Preferences.getDefaultInstance()

  override suspend fun readFrom(input: InputStream): Preferences =
    try {
      Preferences.parseFrom(input)
    } catch (exception: InvalidProtocolBufferException) {
      throw CorruptionException("Unable to deserialize session", exception)
    }

  override suspend fun writeTo(t: Preferences, output: OutputStream) {
    t.writeTo(output)
  }
}
