import dependencies.chucker
import dependencies.dataStoreModule
import dependencies.debugDependencies
import dependencies.domainModule
import dependencies.hilt
import dependencies.okhttp
import dependencies.protoDataStoreModule
import dependencies.retrofit
import dependencies.testDependencies
import dependencies.testImpDependencies

plugins {
  id(plugs.BuildPlugins.ANDROID_LIBRARY)
  id(plugs.BuildPlugins.SHARED_LIBRARY)
}

android {
  namespace = "com.aqube.data"
}

dependencies {
  domainModule()
  dataStoreModule()
  protoDataStoreModule()
  chucker()
  hilt()
  okhttp()
  retrofit()
  testDependencies()
  testImpDependencies()
  debugDependencies()
}
