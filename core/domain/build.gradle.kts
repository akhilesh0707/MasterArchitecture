import dependencies.debugDependencies
import dependencies.testDependencies
import dependencies.testImpDependencies

plugins {
    id(plugs.BuildPlugins.ANDROID_LIBRARY)
    id(plugs.BuildPlugins.SHARED_LIBRARY)
}

android {
    namespace = "com.aqube.domain"
}

dependencies {
    testDependencies()
    testImpDependencies()
    debugDependencies()
}
