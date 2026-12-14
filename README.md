# MasterArchitecture

MasterArchitecture is a modular Android application and project template built with Kotlin, Jetpack Compose, Gradle Kotlin DSL, and reusable build conventions. It separates the app shell, feature modules, and shared core capabilities so that features can evolve without placing all application code in a single Android module.

> **Project status:** This repository contains working build, dependency-injection, networking, settings-storage, and UI foundations. Some modules and screens are still scaffolding; the presence of a module does not imply that its full product feature is implemented.

## Contents

- [Technology](#technology)
- [Project structure](#project-structure)
- [Architecture and module dependencies](#architecture-and-module-dependencies)
- [Build variants](#build-variants)
- [Requirements](#requirements)
- [Getting started](#getting-started)
- [Build, test, and quality commands](#build-test-and-quality-commands)
- [Build configuration and credentials](#build-configuration-and-credentials)
- [Networking and data settings](#networking-and-data-settings)
- [Build conventions and dependency management](#build-conventions-and-dependency-management)
- [Documentation and reports](#documentation-and-reports)

## Technology

- Kotlin and Gradle Kotlin DSL
- Android Gradle Plugin and Android SDK
- Jetpack Compose and Material 3
- Kotlin Coroutines and Flow
- Hilt dependency injection with KSP
- Retrofit and OkHttp
- AndroidX DataStore with Kotlin serialization
- Spotless/ktlint formatting and Detekt static analysis
- Dokka API documentation

Dependency versions are centralized in `buildSrc/src/main/kotlin/dependencies/DependenciesVersion.kt`; this project does not use a Gradle version catalog.

## Project structure

```text
.
├── app/                    # Android application, Compose entry point, app DI and variant config
├── core/
│   ├── data/                # Networking, interceptors, connectivity, data helpers and result types
│   ├── datastore/           # Serialized app settings and DataStore data source
│   ├── domain/              # Shared domain module (currently minimal scaffolding)
│   └── presentation/        # Shared presentation module (currently minimal scaffolding)
├── features/
│   ├── home/                # Home feature module (currently minimal scaffolding)
│   └── login/               # Login API, request/response models and mapping
├── buildSrc/                # Shared Gradle plugins, dependency helpers and build configuration
├── detekt/                  # Detekt configuration and per-module reports/baselines
├── docs/                    # Generated Dokka output
├── gradle/                  # Gradle wrapper and Gradle daemon JVM configuration
├── settings.gradle.kts      # Included modules and centralized repositories
└── README.md
```

### Modules

| Module | Responsibility |
| --- | --- |
| `:app` | Application entry point, Compose theme and screen shell, app-level Hilt setup, product flavors, build types, and release shrinking. |
| `:features:login` | Login-related Retrofit service, request and response models, remote source, and domain mapping. |
| `:features:home` | Home feature boundary; currently contains only initial scaffolding. |
| `:core:data` | Shared network setup, OkHttp client provider contract and build-type implementations, interceptors, connectivity monitor, configuration providers, and result/error helpers. |
| `:core:datastore` | DataStore configuration, JSON serialization, and app settings operations such as language and recent locations. |
| `:core:domain` | Shared domain boundary; currently contains only initial scaffolding. |
| `:core:presentation` | Shared presentation boundary; currently contains only initial scaffolding. |

## Architecture and module dependencies

The project is organized around app, feature, and core responsibilities. Shared capabilities belong in `core`; feature-specific code belongs in `features`; the app assembles the application and its top-level dependencies.

The dependency helpers in `buildSrc/src/main/kotlin/dependencies/DependenciesProvider.kt` provide explicit module dependencies. The intended direction is:

```text
:app
 ├── :features:login
 ├── :features:home
 └── :core:*

:features:*
 └── shared :core:* modules as needed

:core:*
 └── should not depend on feature modules
```

`settings.gradle.kts` centralizes plugin and library repositories and includes all seven Android modules. Each Android library applies the shared-library convention, which configures common SDK settings, flavors, build types, Kotlin options, and quality/documentation plugins.

## Build variants

The app and shared library modules use two flavor dimensions:

| Dimension | Flavors |
| --- | --- |
| `app` | `client`, `driver` |
| `store` | `google`, `huawei` |

The dimensions combine to create `clientGoogle`, `clientHuawei`, `driverGoogle`, and `driverHuawei` variants. The app additionally defines these build types:

| Build type | Purpose |
| --- | --- |
| `debug` | Debuggable development build; no code shrinking. |
| `release` | Production-oriented build with code and resource shrinking enabled. |
| `releaseExternalQA` | QA build type; not debuggable and without release shrinking. |

For example, `clientGoogleDebug` is the client app for Google distribution in the debug build type. Flavor source sets can provide distribution-specific implementations; the app currently has Google and Huawei `DataProvider` sources, and the data module has build-type-specific OkHttp providers.

The configured application ID is `com.aqube.masterarchitecture`; app flavors and build types add suffixes to distinguish installed variants. The SDK and app identity values are in `buildSrc/src/main/kotlin/build/BuildConfig.kt`.

## Requirements

- Android Studio with support for the Android Gradle Plugin and Kotlin versions configured by this repository
- JDK 21 for the Gradle daemon (configured in `gradle/gradle-daemon-jvm.properties`)
- Android SDK Platform 37, including minor API level 1 as requested by the build
- Android SDK Build Tools and platform tools installed through Android Studio's SDK Manager
- A root-level `dev_credentials.properties` file (see [Build configuration and credentials](#build-configuration-and-credentials))

The Gradle wrapper downloads Gradle 9.9.3 if it is not already installed. Kotlin compilation targets JVM 11; this is separate from the JDK 21 used to run Gradle.

## Getting started

1. Clone the repository and open its root directory in Android Studio.
2. Install the required JDK and Android SDK platform listed above.
3. Create `dev_credentials.properties` in the repository root and fill in the required local values. Do not commit this file or put real credentials in source control.
4. Allow Gradle sync to complete.
5. Select an app variant such as `clientGoogleDebug` in Android Studio's **Build Variants** window, or build it from the command line:

   ```bash
   ./gradlew :app:assembleClientGoogleDebug
   ```

On macOS/Linux, use `./gradlew`. On Windows, use `gradlew.bat`.

## Build, test, and quality commands

Run commands from the repository root.

| Goal | Command |
| --- | --- |
| List available tasks | `./gradlew tasks --all` |
| Assemble a debug APK | `./gradlew :app:assembleClientGoogleDebug` |
| Build all configured modules and variants | `./gradlew build` |
| Run app unit tests for a variant | `./gradlew :app:testClientGoogleDebugUnitTest` |
| Run a module's unit tests | `./gradlew :core:datastore:testClientGoogleDebugUnitTest` |
| Run connected app tests on a device/emulator | `./gradlew :app:connectedClientGoogleDebugAndroidTest` |
| Apply formatting | `./gradlew spotlessApply` |
| Check formatting | `./gradlew spotlessCheck` |
| Run Detekt for a module | `./gradlew :core:data:detekt` |
| Run Detekt tasks across the project | `./gradlew detekt` |
| Generate app API documentation | `./gradlew :app:cDokkaHtml` |
| Generate all module API documentation | `./gradlew cDokkaHtml` |
| Check for dependency updates | `./gradlew dependencyUpdates` |

Variant-specific task names may vary with the installed Android Gradle Plugin; use `./gradlew :app:tasks --all` to see the tasks available in your checkout. Formatting is wired into Android `preBuild` tasks. Detekt is also attached to `preBuild` and can therefore fail a build when it finds issues.

## Build configuration and credentials

Gradle build configuration reads values from `dev_credentials.properties` at the repository root. The file is required during Gradle configuration; missing keys are reported as build configuration errors. Keep it local and use placeholders in documentation or examples.

The following properties are read by `buildSrc`:

| Property | Used for |
| --- | --- |
| `dev.debug_endpoint` | Debug build base URL |
| `dev.prod_endpoint` | Release build base URL |
| `dev.qa_endpoint` | External QA build base URL |
| `dev.db_version` | BuildConfig database version |
| `dev.clear_cache` | BuildConfig cache-clearing flag |
| `dev.map_key` | Debug and QA map key |
| `release.map_key` | Release map key |
| `dev.project.certificate_pin` | Debug and QA certificate pin value |
| `release.project.certificate_pin` | Release certificate pin value |
| `release_key.store` | Release keystore file path |
| `release_store.password` | Release keystore password |
| `release_key.alias` | Release key alias |
| `release_key.password` | Release key password |
| `dev_key.store` | External QA keystore file path |
| `dev_store.password` | External QA keystore password |
| `dev_key.alias` | External QA key alias |
| `dev_key.password` | External QA key password |

String-valued BuildConfig entries must be valid Android Gradle `buildConfigField` literals (including quotes around string literals); integer and boolean values must be valid literals of their respective types. Keystore paths must point to files available on the build machine.

The source code defines build-time fields such as `BASE_URL`, `DB_VERSION`, `CLEAR_CACHE`, `MAP_KEY`, and `PIN_CERTIFICATE`. Never store production secrets in BuildConfig values: values embedded in an Android app can be extracted from the package. Prefer a secure backend and restrict any client-side key by application identity and API scope.

## Networking and data settings

### Networking

The shared data module contains the `OkHttpClientProviderInterface`, network DI setup, a header interceptor, Retrofit service factory helpers, and a connectivity monitor. OkHttp implementations are selected from build-type source sets:

- `src/debug/` for the debug provider
- `src/release/` for the production release provider
- `src/releaseExternalQA/` for the external QA provider

Review the selected provider and its TLS behavior before using a variant with real services. Do not use permissive trust managers or disable certificate checks in production builds. Release endpoint and certificate-pin configuration must match the service environment.

### App settings

The datastore module uses an AndroidX DataStore backed by a JSON serializer for the `AppSettings` model. Its data source exposes a Flow and operations to update the language, add a recent location, and clear locations. The current model includes language and a bounded list of recent locations; it is not an encrypted credential store.

## Build conventions and dependency management

`buildSrc` centralizes shared Gradle build logic:

- `dependencies/DependenciesVersion.kt` holds dependency versions.
- `dependencies/Dependencies.kt` and `DependenciesProvider.kt` define coordinates and reusable dependency groups.
- `build/`, `flavors/`, `signing/`, and `release/` contain shared build values and configuration.
- `plugs/SharedLibraryGradlePlugin.kt` configures common Android library behavior.
- `plugs/spotless-settings.gradle.kts`, `detekt-settings.gradle.kts`, and `dokka-convention.gradle.kts` apply project quality and documentation conventions.

Repositories are declared in `settings.gradle.kts`; project modules should use the existing dependency helpers and shared conventions rather than duplicating versions or repository declarations. Kotlin formatting uses `.editorconfig` and Spotless/ktlint.

## Documentation and reports

- Dokka output is generated under `docs/` by `cDokkaHtml`.
- Detekt uses `detekt/detekt-config.yml` and module-specific baselines/reports under `detekt/<module>/`.
- Spotless formatting and verification tasks are available at the root and per module.
- Gradle dependency update reports are produced by `dependencyUpdates`.

Generated reports and documentation may change when these tasks run. Check the Git diff before including generated files in a commit.

## Author

**Akhilesh Patil** — Principal Android Engineer & Mobile Architect
14+ years of experience building scalable, high-performance mobile applications. Oracle Certified Java Developer. Specialties include multi-modular Android architecture, Jetpack Compose, Kotlin Coroutines/Flow, Clean Architecture (MVVM/MVI), Gradle convention plugins, CI/CD, static analysis, app security, and R8 optimization. Open to remote, Indore, Bengaluru, or Pune opportunities.

**Social profiles:** [GitHub](https://github.com/akhilesh0707) · [LinkedIn](https://www.linkedin.com/in/akhilesh0707/) · [Medium](https://medium.com/@akhilesh0707) · [Stack Overflow](https://stackoverflow.com/users/1548824/akhilesh0707) · [X](https://x.com/akhilesh0707)
