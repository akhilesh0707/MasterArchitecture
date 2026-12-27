import dependencies.androidX
import dependencies.debugDependencies
import dependencies.hilt
import dependencies.navigation
import dependencies.testDependencies
import dependencies.testImpDependencies

plugins {
  id(plugs.BuildPlugins.ANDROID_LIBRARY)
  id(plugs.BuildPlugins.SHARED_LIBRARY)
}

android {
  namespace = "com.aqube.navigator"
}

dependencies {
  androidX()
  navigation()
  hilt()
  testDependencies()
  testImpDependencies()
  debugDependencies()
}
