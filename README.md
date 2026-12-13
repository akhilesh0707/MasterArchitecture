# MasterArchitecture 🏗️

A production-grade, **Multi-Modular Android Architecture** template engineered for scalability, strict code quality, build performance, and release security. Built with **Kotlin**, **Jetpack Compose**, **Hilt**, **Coroutines/Flow**, and centralized **`buildSrc` Convention Plugins**.

![Kotlin](https://shields.io)
![Jetpack Compose](https://shields.io)
![Gradle](https://shields.io)
![Hilt](https://shields.io)

---

## 🏛️ Architecture & Modularization

The project follows **Clean Architecture** and **Feature-Based Modularization** with strict dependency boundaries to maximize parallel Gradle builds and isolate business logic:

```text
MasterArchitecture/
├── app/                     # Application entry point, DI graph assembly, navigation root & release R8 config
├── core/                    # Shared infrastructure (networking, connectivity, interceptors, common UI/utils)
├── features/                # Isolated vertical feature modules
│   └── login/               # Authentication feature (UI, ViewModel, Domain, Data & consumer ProGuard rules)
├── buildSrc/                # Centralized Gradle convention plugins & dependency version management
│   └── src/main/kotlin/
│       └── plugs/           # Reusable build plugins (Detekt, Spotless, Dokka, Dependency Updates)
├── detekt/                  # Static analysis ruleset, per-module baselines & merged XML/HTML/SARIF reports
└── gradle/                  # Gradle wrapper & Version Catalog configuration
```

### Dependency Flow
* **`:app`** depends on `:features:*` and `:core`.
* **`:features:*`** depends only on `:core` (never directly on other feature modules).
* **`:core`** has zero knowledge of feature modules.

---

## ✨ Key Engineering Highlights

### 1. Centralized Build Logic (`buildSrc` Convention Plugins)
Instead of duplicating Gradle boilerplate across modules, build configurations are encapsulated into reusable Kotlin DSL convention plugins inside `buildSrc`:
* **Shared Android & Library Plugins:** Standardized SDK targets, JVM toolchains, Compose compiler setup, and KSP configuration.
* **Automated Dependency Auditing:** Integrated `com.github.ben-manes.versions` (`dependencyUpdates`) with pre-release filtering (`rejectPreReleases = true`) and constraint checks to generate HTML upgrade reports.

### 2. Automated Code Quality & Formatting Gates
Every build enforces consistent style and static analysis automatically:
* **[Spotless](https://github.com):** Single formatting orchestrator running **ktlint** (for `.kt` and `.gradle.kts` synced with `.editorconfig`), **Prettier** (for XML, JSON, YAML, and Markdown), and **google-java-format** (for Java).
* **[Detekt](https://detekt.dev):** Static code analyzer with custom **Jetpack Compose rules** (`io.nlopez.compose.rules`), per-module baselines, and cross-module report merging (`merged-detekt-report.xml`).
* **[Dokka](https://github.com):** Automated API documentation generation (`dokkaGenerateHtml`) with `kotlin-as-java` support and direct GitHub source line anchors.

### 3. High-Performance & Secure Networking Layer
* **Zero Main-Thread Startup Overhead:** Uses Hilt's `dagger.Lazy<OkHttpClient>` wrapped inside OkHttp's `Call.Factory` so `SSLContext`, `Dispatcher`, and connection pools initialize lazily on a background thread during the first network request.
* **Environment-Aware TLS & Pinning:** Separates `DebugOkHttpClientProvider` (for local proxy inspection) from `ReleaseOkHttpClientProvider` (enforcing strict TLS and `CertificatePinner`).
* **Dynamic Header Injection & Redaction:** Stateless lambda providers (`() -> String`, `() -> Locale`) inject auth tokens and locale headers at request time while redacting sensitive headers in non-debug builds.
* **Reactive Connectivity Monitoring:** Uses `ConnectivityManager` capability checks (`NET_CAPABILITY_INTERNET` & `NET_CAPABILITY_VALIDATED`) to verify real internet availability.

### 4. Release Hardening (R8 / ProGuard)
* Library modules expose modular **`consumer-rules.pro`** files for Retrofit, Gson (`@SerializedName`), and OkHttp while keeping minification centralized in `:app`.

---

## 🚀 Useful Gradle Commands

| Task | Command | Description |
| :--- | :--- | :--- |
| **Format Code** | `./gradlew spotlessApply` | Auto-formats Kotlin, Gradle scripts, XML, JSON, YAML, and Java files |
| **Verify Formatting** | `./gradlew spotlessCheck` | Validates code formatting across all modules (CI check) |
| **Static Analysis** | `./gradlew detekt --continue` | Runs Detekt across all modules and generates merged XML/HTML/SARIF reports |
| **Generate Docs** | `./gradlew cDokkaHtml` | Builds HTML API documentation for all modules into `docs/` |
| **Check Dependencies** | `./gradlew dependencyUpdates` | Generates an HTML report of stable dependency & Gradle updates |

---

## 👨‍💻 Author

**Akhilesh Patil** — Principal Android Engineer & Mobile Architect  
[![GitHub](https://shields.io)](https://github.com)
[![LinkedIn](https://shields.io)](https://linkedin.com)




# MasterArchitecture — Future Improvements & TODO

## 1. Networking & Connectivity (`:core` / `:data`)
- [ ] **Reactive Connectivity Flow:** Add a `Flow<Boolean>` (`callbackFlow` + `ConnectivityManager.NetworkCallback`) in `NetworkMonitorImp` to observe real-time online/offline states in Compose UI.
- [ ] **Validated Internet Check:** Check `NET_CAPABILITY_INTERNET`, `NET_CAPABILITY_VALIDATED`, and `TRANSPORT_VPN` in `NetworkMonitorImp` to avoid false positives on captive portals.
- [ ] **Release SSL Pinning:** Keep trust-all `X509TrustManager` strictly in `src/debug/` and use OkHttp `CertificatePinner` (with primary + backup pins) in `src/release/`.
- [ ] **Hilt Wildcard Safety:** Add `@JvmSuppressWildcards` on `() -> String` and `() -> Locale` in `ConfigModule` / `InterceptorsModule` if Dagger/Hilt reports wildcard binding mismatches.
- [ ] **JSON Serialization Upgrade (Optional):** Migrate from Gson (`@Keep` + `@SerializedName`) to `kotlinx.serialization` (`@Serializable`) for reflection-free parsing and stricter null-safety.

## 2. Result & Error Handling (`OutCome<T>`)
- [ ] **Covariant Sealed Interface:** Refactor `OutCome<T>` to `sealed interface Outcome<out T>` with `data class Success<out T>`, `data class Error`, and `data object Empty` for value equality in unit tests.
- [ ] **Decouple `UseCase`:** Move `accept(useCase)` out of `Outcome` into a `suspend fun <T> Outcome<T>.accept(useCase: UseCase<T>)` extension function and add `.map { ... }` / `.onSuccess { ... }` helpers.

## 3. Build Logic & Static Analysis (`buildSrc`)
- [ ] **Single Formatting Pipeline:** Keep **Spotless** (`ktlint` + `Prettier`) for formatting and **Detekt** strictly for static analysis (remove standalone `ktlint` plugin and `detekt-formatting`).
- [ ] **Detekt Baseline Hygiene:** Keep `detektBaseline` decoupled from automatic `detekt` runs so new issues are caught rather than auto-baselined.
