package plugs

import build.BuildConfig
import build.BuildCreator
import build.BuildDimensions
import com.android.build.api.dsl.LibraryExtension
import flavors.BuildFlavor
import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile
import signing.BuildSigning
import signing.SigningTypes

class SharedLibraryGradlePlugin : Plugin<Project> {
    override fun apply(project: Project) {
        project.addPluginConfiguration()
        project.addAndroidConfiguration()
        project.applyKotlinOptions()
    }

    private fun Project.addPluginConfiguration() {
        pluginManager.apply(BuildPlugins.KOTLIN_COMPOSE)
        pluginManager.apply(BuildPlugins.KSP)
        pluginManager.apply(BuildPlugins.HILT)
        /* pluginManager.apply(BuildPlugins.KTLINT)*/// removed kt lint as we have spotless and detekt
        pluginManager.apply(BuildPlugins.SPOTLESS)
        pluginManager.apply(BuildPlugins.DETEKT)
        pluginManager.apply(BuildPlugins.UPDATE_DEPENDENCIES_VERSIONS)
        pluginManager.apply(BuildPlugins.DOKKA_REPORT)
        pluginManager.apply(BuildPlugins.KOTLIN_SERIALIZATION)
    }

    private fun Project.addAndroidConfiguration() {
        extensions.getByType(LibraryExtension::class.java).apply {

            compileSdk {
                version = release(BuildConfig.COMPILE_SDK_VERSION) {
                    minorApiLevel = BuildConfig.COMPILE_SDK_MINOR_VERSION
                }
            }

            defaultConfig {
                minSdk = BuildConfig.MIN_SDK_VERSION
                testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
            }

            // Create signing configs before build types reference them.
            signingConfigs {
                BuildSigning.Release(project).create(this)
                BuildSigning.ReleaseExternalQA(project).create(this)
                BuildSigning.Debug(project).create(this)
            }

            buildTypes {
                // Build profile values are centralized in buildSrc/Build.kt.
                BuildCreator.Release(project).createLibrary(this).apply {
                    proguardFiles(
                        getDefaultProguardFile("proguard-android-optimize.txt"),
                        "proguard-rules.pro"
                    )
                    signingConfig = signingConfigs.getByName(SigningTypes.RELEASE)
                }

                BuildCreator.Debug(project).createLibrary(this).apply {
                    signingConfig = signingConfigs.getByName(SigningTypes.DEBUG)
                }

                BuildCreator.ReleaseExternalQa(project).createLibrary(this).apply {
                    signingConfig = signingConfigs.getByName(SigningTypes.RELEASE_EXTERNAL_QA)
                }
            }

            compileOptions {
                sourceCompatibility = JavaVersion.VERSION_11
                targetCompatibility = JavaVersion.VERSION_11
            }

            flavorDimensions.add(BuildDimensions.APP)
            flavorDimensions.add(BuildDimensions.STORE)
            // Flavor config
            productFlavors {
                BuildFlavor.Google.createLibrary(this)
                BuildFlavor.Huawei.createLibrary(this)
                BuildFlavor.Driver.createLibrary(this)
                BuildFlavor.Client.createLibrary(this)
            }

            buildFeatures {
                compose = true
                buildConfig = true
            }
        }
    }

    private fun Project.applyKotlinOptions() {
        tasks.withType<KotlinCompile>().configureEach {
            compilerOptions {
                jvmTarget.set(JvmTarget.JVM_11)
            }
        }
    }
}
