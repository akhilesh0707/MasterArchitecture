plugins {
    // Plugin IDs are shared from buildSrc and their implementations are on its classpath.
    id(BuildPlugins.KOTLIN_COMPOSE)
    id(BuildPlugins.ANDROID_APPLICATION)
}

android {
    namespace = BuildConfig.APP_ID
    compileSdk {
        // Compose dependencies require Android API 37.1.
        version = release(BuildConfig.COMPILE_SDK_VERSION) {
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
        getByName(BuildTypes.RELEASE) {
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            isMinifyEnabled = Build.Release.isMinifyEnabled
            enableUnitTestCoverage = Build.Release.enableUnitTestCoverage
            isShrinkResources = Build.Release.isShrinkResources
            isDebuggable = Build.Release.isDebuggable
            optimization {
                enable = Build.Release.isOptimizationEnabled
            }
            signingConfig = signingConfigs.getByName(SigningTypes.RELEASE)
        }
        getByName(BuildTypes.DEBUG) {
            isMinifyEnabled = Build.Debug.isMinifyEnabled
            enableUnitTestCoverage = Build.Debug.enableUnitTestCoverage
            isDebuggable = Build.Debug.isDebuggable
            versionNameSuffix = Build.Debug.versionNameSuffix
            applicationIdSuffix = Build.Debug.applicationIdSuffix
            isShrinkResources = Build.Debug.isShrinkResources
        }

        create(BuildTypes.RELEASE_EXTERNAL_QA) {
            isMinifyEnabled = Build.ReleaseExternalQA.isMinifyEnabled
            enableUnitTestCoverage = Build.ReleaseExternalQA.enableUnitTestCoverage
            isDebuggable = Build.ReleaseExternalQA.isDebuggable
            versionNameSuffix = Build.ReleaseExternalQA.versionNameSuffix
            applicationIdSuffix = Build.ReleaseExternalQA.applicationIdSuffix
            isMinifyEnabled = Build.ReleaseExternalQA.isMinifyEnabled
            isShrinkResources = Build.ReleaseExternalQA.isShrinkResources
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
    }
}

dependencies {
    // The Compose BOM keeps Compose library versions aligned.
    implementation(platform(Dependencies.ANDROIDX_COMPOSE_BOM))
    implementation(Dependencies.ANDROIDX_ACTIVITY_COMPOSE)
    implementation(Dependencies.ANDROIDX_COMPOSE_MATERIAL3)
    implementation(Dependencies.ANDROIDX_COMPOSE_UI)
    implementation(Dependencies.ANDROIDX_COMPOSE_UI_GRAPHICS)
    implementation(Dependencies.ANDROIDX_COMPOSE_UI_TOOLING_PREVIEW)
    implementation(Dependencies.ANDROIDX_CORE_KTX)
    implementation(Dependencies.ANDROIDX_LIFECYCLE_RUNTIME_KTX)
    testImplementation(TestDependencies.JUNIT)
    // Android tests need their own BOM constraint because configurations are isolated.
    androidTestImplementation(platform(TestDependencies.ANDROIDX_COMPOSE_BOM))
    androidTestImplementation(TestDependencies.ANDROIDX_COMPOSE_UI_TEST_JUNIT4)
    androidTestImplementation(TestDependencies.ANDROIDX_ESPRESSO_CORE)
    androidTestImplementation(TestDependencies.ANDROIDX_JUNIT)
    debugImplementation(TestDependencies.ANDROIDX_COMPOSE_UI_TEST_MANIFEST)
    debugImplementation(Dependencies.ANDROIDX_COMPOSE_UI_TOOLING)
}