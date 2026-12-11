import dependencies.androidX
import dependencies.coroutine
import dependencies.debugDependencies
import dependencies.hilt
import dependencies.room
import dependencies.testDependencies
import dependencies.testImpDependencies

plugins {
    id(BuildPlugins.ANDROID_LIBRARY)
    id(BuildPlugins.SHARED_LIBRARY)
}

android {
    namespace = "com.aqube.login"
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
