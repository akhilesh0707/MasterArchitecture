import dependencies.androidX
import dependencies.coroutine
import dependencies.debugDependencies
import dependencies.hilt
import dependencies.room
import dependencies.testDependencies
import dependencies.testImpDependencies

plugins {
    id(plugs.BuildPlugins.ANDROID_LIBRARY)
    id(plugs.BuildPlugins.KSP)
}

android {
    namespace = "com.aqube.login"
    compileSdk {
        version = release(37) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        minSdk = 24

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

}

dependencies {
    androidX()
    hilt()
    room()
    coroutine()
    testDependencies()
    testImpDependencies()
    debugDependencies()
}