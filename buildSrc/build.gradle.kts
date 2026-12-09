import org.gradle.kotlin.dsl.`kotlin-dsl`
import org.gradle.kotlin.dsl.repositories

plugins {
    `kotlin-dsl`
}

repositories {
    google()
    mavenCentral()
}

dependencies {
    // Keep these plugin versions aligned with DependenciesVersion.
    api(kotlin("gradle-plugin:2.5.0"))
    api("org.jetbrains.kotlin:compose-compiler-gradle-plugin:2.5.0")
    implementation("com.android.tools.build:gradle:9.3.3")
}
