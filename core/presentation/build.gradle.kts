import dependencies.debugDependencies
import dependencies.hilt
import dependencies.testDependencies
import dependencies.testImpDependencies

plugins {
  id(plugs.BuildPlugins.ANDROID_LIBRARY)
  id(plugs.BuildPlugins.SHARED_LIBRARY)
}

android {
  namespace = "com.aqube.presentation"
}

dependencies {
  hilt()
  testDependencies()
  testImpDependencies()
  debugDependencies()
}
