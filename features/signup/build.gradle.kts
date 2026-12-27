import dependencies.androidCompose
import dependencies.androidUi
import dependencies.androidX
import dependencies.coroutine
import dependencies.dataModule
import dependencies.debugDependencies
import dependencies.domainModule
import dependencies.hilt
import dependencies.hiltCompose
import dependencies.navigatorModule
import dependencies.presentationModule
import dependencies.retrofit
import dependencies.room
import dependencies.testDependencies
import dependencies.testImpDependencies

plugins {
  id(plugs.BuildPlugins.ANDROID_LIBRARY)
  id(plugs.BuildPlugins.SHARED_LIBRARY)
}

android {
  namespace = "com.aqube.signup"
}

dependencies {
  // Modules
  dataModule()
  domainModule()
  presentationModule()
  navigatorModule()
  // Dependencies
  androidX()
  androidUi()
  androidCompose()
  hilt()
  hiltCompose()
  retrofit()
  room()
  coroutine()
  testDependencies()
  testImpDependencies()
  debugDependencies()
}
