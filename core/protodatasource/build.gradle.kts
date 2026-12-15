import dependencies.dataStoreModule
import dependencies.debugDependencies
import dependencies.hilt
import dependencies.okhttp
import dependencies.retrofit
import dependencies.testDependencies
import dependencies.testImpDependencies

plugins {
  id(plugs.BuildPlugins.ANDROID_LIBRARY)
  id(plugs.BuildPlugins.SHARED_LIBRARY)
}

android {
  namespace = "com.aqube.protodatasource"
}

dependencies {
  dataStoreModule()
  hilt()
  okhttp()
  retrofit()
  testDependencies()
  testImpDependencies()
  debugDependencies()
}
