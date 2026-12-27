import build.BuildConfig
import build.BuildCreator
import build.BuildDimensions
import dependencies.androidX
import dependencies.coroutine
import dependencies.dataModule
import dependencies.dataStore
import dependencies.dataStoreModule
import dependencies.debugDependencies
import dependencies.domainModule
import dependencies.hilt
import dependencies.hiltCompose
import dependencies.homeModule
import dependencies.loginModule
import dependencies.navigatorModule
import dependencies.okhttp
import dependencies.presentationModule
import dependencies.protoDataStoreModule
import dependencies.retrofit
import dependencies.room
import dependencies.signupModule
import dependencies.testDependencies
import dependencies.testImpDependencies
import flavors.BuildFlavor
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import release.ReleaseConfig
import signing.BuildSigning
import signing.SigningTypes
import test.TestBuildConfig

plugins {
  id(plugs.BuildPlugins.KOTLIN_COMPOSE)
  id(plugs.BuildPlugins.ANDROID_APPLICATION)
  id(plugs.BuildPlugins.KSP)
  id(plugs.BuildPlugins.HILT)
  // id(plugs.BuildPlugins.KTLINT) removed ktlint as we have spotless and detekt
  id(plugs.BuildPlugins.SPOTLESS)
  id(plugs.BuildPlugins.DETEKT)
  id(plugs.BuildPlugins.UPDATE_DEPENDENCIES_VERSIONS)
  id(plugs.BuildPlugins.DOKKA_REPORT)
}

kotlin {
  compilerOptions {
    jvmTarget.set(JvmTarget.JVM_11)
  }
}

android {
  namespace = BuildConfig.APP_ID
  compileSdk {
    // Compose dependencies require Android API 37.1.
    version =
      release(BuildConfig.COMPILE_SDK_VERSION) {
        minorApiLevel = BuildConfig.COMPILE_SDK_MINOR_VERSION
      }
  }

  defaultConfig {
    applicationId = BuildConfig.APP_ID
    minSdk = BuildConfig.MIN_SDK_VERSION
    targetSdk = BuildConfig.TARGET_SDK_VERSION
    versionCode = ReleaseConfig.VERSION_CODE
    versionName = ReleaseConfig.VERSION_NAME
    testInstrumentationRunner = TestBuildConfig.TEST_INSTRUMENTATION_RUNNER
  }

  // Create signing configs before build types reference them.
  signingConfigs {
    BuildSigning.Release(project).create(this)
    BuildSigning.ReleaseExternalQA(project).create(this)
    BuildSigning.Debug(project).create(this)
  }

  buildTypes {
    // Build profile values are centralized in buildSrc/Build.kt.
    BuildCreator.Release(project).create(this).apply {
      proguardFiles(
        getDefaultProguardFile("proguard-android-optimize.txt"),
        "proguard-rules.pro"
      )
      signingConfig = signingConfigs.getByName(SigningTypes.RELEASE)
    }

    BuildCreator.Debug(project).create(this).apply {
      signingConfig = signingConfigs.getByName(SigningTypes.DEBUG)
    }

    BuildCreator.ReleaseExternalQa(project).create(this).apply {
      signingConfig = signingConfigs.getByName(SigningTypes.RELEASE_EXTERNAL_QA)
    }
  }

  // Flavor dimensions determine which product flavor combinations Gradle creates.
  flavorDimensions.add(BuildDimensions.APP)
  flavorDimensions.add(BuildDimensions.STORE)

  // Flavor config
  productFlavors {
    BuildFlavor.Google.create(this)
    BuildFlavor.Huawei.create(this)
    BuildFlavor.Driver.create(this)
    BuildFlavor.Client.create(this)
  }

  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
  }
  buildFeatures {
    compose = true
    buildConfig = true
  }
}

dependencies {
  // Modules
  homeModule()
  loginModule()
  signupModule()
  dataModule() // not needed for testing added here
  dataStoreModule()
  protoDataStoreModule()
  domainModule()
  presentationModule()
  navigatorModule()
  // Dependencies
  androidX()
  hilt()
  hiltCompose()
  room()
  coroutine()
  retrofit()
  okhttp()
  dataStore()
  // Testing
  testDependencies()
  testImpDependencies()
  debugDependencies()
}
