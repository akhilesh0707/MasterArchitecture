import dependencies.androidCompose
import dependencies.androidX
import dependencies.debugDependencies
import dependencies.domainModule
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
  domainModule()
  androidX()
  androidCompose()
  hilt()
  testDependencies()
  testImpDependencies()
  debugDependencies()
}
