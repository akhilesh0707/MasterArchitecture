package com.aqube.datastore.settings

import java.util.Locale
import kotlinx.serialization.Serializable

@Serializable
data class AppSettings(
  val appLanguage: Language = Language.ENGLISH,
  val lastKnownLocations: List<Location> = emptyList()
)

@Serializable
data class Location(val lat: Double, val long: Double)

@Serializable
enum class Language {
  ENGLISH,
  HINDI,
  ARABIC,
  SPANISH
}

fun Language.toLocale(): Locale =
  when (this) {
    Language.ENGLISH -> Locale.ENGLISH
    Language.HINDI -> Locale.forLanguageTag("hi")
    Language.ARABIC -> Locale.forLanguageTag("ar")
    Language.SPANISH -> Locale.forLanguageTag("es")
  }
