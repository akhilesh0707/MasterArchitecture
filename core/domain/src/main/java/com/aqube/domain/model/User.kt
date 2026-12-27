package com.aqube.domain.model

import androidx.annotation.Keep
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Keep
@Serializable
data class User(val id: String = "", val fullName: String = "", val email: String = "", val photo: String? = null)

fun User.toJson() =
  Json.encodeToString(this)
fun String.toUser(): User =
  Json.decodeFromString<User>(this)
