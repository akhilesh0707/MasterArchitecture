package plugs

/** Plugin IDs used by the root and app Gradle scripts. */
object BuildPlugins {
    const val ANDROID_APPLICATION = "com.android.application"
    const val KOTLIN_COMPOSE = "org.jetbrains.kotlin.plugin.compose"
    const val ANDROID = "android"
    const val ANDROID_LIBRARY = "android-library"
    const val KSP = "com.google.devtools.ksp"
    const val HILT = "com.google.dagger.hilt.android"
}