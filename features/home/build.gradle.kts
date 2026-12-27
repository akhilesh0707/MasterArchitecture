import dependencies.androidCompose
import dependencies.androidUi
import dependencies.androidX
import dependencies.coroutine
import dependencies.dataModule
import dependencies.debugDependencies
import dependencies.domainModule
import dependencies.hilt
import dependencies.navigation
import dependencies.navigationCompose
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
  namespace = "com.aqube.home"
}

dependencies {
  dataModule()
  domainModule()
  presentationModule()
  navigatorModule()
  androidX()
  androidUi()
  androidCompose()
  navigation()
  navigationCompose()
  hilt()
  retrofit()
  room()
  coroutine()
  testDependencies()
  testImpDependencies()
  debugDependencies()
}
