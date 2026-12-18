package plugs

/** Plugin IDs used by the root and app Gradle scripts. */
object BuildPlugins {
    const val ANDROID_APPLICATION = "com.android.application"
    const val KOTLIN_COMPOSE = "org.jetbrains.kotlin.plugin.compose"
    const val KOTLIN_ANDROID = "org.jetbrains.kotlin.android"
    const val ANDROID = "android"
    const val ANDROID_LIBRARY = "android-library"
    const val SHARED_LIBRARY = "masterarchitecture.shared-library"
    const val KSP = "com.google.devtools.ksp"
    const val HILT = "com.google.dagger.hilt.android"
    const val KTLINT = "ktlint-settings"
    const val SPOTLESS = "spotless-settings"
    const val DETEKT = "detekt-settings"
    const val UPDATE_DEPENDENCIES_VERSIONS = "update-dependencies"
    const val DOKKA_REPORT = "dokka-convention"
    const val KOTLIN_SERIALIZATION = "org.jetbrains.kotlin.plugin.serialization"
    const val GOOGLE_PROTO = "com.google.protobuf"
}
