import com.android.build.api.dsl.ApplicationBuildType
import org.gradle.api.NamedDomainObjectContainer
import org.gradle.api.Project

sealed class BuildCreator(val name: String) {
    abstract fun create(nameContainer: NamedDomainObjectContainer<ApplicationBuildType>): ApplicationBuildType

    class Debug(private val project: Project) : BuildCreator(BuildTypes.DEBUG) {
        override fun create(nameContainer: NamedDomainObjectContainer<ApplicationBuildType>): ApplicationBuildType {
            return nameContainer.getByName(name) {
                isMinifyEnabled = Build.Debug.isMinifyEnabled
                enableUnitTestCoverage = Build.Debug.enableUnitTestCoverage
                isDebuggable = Build.Debug.isDebuggable
                versionNameSuffix = Build.Debug.versionNameSuffix
                applicationIdSuffix = Build.Debug.applicationIdSuffix
                isShrinkResources = Build.Debug.isShrinkResources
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
            }
        }
    }
}