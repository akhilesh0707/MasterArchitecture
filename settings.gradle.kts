pluginManagement {
    repositories {
        google {
            // Limit Google's plugin repository to Android and AndroidX plugin groups.
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    // Centralize dependency repositories instead of declaring them per module.
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "MasterArchitecture"
include(":app")
include(":features:login")
include(":features:home")
include(":core:data")
include(":core:domain")
include(":core:presentation")
include(":core:datastore")
include(":core:protodatasource")
include(":core:navigator")
include(":features:signup")
