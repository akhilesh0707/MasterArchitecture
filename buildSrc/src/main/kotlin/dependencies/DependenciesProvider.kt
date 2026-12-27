package dependencies

import org.gradle.api.artifacts.dsl.DependencyHandler
import test.TestDependencies

fun DependencyHandler.androidX() {
  platformImplementation(platform(Dependencies.ANDROIDX_COMPOSE_BOM))
  implementation(Dependencies.ANDROIDX_CORE_KTX)
  implementation(Dependencies.ANDROIDX_LIFECYCLE_RUNTIME_KTX)
  implementation(Dependencies.ANDROIDX_ACTIVITY_COMPOSE)
  implementation(Dependencies.ANDROIDX_COMPOSE_UI)
  implementation(Dependencies.ANDROIDX_COMPOSE_UI_GRAPHICS)
  implementation(Dependencies.ANDROIDX_COMPOSE_UI_TOOLING)
  implementation(Dependencies.ANDROIDX_COMPOSE_UI_TOOLING_PREVIEW)
  implementation(Dependencies.ANDROIDX_COMPOSE_MATERIAL3)
}

fun DependencyHandler.androidUi() {
  implementation(Dependencies.ANDROIDX_ACTIVITY_KTX)
  implementation(Dependencies.GOOGLE_MATERIAL)
}

fun DependencyHandler.androidCompose() {
  implementation(Dependencies.COMPOSE_MATERIAL)
  implementation(Dependencies.COMPOSE_RUNTIME)
}

fun DependencyHandler.testDependencies() {
  testImplementation(TestDependencies.JUNIT)
}

fun DependencyHandler.testImpDependencies() {
  androidTestPlatformImplementation(platform(TestDependencies.ANDROIDX_COMPOSE_BOM))
  androidTestImplementation(TestDependencies.ANDROIDX_COMPOSE_UI_TEST_JUNIT4)
  androidTestImplementation(TestDependencies.ANDROIDX_ESPRESSO_CORE)
  androidTestImplementation(TestDependencies.ANDROIDX_JUNIT)
  androidTestImplementation(TestDependencies.COROUTINES_TEST)
}

fun DependencyHandler.debugDependencies() {
  platformImplementation(platform(Dependencies.ANDROIDX_COMPOSE_BOM))
  debugImplementation(TestDependencies.ANDROIDX_COMPOSE_UI_TEST_MANIFEST)
  debugImplementation(Dependencies.ANDROIDX_COMPOSE_UI_TOOLING)
}

fun DependencyHandler.coroutine() {
  implementation(Dependencies.COROUTINES_ANDROID)
  implementation(Dependencies.COROUTINES_CORE)
  implementation(Dependencies.COROUTINES_PLAY_SERVICES)
  implementation(Dependencies.COROUTINE_LIFECYCLE_VIEWMODEL)
}

fun DependencyHandler.retrofit() {
  implementation(Dependencies.RETROFIT)
  implementation(Dependencies.RETROFIT_GSON_CONVERTER)
}

fun DependencyHandler.okhttp() {
  implementation(Dependencies.OKHTTP)
  implementation(Dependencies.OKHTTP_LOGGING_INTERCEPTOR)
}

fun DependencyHandler.hilt() {
  implementation(Dependencies.HILT_ANDROID)
  ksp(Dependencies.HILT_COMPILER)
  ksp(Dependencies.KOTLIN_METADATA_JVM)
  ksp(Dependencies.ANDROIDX_HILT_COMPILER)
}

fun DependencyHandler.hiltCompose() {
  implementation(Dependencies.HILT_NAVIGATION_COMPOSE)
}

fun DependencyHandler.navigationCompose() {
  implementation(Dependencies.NAVIGATION_COMPOSE)
}

fun DependencyHandler.navigation() {
  implementation(Dependencies.NAVIGATION_FRAGMENT_KTX)
  implementation(Dependencies.NAVIGATION_UI_KTX)
}

fun DependencyHandler.gson() {
  implementation(Dependencies.GOOGLE_GSON)
}

fun DependencyHandler.room() {
  implementation(Dependencies.ROOM_KTX)
  implementation(Dependencies.ROOM_RUNTIME)
  ksp(Dependencies.ROOM_COMPILER)
}

fun DependencyHandler.dataStore() {
  implementation(Dependencies.DATASTORE_PREFERENCES)
  implementation(Dependencies.DATASTORE_TINK)
  implementation(Dependencies.KOTLINX_COLLECTIONS_IMMUTABLE)
  implementation(Dependencies.KOTLINX_SERIALIZATION_JSON)
}

fun DependencyHandler.protobuf() {
  implementation(Dependencies.PROTOBUF_JAVA_LITE)
  implementation(Dependencies.PROTOBUF_KOTLIN_LITE)
}

fun DependencyHandler.chucker() {
  debugImplementation(Dependencies.CHUCKER_LIBRARY)
  releaseImplementation(Dependencies.CHUCKER_NO_OP)
}

// Core modules
fun DependencyHandler.dataModule() = moduleImplementation(project(":core:data"))
fun DependencyHandler.domainModule() = moduleImplementation(project(":core:domain"))
fun DependencyHandler.presentationModule() = moduleImplementation(project(":core:presentation"))
fun DependencyHandler.dataStoreModule() = moduleImplementation(project(":core:datastore"))
fun DependencyHandler.protoDataStoreModule() = moduleImplementation(project(":core:protodatasource"))
fun DependencyHandler.navigatorModule() = moduleImplementation(project(":core:navigator"))

// Feature modules
fun DependencyHandler.loginModule() = moduleImplementation(project(":features:login"))
fun DependencyHandler.homeModule() = moduleImplementation(project(":features:home"))
fun DependencyHandler.signupModule() = moduleImplementation(project(":features:signup"))
