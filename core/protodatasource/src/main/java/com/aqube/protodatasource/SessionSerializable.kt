package com.aqube.protodatasource

import androidx.datastore.core.Serializer
import com.aqube.proto.Session
import java.io.InputStream
import java.io.OutputStream

object SessionSerializable : Serializer<Session> {
  override val defaultValue: Session
    get() = TODO("Not yet implemented")

  override suspend fun readFrom(input: InputStream): Session {
    TODO("Not yet implemented")
  }

  override suspend fun writeTo(t: Session, output: OutputStream) {
    TODO("Not yet implemented")
  }

}
