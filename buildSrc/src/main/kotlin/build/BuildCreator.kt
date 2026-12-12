package build

import com.android.build.api.dsl.ApplicationBuildType
import com.android.build.api.dsl.LibraryBuildType
import extensions.buildConfigBooleanField
import extensions.buildConfigIntField
import extensions.buildConfigStringField
import extensions.getLocalProperty
import org.gradle.api.NamedDomainObjectContainer
import org.gradle.api.Project

sealed class BuildCreator private constructor(
    val name: String,
    private val buildConfigValues: BuildConfigValues,
) {
    abstract fun create(nameContainer: NamedDomainObjectContainer<ApplicationBuildType>): ApplicationBuildType

    abstract fun createLibrary(nameContainer: NamedDomainObjectContainer<LibraryBuildType>): LibraryBuildType

    protected fun ApplicationBuildType.configureBuildConfig() = buildConfigValues.applyTo(this)

    protected fun LibraryBuildType.configureBuildConfig() = buildConfigValues.applyTo(this)

    class Debug(project: Project) : BuildCreator(
        BuildTypes.DEBUG,
        project.buildConfigValues(
            baseUrlProperty = "dev.debug_endpoint",
            mapKeyProperty = "dev.map_key",
            pinCertificateProperty = "dev.project.certificate_pin",
        ),
    ) {
        override fun create(nameContainer: NamedDomainObjectContainer<ApplicationBuildType>) =
            nameContainer.getByName(name) {
                isMinifyEnabled = Build.Debug.isMinifyEnabled
                enableUnitTestCoverage = Build.Debug.enableUnitTestCoverage
                isDebuggable = Build.Debug.isDebuggable
                versionNameSuffix = Build.Debug.versionNameSuffix
                applicationIdSuffix = Build.Debug.applicationIdSuffix
                isShrinkResources = Build.Debug.isShrinkResources
                configureBuildConfig()
            }

        override fun createLibrary(nameContainer: NamedDomainObjectContainer<LibraryBuildType>) =
            nameContainer.getByName(name) {
                isMinifyEnabled = Build.Debug.isMinifyEnabled
                enableUnitTestCoverage = Build.Debug.enableUnitTestCoverage
                configureBuildConfig()
            }
    }

    class Release(project: Project) : BuildCreator(
        BuildTypes.RELEASE,
        project.buildConfigValues(
            baseUrlProperty = "dev.prod_endpoint",
            mapKeyProperty = "release.map_key",
            pinCertificateProperty = "release.project.certificate_pin",
        ),
    ) {
        override fun create(nameContainer: NamedDomainObjectContainer<ApplicationBuildType>) =
            nameContainer.getByName(name) {
                isMinifyEnabled = Build.Release.isMinifyEnabled
                enableUnitTestCoverage = Build.Release.enableUnitTestCoverage
                isShrinkResources = Build.Release.isShrinkResources
                isDebuggable = Build.Release.isDebuggable
                optimization {
                    enable = Build.Release.isOptimizationEnabled
                }
                configureBuildConfig()
            }

        override fun createLibrary(nameContainer: NamedDomainObjectContainer<LibraryBuildType>) =
            nameContainer.getByName(name) {
                isMinifyEnabled = Build.Release.isMinifyEnabled
                enableUnitTestCoverage = Build.Release.enableUnitTestCoverage
                configureBuildConfig()
            }
    }

    class ReleaseExternalQa(project: Project) : BuildCreator(
        BuildTypes.RELEASE_EXTERNAL_QA,
        project.buildConfigValues(
            baseUrlProperty = "dev.qa_endpoint",
            mapKeyProperty = "dev.map_key",
            pinCertificateProperty = "dev.project.certificate_pin",
        ),
    ) {
        override fun create(nameContainer: NamedDomainObjectContainer<ApplicationBuildType>) =
            nameContainer.create(name) {
                isMinifyEnabled = Build.ReleaseExternalQA.isMinifyEnabled
                enableUnitTestCoverage = Build.ReleaseExternalQA.enableUnitTestCoverage
                isDebuggable = Build.ReleaseExternalQA.isDebuggable
                versionNameSuffix = Build.ReleaseExternalQA.versionNameSuffix
                applicationIdSuffix = Build.ReleaseExternalQA.applicationIdSuffix
                isShrinkResources = Build.ReleaseExternalQA.isShrinkResources
                configureBuildConfig()
            }

        override fun createLibrary(nameContainer: NamedDomainObjectContainer<LibraryBuildType>) =
            nameContainer.create(name) {
                isMinifyEnabled = Build.ReleaseExternalQA.isMinifyEnabled
                enableUnitTestCoverage = Build.ReleaseExternalQA.enableUnitTestCoverage
                configureBuildConfig()
            }
    }
}

private data class BuildConfigValues(
    val baseUrl: String,
    val dbVersion: String,
    val canClearCache: String,
    val mapKey: String,
    val pinCertificate: String,
) {
    fun applyTo(buildType: ApplicationBuildType) {
        buildType.buildConfigStringField(BuildVariables.BASE_URL, baseUrl)
        buildType.buildConfigIntField(BuildVariables.DB_VERSION, dbVersion)
        buildType.buildConfigBooleanField(BuildVariables.CAN_CLEAR_CACHE, canClearCache)
        buildType.buildConfigStringField(BuildVariables.MAP_KEY, mapKey)
        buildType.buildConfigStringField(BuildVariables.PIN_CERTIFICATE, pinCertificate)
    }

    fun applyTo(buildType: LibraryBuildType) {
        buildType.buildConfigStringField(BuildVariables.BASE_URL, baseUrl)
        buildType.buildConfigIntField(BuildVariables.DB_VERSION, dbVersion)
        buildType.buildConfigBooleanField(BuildVariables.CAN_CLEAR_CACHE, canClearCache)
        buildType.buildConfigStringField(BuildVariables.MAP_KEY, mapKey)
        buildType.buildConfigStringField(BuildVariables.PIN_CERTIFICATE, pinCertificate)
    }
}

private fun Project.buildConfigValues(
    baseUrlProperty: String,
    mapKeyProperty: String,
    pinCertificateProperty: String,
) = BuildConfigValues(
    baseUrl = getLocalProperty(baseUrlProperty),
    dbVersion = getLocalProperty("dev.db_version"),
    canClearCache = getLocalProperty("dev.clear_cache"),
    mapKey = getLocalProperty(mapKeyProperty),
    pinCertificate = getLocalProperty(pinCertificateProperty),
)
