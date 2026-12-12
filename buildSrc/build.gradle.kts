import org.gradle.kotlin.dsl.`kotlin-dsl`
import org.gradle.kotlin.dsl.repositories

plugins {
    `kotlin-dsl`
}

gradlePlugin {
    plugins {
        register("sharedLibrary") {
            id = "masterarchitecture.shared-library"
            implementationClass = "plugs.SharedLibraryGradlePlugin"
        }
    }
}

repositories {
    google()
    mavenCentral()
    gradlePluginPortal()
}

dependencies {
    // Keep these plugin versions aligned with DependenciesVersion.
    api(kotlin("gradle-plugin:2.5.0"))
    api("org.jetbrains.kotlin:compose-compiler-gradle-plugin:2.5.0")
    implementation("com.android.tools.build:gradle:9.5.3")
    implementation("com.google.devtools.ksp:symbol-processing-gradle-plugin:2.3.15")
    implementation("com.google.dagger:hilt-android-gradle-plugin:2.61") // // Hilt
    implementation("com.diffplug.spotless:spotless-plugin-gradle:8.12.0") // Spotless
    implementation("io.gitlab.arturbosch.detekt:detekt-gradle-plugin:1.23.8") // Detekt-gradle-plugin
    implementation("io.github.ben-manes.versions:io.github.ben-manes.versions.gradle.plugin:0.67.0") // App lib version update
    implementation("org.jetbrains.dokka:dokka-gradle-plugin:2.3.1")  // Dokka reporting
}
