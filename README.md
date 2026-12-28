# MasterArchitecture

MasterArchitecture is a production-grade, multi-module Android application and reference architecture built with Kotlin, Jetpack Compose, Gradle Kotlin DSL, and reusable `buildSrc` conventions. It separates the application shell, isolated vertical feature slices, and shared core infrastructure so multiple squads and app personas (`client` / `driver`) can evolve without coupling into a monolithic module.

> **Project status:** This repository contains working build conventions, dependency injection, variant-hardened networking, Protobuf/JSON persistence, event-driven navigation, and UI state foundations across **10 modules**. Some modules and screens remain scaffolding; the presence of a module does not imply that its full product feature is implemented.

## Contents

- [Technology](#technology)
- [Architecture and module topology](#architecture-and-module-topology)
- [Architecture Decision Records (ADRs)](#architecture-decision-records-adrs)
- [Project structure](#project-structure)
- [Build variants](#build-variants)
- [Requirements](#requirements)
- [Getting started](#getting-started)
- [Build, test, and quality commands](#build-test-and-quality-commands)
- [Build configuration and credentials](#build-configuration-and-credentials)
- [Networking and data settings](#networking-and-data-settings)
- [Build conventions and dependency management](#build-conventions-and-dependency-management)
- [Documentation and reports](#documentation-and-reports)
- [Author](#author)

---

## Technology

- **Language & Build:** Kotlin, Gradle Kotlin DSL (`Gradle 9.9.3`), JDK 21 daemon / JVM 11 bytecode target
- **Android Platform:** Android Gradle Plugin, Android SDK Platform 37 (including minor API level 1)
- **UI & State:** Jetpack Compose, Material 3, `StateRenderer` UDF pattern
- **Concurrency & DI:** Kotlin Coroutines & Flow, Hilt dependency injection with KSP
- **Networking:** Retrofit, OkHttp (build-type isolated providers), `SessionAuthenticator`, `ConnectivityInterceptor`
- **Persistence:** AndroidX DataStore (Kotlin Serialization) & Protocol Buffers (`data.proto`)
- **Quality & Docs:** Spotless, ktlint, Detekt static analysis, Dokka API documentation (`cDokkaHtml`), Gradle Dependency Updates

Dependency versions are centralized in `buildSrc/src/main/kotlin/dependencies/DependenciesVersion.kt`; this project does not use a Gradle TOML version catalog so version constants and dependency helper functions share type-safe Kotlin abstractions.

---

## Architecture and module topology

The project enforces a **unidirectional dependency graph** across **10 modules** (`:app` -> `:features:*` -> `:core:*`). Shared capabilities live in `:core:*`, feature-specific code lives in `:features:*` with zero compile-time awareness of sibling features, and `:app` assembles the application and its top-level dependencies.

```text
                          +------------------+
                          |       :app       |
                          +--------+---------+
           +-----------------------+-----------------------+
           v                       v                       v
  +-----------------+     +-----------------+     +-----------------+
  | :features:login |     | :features:signup|     | :features:home  |
  +--------+--------+     +--------+--------+     +--------+--------+
           +-----------------------+-----------------------+
  +----------------+---------------+---------------+----------------+
  v                v               v               v                v
+----------+ +------------+ +-------------+ +--------------+ +--------------+
|:core:data| |:core:domain| |:core:navig. | |:core:present.| |:core:datast. |
+----+-----+ +------------+ +-------------+ +--------------+ +--------------+
     |
     v
+---------------------+
|:core:protodatasource|
+---------------------+
```

The dependency helpers in `buildSrc/src/main/kotlin/dependencies/DependenciesProvider.kt` provide explicit module dependencies. The intended direction is:

```text
:app
 ├── :features:login
 ├── :features:signup
 ├── :features:home
 └── :core:*

:features:*
 └── shared :core:* modules as needed (never sibling :features:*)

:core:*
 └── should not depend on :features:* or :app
```

`settings.gradle.kts` centralizes plugin and library repositories (`RepositoriesMode.FAIL_ON_PROJECT_REPOS`), scopes `google()` plugin lookups via `includeGroupByRegex`, pins JDK toolchains via `foojay-resolver-convention`, and includes all 10 Android modules. Each Android library applies `SharedLibraryGradlePlugin`, which configures common SDK settings, flavors, build types, consumer ProGuard rules, Kotlin options, and quality/documentation plugins.

---

## Architecture Decision Records (ADRs)

### ADR-001: Feature-Encapsulated Clean Architecture vs. Monolithic Shared Layers
- **Context:** Placing every feature's `UseCase`, `ServiceApi`, and `Mapper` inside `:core:domain` and `:core:data` turns core modules into bottlenecks that recompile on every feature change and create cross-squad merge contention.
- **Decision:** Keep `:core:domain` and `:core:data` focused on cross-cutting primitives (`UseCase`, `AsyncUseCase`, `OutCome`, `OkHttpClientProvider`, `SessionAuthenticator`, `ConnectivityInterceptor`), while letting complex features like `:features:login` encapsulate their own internal `data`, `domain` (`LoginUseCase`), and `presentation` (`LoginViewModel`, `LoginValidator`, `LoginProtocol`) layers.
- **Trade-offs:**
    - *Pros:* True squad autonomy, minimal incremental rebuild blast radius, and clear code ownership.
    - *Cons:* Requires code review and Detekt discipline to prevent accidental duplication of utility helpers across features.

### ADR-002: Event-Driven `:core:navigator` for Decoupled Cross-Feature Routing
- **Context:** Direct navigation calls between `:features:login`, `:features:signup`, and `:features:home` create transitive coupling and make multi-persona (`client` vs. `driver`) routing rigid.
- **Decision:** Centralize destination contracts (`Screens`, `NavigationDestination`, `LoginDestination`, `SignUpDestination`, `HomeDestination`) and emit `NavigatorEvent` streams via `AppNavigator` / `AppNavigatorViewModel`, observed at `:app` (`GraphDestinations` / `RoutingActivity`).
- **Trade-offs:**
    - *Pros:* Feature ViewModels remain pure and unit-testable without `NavController` coupling, and features stay strictly parallel in Gradle's build graph.
    - *Cons:* Adding a new screen requires registering its destination contract in `:core:navigator`.

### ADR-003: Separating `:core:datastore` (JSON Settings) and `:core:protodatasource` (Protobuf)
- **Context:** Mixing user preferences with session/binary schemas—or leaking generated Protobuf classes into upper layers—couples consumers to serialization details and complicates schema evolution.
- **Decision:** Isolate `data.proto` schemas, `PreferencesSerializer`, and `SessionSerializer` inside `:core:protodatasource` (`PreferencesDataStore`, `SessionDataStore`), while `:core:datastore` handles JSON-serialized `AppSettings` (`language`, bounded recent locations).
- **Trade-offs:**
    - *Pros:* Keeps Protobuf plugin and codegen overhead isolated to one module and prevents generated proto types from leaking into UI or domain layers.
    - *Cons:* Requires explicit mapping between storage models and domain/data models.

### ADR-004: Build-Type Isolated `OkHttpClientProvider` & Multi-Dimensional Flavors
- **Context:** Supporting two app personas (`client`, `driver`) across two stores (`google`, `huawei`) and three build types (`debug`, `releaseExternalQA`, `release`) risks shipping permissive TLS or debug interceptors in production.
- **Decision:** Model `app` x `store` flavor dimensions in `buildSrc`, provide store-specific `DataProvider` implementations in `google`/`huawei` source sets, and isolate `OkHttpClientProvider` + `network_security_config.xml` across `debug`, `releaseExternalQA`, and `release` source sets.
- **Trade-offs:**
    - *Pros:* Compile-time guarantee that production builds enforce strict certificate pinning and R8 shrinking while QA builds retain controlled diagnostics.
    - *Cons:* Higher variant matrix (`clientGoogle`, `clientHuawei`, `driverGoogle`, `driverHuawei` x 3 build types = 12 variants) increases full-matrix build time.

### ADR-005: `buildSrc` Precompiled Convention Plugins & `preBuild` Quality Gates
- **Context:** Manual code reviews lose Principal/Staff leverage when spent on formatting, complexity drift, or missing R8 rules across 10 modules.
- **Decision:** Centralize SDK/signing config and bundle **Spotless**, **ktlint**, **Detekt**, and **Dokka** inside `buildSrc` (`SharedLibraryGradlePlugin`), wiring formatting and static analysis directly into Android `preBuild` tasks alongside per-module `consumer-rules.keep`.
- **Trade-offs:**
    - *Pros:* Uniform code quality, automated documentation, and safe R8 consumer rules across every module before code reaches PR review.
    - *Cons:* Edits to `buildSrc` invalidate Gradle's build cache across modules, and `preBuild` hooks fail local builds immediately on lint/Detekt violations.

---

## Project structure

```text
.
├── app/                         # Application shell, Hilt root, RoutingActivity, flavor DataProviders
│   └── src/
│       ├── main/                # MainActivity, GraphDestinations, Compose Theme, keepRules
│       ├── google/              # Google Play flavor DataProvider & resources
│       ├── huawei/              # Huawei AppGallery flavor DataProvider & resources
│       └── debug | release | releaseExternalQA/  # Variant-specific network_security_config.xml
├── core/
│   ├── data/                    # OkHttp/Retrofit factory, SessionAuthenticator, ConnectivityInterceptor, ErrorHandler
│   ├── datastore/               # JSON-serialized AppSettings and DataStore data source
│   ├── domain/                  # Shared UseCase / AsyncUseCase, OutCome result wrapper, User & Error models
│   ├── navigator/               # Decoupled AppNavigator, Screens, Destinations & NavigatorEvents
│   ├── presentation/            # StateRenderer & reusable Loading / Empty / Error Compose views
│   └── protodatasource/         # Protobuf schemas (data.proto), SessionDataStore & PreferencesDataStore
├── features/
│   ├── home/                    # Home feature boundary (initial scaffolding)
│   ├── login/                   # Self-contained Clean Architecture (data / domain / presentation)
│   └── signup/                  # Sign-up feature boundary (initial scaffolding)
├── buildSrc/                    # Shared Gradle plugins, dependency helpers, flavors, signing & build config
├── detekt/                      # Detekt configuration and per-module reports/baselines
├── docs/                        # Generated Dokka output
├── gradle/                      # Gradle wrapper and Gradle daemon JVM configuration
├── settings.gradle.kts          # Included 10 modules, regex-scoped pluginManagement & centralized repos
└── README.md
```

### Modules

| Module | Responsibility |
| --- | --- |
| `:app` | Application entry point (`MasterArchitectureApplication`), `RoutingActivity`, Compose theme and top-level `GraphDestinations`, app-level Hilt setup, product flavors, build types, and release shrinking. |
| `:features:login` | Self-contained login journey with feature-scoped `data` (`LoginServiceApi`, `LoginRemote`, `LoginMapper`), `domain` (`LoginUseCase`), and `presentation` (`LoginViewModel`, `LoginValidator`, `LoginProtocol`, `LoginScreen`). |
| `:features:signup` | Sign-up feature boundary (`SignUpScreen`); currently contains initial scaffolding. |
| `:features:home` | Post-authentication home feature boundary (`HomeScreen`); currently contains initial scaffolding. |
| `:core:navigator` | Event-driven navigation engine (`AppNavigator`, `NavigatorEvent`, `Screens`, destination contracts, and `AppNavigatorViewModel`) for decoupled cross-feature routing. |
| `:core:data` | Shared network setup, `OkHttpClientProviderInterface` and build-type implementations, `SessionAuthenticator`, `ConnectivityInterceptor`, `HeaderInterceptor`, `NetworkMonitorImp`, `ServiceFactory`, and `ErrorHandler`. |
| `:core:datastore` | DataStore configuration, Kotlin JSON serialization (`AppSettingsSerializer`), and `AppSettingsDataSource` operations such as language and bounded recent locations. |
| `:core:protodatasource` | Protocol Buffers (`data.proto`) schemas, serializers (`PreferencesSerializer`, `SessionSerializer`), and typed `SessionDataStore` / `PreferencesDataStore` managers. |
| `:core:domain` | Shared domain primitives (`UseCase`, `AsyncUseCase`, `OutCome` result wrapper, `User`, `ErrorMessage`). |
| `:core:presentation` | Shared UI state orchestration (`StateRenderer`) and reusable Compose views (`LoadingFullScreenView`, `LoadingPopupView`, `EmptyScreenView`, `ErrorFullScreenView`, `ErrorPopupView`). |

---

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
| `release` | Production-oriented build with R8 code and resource shrinking enabled. |
| `releaseExternalQA` | QA build type; not debuggable and without release shrinking. |

For example, `clientGoogleDebug` is the client app for Google distribution in the debug build type. Flavor source sets provide distribution-specific implementations (`google` and `huawei` `DataProvider` sources in `:app`), while `:core:data` provides build-type-specific `OkHttpClientProvider` implementations.

The configured application ID is `com.aqube.masterarchitecture`; app flavors and build types add suffixes to distinguish installed variants. The SDK and app identity values are in `buildSrc/src/main/kotlin/build/BuildConfig.kt`.

---

## Requirements

- Android Studio with support for the Android Gradle Plugin and Kotlin versions configured by this repository
- **JDK 21** for the Gradle daemon (configured in `gradle/gradle-daemon-jvm.properties`)
- **Android SDK Platform 37**, including minor API level 1 as requested by the build
- Android SDK Build Tools and platform tools installed through Android Studio's SDK Manager
- A root-level `dev_credentials.properties` file (see [Build configuration and credentials](#build-configuration-and-credentials))

The Gradle wrapper downloads **Gradle 9.9.3** if it is not already installed. Kotlin compilation targets **JVM 11**; this is separate from the JDK 21 used to run Gradle.

---

## Getting started

1. Clone the repository and open its root directory in Android Studio.
2. Install the required JDK and Android SDK platform listed above.
3. Create `dev_credentials.properties` in the repository root and fill in the required local values. Do not commit real credentials or keystores to source control.
4. Allow Gradle sync to complete.
5. Select an app variant such as `clientGoogleDebug` in Android Studio's **Build Variants** window, or build it from the command line:

   ```bash
   ./gradlew :app:assembleClientGoogleDebug
   ```

On macOS/Linux, use `./gradlew`. On Windows, use `gradlew.bat`.

---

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

---

## Build configuration and credentials

Gradle build configuration reads values from `dev_credentials.properties` at the repository root. The file is required during Gradle configuration; missing keys are reported as build configuration errors. Keep sensitive values local and use placeholders in version-controlled templates or documentation.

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

---

## Networking and data settings

### Networking

The shared `:core:data` module contains `OkHttpClientProviderInterface`, network DI setup, `SessionAuthenticator`, `ConnectivityInterceptor`, `HeaderInterceptor`, `ServiceFactory`, and `NetworkMonitorImp`. OkHttp implementations are selected from build-type source sets:

- `src/debug/` for the debug provider
- `src/release/` for the production release provider
- `src/releaseExternalQA/` for the external QA provider

Review the selected provider and its TLS behavior before using a variant with real services. Do not use permissive trust managers or disable certificate checks in production builds. Release endpoint and certificate-pin configuration must match the service environment.

### Persistence (`:core:datastore` & `:core:protodatasource`)

- **App settings (`:core:datastore`):** Uses AndroidX DataStore backed by a Kotlin JSON serializer for the `AppSettings` model, exposing a `Flow` and operations to update language and bounded recent locations. It is not an encrypted credential store.
- **Typed Protobuf storage (`:core:protodatasource`):** Uses Protocol Buffers (`data.proto`) with dedicated `SessionDataStore` and `PreferencesDataStore` managers to isolate binary schema serialization from upper layers.

---

## Build conventions and dependency management

`buildSrc` centralizes shared Gradle build logic:

- `dependencies/DependenciesVersion.kt` holds dependency versions.
- `dependencies/Dependencies.kt` and `DependenciesProvider.kt` define coordinates and reusable dependency groups.
- `build/`, `flavors/`, `signing/`, and `release/` contain shared build values and configuration.
- `plugs/SharedLibraryGradlePlugin.kt` configures common Android library behavior.
- `plugs/spotless-settings.gradle.kts`, `ktlint-settings.gradle.kts`, `detekt-settings.gradle.kts`, `dokka-convention.gradle.kts`, and `update-dependencies.gradle.kts` apply project quality, dependency audit, and documentation conventions.

Repositories are declared in `settings.gradle.kts`; project modules should use the existing dependency helpers and shared conventions rather than duplicating versions or repository declarations. Kotlin formatting uses `.editorconfig` and Spotless/ktlint.

---

## Documentation and reports

- Dokka output is generated under `docs/` by `cDokkaHtml`.
- Detekt uses `detekt/detekt-config.yml` and module-specific baselines/reports under `detekt/<module>/`.
- Spotless formatting and verification tasks are available at the root and per module.
- Gradle dependency update reports are produced by `dependencyUpdates` (`reports/dependencyUpdates/report.html`).

Generated reports and documentation may change when these tasks run. Check the Git diff before including generated files in a commit.

---

## Author

**Akhilesh Patil** — Principal Android Engineer & Mobile Architect
14+ years of experience building scalable, high-performance mobile applications. Oracle Certified Java Developer. Specialties include multi-modular Android architecture, Jetpack Compose, Kotlin Coroutines/Flow, Clean Architecture (MVVM/MVI), Gradle convention plugins, CI/CD, static analysis, app security, and R8 optimization. Open to remote, Indore, Bengaluru, or Pune opportunities.

**Social profiles:** [GitHub](https://github.com/akhilesh0707) · [LinkedIn](https://www.linkedin.com/in/akhilesh0707/) · [Medium](https://medium.com/@akhilesh0707) · [Stack Overflow](https://stackoverflow.com/users/1548824/akhilesh0707) · [X](https://x.com/akhilesh0707)
