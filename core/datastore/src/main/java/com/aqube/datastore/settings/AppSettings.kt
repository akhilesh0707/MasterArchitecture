package com.aqube.datastore.settings

import kotlinx.collections.immutable.PersistentList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.serialization.Serializable

@Serializable
data class AppSettings(
  val appLanguage: Language = Language.ENGLISH,
  val lastKnowLocations: PersistentList<Location> = persistentListOf()
)

@Serializable
data class Location(
  val lat: Double,
  val long: Double
)

enum class Language {
  ENGLISH, HINDI, ARABIC, SPANISH
}
