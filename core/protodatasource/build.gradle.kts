import dependencies.Dependencies.PROTOC
import dependencies.dataStoreModule
import dependencies.debugDependencies
import dependencies.hilt
import dependencies.okhttp
import dependencies.retrofit
import dependencies.testDependencies
import dependencies.testImpDependencies

plugins {
  id(plugs.BuildPlugins.ANDROID_LIBRARY)
  id(plugs.BuildPlugins.GOOGLE_PROTO)
  id(plugs.BuildPlugins.SHARED_LIBRARY)
}

android {
  namespace = "com.aqube.protodatasource"

  protobuf {
    protoc {
      artifact = PROTOC
    }
    generateProtoTasks {
      all().forEach { task ->
        task.plugins {
          create("kotlin").apply {
            option("lite")
          }
        }
        task.plugins {
          create("java").apply {
            option("lite")
          }
        }
      }
    }
  }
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
