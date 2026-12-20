package com.aqube.protodatasource.serializer

import androidx.datastore.core.CorruptionException
import androidx.datastore.core.Serializer
import com.aqube.proto.Session
import com.google.protobuf.InvalidProtocolBufferException
import java.io.InputStream
import java.io.OutputStream

object SessionSerializer : Serializer<Session> {
  override val defaultValue: Session = Session.getDefaultInstance()

  override suspend fun readFrom(input: InputStream): Session =
    try {
      Session.parseFrom(input)
    } catch (exception: InvalidProtocolBufferException) {
      throw CorruptionException("Unable to deserialize session", exception)
    }

  override suspend fun writeTo(t: Session, output: OutputStream) {
    t.writeTo(output)
  }
}
