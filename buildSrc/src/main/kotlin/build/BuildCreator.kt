package build

import com.android.build.api.dsl.ApplicationBuildType
import com.android.build.api.dsl.LibraryBuildType
import extensions.buildConfigBooleanField
import extensions.buildConfigIntField
import extensions.buildConfigStringField
import extensions.getLocalProperty
import org.gradle.api.NamedDomainObjectContainer
import org.gradle.api.Project

sealed class BuildCreator(val name: String) {
    abstract fun create(nameContainer: NamedDomainObjectContainer<ApplicationBuildType>): ApplicationBuildType
    abstract fun createLibrary(nameContainer: NamedDomainObjectContainer<LibraryBuildType>): LibraryBuildType

    class Debug(private val project: Project) : BuildCreator(BuildTypes.DEBUG) {
        override fun create(nameContainer: NamedDomainObjectContainer<ApplicationBuildType>): ApplicationBuildType {
            return nameContainer.getByName(name) {
                isMinifyEnabled = Build.Debug.isMinifyEnabled
                enableUnitTestCoverage = Build.Debug.enableUnitTestCoverage
                isDebuggable = Build.Debug.isDebuggable
                versionNameSuffix = Build.Debug.versionNameSuffix
                applicationIdSuffix = Build.Debug.applicationIdSuffix
                isShrinkResources = Build.Debug.isShrinkResources

                buildConfigStringField(
                    BuildVariables.BASE_URL,
                    project.getLocalProperty("dev.debug_endpoint")
                )
                buildConfigIntField(
                    BuildVariables.DB_VERSION,
                    project.getLocalProperty("dev.db_version")
                )
                buildConfigBooleanField(
                    BuildVariables.CAN_CLEAR_CACHE,
                    project.getLocalProperty("dev.clear_cache")
                )
                buildConfigStringField(
                    BuildVariables.MAP_KEY,
                    project.getLocalProperty("dev.map_key")
                )
                buildConfigStringField(
                    BuildVariables.PIN_CERTIFICATE,
                    project.getLocalProperty("dev.project.certificate_pin")
                )
            }
        }

        override fun createLibrary(nameContainer: NamedDomainObjectContainer<LibraryBuildType>): LibraryBuildType {
            return nameContainer.getByName(name) {
                isMinifyEnabled = Build.Debug.isMinifyEnabled
                enableUnitTestCoverage = Build.Debug.enableUnitTestCoverage
            }
        }
    }

    class Release(private val project: Project) : BuildCreator(BuildTypes.RELEASE) {
        override fun create(nameContainer: NamedDomainObjectContainer<ApplicationBuildType>): ApplicationBuildType {
            return nameContainer.getByName(name) {
                isMinifyEnabled = Build.Release.isMinifyEnabled
                enableUnitTestCoverage = Build.Release.enableUnitTestCoverage
                isShrinkResources = Build.Release.isShrinkResources
                isDebuggable = Build.Release.isDebuggable
                optimization {
                    enable = Build.Release.isOptimizationEnabled
                }

                buildConfigStringField(
                    BuildVariables.BASE_URL,
                    project.getLocalProperty("dev.prod_endpoint")
                )
                buildConfigIntField(
                    BuildVariables.DB_VERSION,
                    project.getLocalProperty("dev.db_version")
                )
                buildConfigBooleanField(
                    BuildVariables.CAN_CLEAR_CACHE,
                    project.getLocalProperty("dev.clear_cache")
                )
                buildConfigStringField(
                    BuildVariables.MAP_KEY,
                    project.getLocalProperty("release.map_key")
                )
                buildConfigStringField(
                    BuildVariables.PIN_CERTIFICATE,
                    project.getLocalProperty("release.project.certificate_pin")
                )
            }
        }

        override fun createLibrary(nameContainer: NamedDomainObjectContainer<LibraryBuildType>): LibraryBuildType {
            return nameContainer.getByName(name) {
                isMinifyEnabled = Build.Release.isMinifyEnabled
                enableUnitTestCoverage = Build.Release.enableUnitTestCoverage
            }
        }
    }

    class ReleaseExternalQa(private val project: Project) : BuildCreator(BuildTypes.RELEASE_EXTERNAL_QA) {
        override fun create(nameContainer: NamedDomainObjectContainer<ApplicationBuildType>): ApplicationBuildType {
            return nameContainer.create(name) {
                isMinifyEnabled = Build.ReleaseExternalQA.isMinifyEnabled
                enableUnitTestCoverage = Build.ReleaseExternalQA.enableUnitTestCoverage
                isDebuggable = Build.ReleaseExternalQA.isDebuggable
                versionNameSuffix = Build.ReleaseExternalQA.versionNameSuffix
                applicationIdSuffix = Build.ReleaseExternalQA.applicationIdSuffix
                isMinifyEnabled = Build.ReleaseExternalQA.isMinifyEnabled
                isShrinkResources = Build.ReleaseExternalQA.isShrinkResources

                buildConfigStringField(
                    BuildVariables.BASE_URL,
                    project.getLocalProperty("dev.qa_endpoint")
                )
                buildConfigIntField(
                    BuildVariables.DB_VERSION,
                    project.getLocalProperty("dev.db_version")
                )
                buildConfigBooleanField(
                    BuildVariables.CAN_CLEAR_CACHE,
                    project.getLocalProperty("dev.clear_cache")
                )
                buildConfigStringField(
                    BuildVariables.MAP_KEY,
                    project.getLocalProperty("dev.map_key")
                )
                buildConfigStringField(
                    BuildVariables.PIN_CERTIFICATE,
                    project.getLocalProperty("dev.project.certificate_pin")
                )
            }
        }

        override fun createLibrary(nameContainer: NamedDomainObjectContainer<LibraryBuildType>): LibraryBuildType {
            return nameContainer.create(name) {
                isMinifyEnabled = Build.ReleaseExternalQA.isMinifyEnabled
                enableUnitTestCoverage = Build.ReleaseExternalQA.enableUnitTestCoverage
            }
        }
    }
}
