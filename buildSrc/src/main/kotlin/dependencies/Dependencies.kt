package dependencies

/** Production dependency coordinates; Compose versions come from its BOM. */
object Dependencies {
  const val ANDROIDX_CORE_KTX = "androidx.core:core-ktx:${DependenciesVersion.CORE_KTX}"
  const val ANDROIDX_LIFECYCLE_RUNTIME_KTX =
    "androidx.lifecycle:lifecycle-runtime-ktx:${DependenciesVersion.LIFECYCLE_RUNTIME_KTX}"
  const val ANDROIDX_ACTIVITY_COMPOSE =
    "androidx.activity:activity-compose:${DependenciesVersion.ACTIVITY_COMPOSE}"
  const val ANDROIDX_ACTIVITY_KTX = "androidx.activity:activity-ktx:${DependenciesVersion.ACTIVITY_KTX}"
  const val GOOGLE_MATERIAL = "com.google.android.material:material:${DependenciesVersion.MATERIAL}"
  const val COMPOSE_MATERIAL = "androidx.compose.material:material:${DependenciesVersion.COMPOSE_MATERIAL}"
  const val COMPOSE_RUNTIME = "androidx.lifecycle:lifecycle-runtime-compose:${DependenciesVersion.COMPOSE_RUNTIME}"
  const val ANDROIDX_COMPOSE_BOM =
    "androidx.compose:compose-bom:${DependenciesVersion.COMPOSE_BOM}"
  const val ANDROIDX_COMPOSE_UI = "androidx.compose.ui:ui"
  const val ANDROIDX_COMPOSE_UI_GRAPHICS = "androidx.compose.ui:ui-graphics"
  const val ANDROIDX_COMPOSE_UI_TOOLING = "androidx.compose.ui:ui-tooling"
  const val ANDROIDX_COMPOSE_UI_TOOLING_PREVIEW = "androidx.compose.ui:ui-tooling-preview"
  const val ANDROIDX_COMPOSE_MATERIAL3 = "androidx.compose.material3:material3"

  // Hilt
  const val HILT_ANDROID = "com.google.dagger:hilt-android:${DependenciesVersion.HILT}"
  const val HILT_COMPILER = "com.google.dagger:hilt-compiler:${DependenciesVersion.HILT}"
  const val KOTLIN_METADATA_JVM = "org.jetbrains.kotlin:kotlin-metadata-jvm:${DependenciesVersion.KOTLIN}"
  const val ANDROIDX_HILT_COMPILER = "androidx.hilt:hilt-compiler:${DependenciesVersion.HILT_COMPOSE}"

  // Hilt Compose
  const val HILT_NAVIGATION_COMPOSE = "androidx.hilt:hilt-navigation-compose:${DependenciesVersion.HILT_COMPOSE}"

  // Retrofit and OkHttp
  const val RETROFIT = "com.squareup.retrofit2:retrofit:${DependenciesVersion.RETROFIT}"
  const val RETROFIT_GSON_CONVERTER =
    "com.squareup.retrofit2:converter-gson:${DependenciesVersion.RETROFIT}"
  const val OKHTTP = "com.squareup.okhttp3:okhttp:${DependenciesVersion.OKHTTP}"
  const val OKHTTP_LOGGING_INTERCEPTOR =
    "com.squareup.okhttp3:logging-interceptor:${DependenciesVersion.OKHTTP}"

  // Room
  const val ROOM_RUNTIME = "androidx.room:room-runtime:${DependenciesVersion.ROOM}"
  const val ROOM_COMPILER = "androidx.room:room-compiler:${DependenciesVersion.ROOM}"
  const val ROOM_KTX = "androidx.room:room-ktx:${DependenciesVersion.ROOM}"

  // Coroutines
  const val COROUTINES_ANDROID =
    "org.jetbrains.kotlinx:kotlinx-coroutines-android:${DependenciesVersion.COROUTINES}"
  const val COROUTINES_CORE =
    "org.jetbrains.kotlinx:kotlinx-coroutines-core:${DependenciesVersion.COROUTINES}"
  const val COROUTINES_PLAY_SERVICES =
    "org.jetbrains.kotlinx:kotlinx-coroutines-play-services:${DependenciesVersion.COROUTINES}"
  const val COROUTINE_LIFECYCLE_VIEWMODEL =
    "androidx.lifecycle:lifecycle-viewmodel-ktx:${DependenciesVersion.LIFECYCLE_VIEWMODEL_KTX}"

  // Navigation
  const val NAVIGATION_FRAGMENT_KTX =
    "androidx.navigation:navigation-fragment-ktx:${DependenciesVersion.NAVIGATION}"
  const val NAVIGATION_UI_KTX =
    "androidx.navigation:navigation-ui-ktx:${DependenciesVersion.NAVIGATION}"
  const val NAVIGATION_COMPOSE =
    "androidx.navigation:navigation-compose:${DependenciesVersion.NAVIGATION}"

  // Gson
  const val GOOGLE_GSON = "com.google.code.gson:gson:${DependenciesVersion.GSON}"

  // Jetpack DataStore (Replaces SharedPreferences)
  const val DATASTORE_PREFERENCES = "androidx.datastore:datastore-preferences:${DependenciesVersion.DATASTORE}"

  // Optional: Official Tink encryption support for sensitive data (e.g., auth tokens)
  const val DATASTORE_TINK = "androidx.datastore:datastore-tink:${DependenciesVersion.DATASTORE}"
  const val KOTLINX_COLLECTIONS_IMMUTABLE =
    "org.jetbrains.kotlinx:kotlinx-collections-immutable:${DependenciesVersion.KOTLINX_COLLECTIONS_IMMUTABLE}"
  const val KOTLINX_SERIALIZATION_JSON =
    "org.jetbrains.kotlinx:kotlinx-serialization-json:${DependenciesVersion.KOTLINX_SERIALIZATION_JSON}"

  const val PROTOBUF_JAVA_LITE = "com.google.protobuf:protobuf-javalite:${DependenciesVersion.PROTOBUF_LITE}"
  const val PROTOBUF_KOTLIN_LITE = "com.google.protobuf:protobuf-kotlin-lite:${DependenciesVersion.PROTOBUF_LITE}"
  const val PROTOC = "com.google.protobuf:protoc:${DependenciesVersion.PROTOBUF_LITE}"
  const val CHUCKER_LIBRARY = "com.github.chuckerteam.chucker:library:${DependenciesVersion.CHUCKER}"
  const val CHUCKER_NO_OP = "com.github.chuckerteam.chucker:library-no-op:${DependenciesVersion.CHUCKER}"
}
