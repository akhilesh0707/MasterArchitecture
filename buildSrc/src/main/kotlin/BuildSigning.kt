import com.android.build.api.dsl.ApkSigningConfig
import org.gradle.api.NamedDomainObjectContainer
import org.gradle.api.Project
import java.io.File

sealed class BuildSigning(val name: String) {
    abstract fun create(nameContainer: NamedDomainObjectContainer<out ApkSigningConfig>)

    class Debug(private val project: Project) : BuildSigning(SigningTypes.DEBUG) {
        override fun create(nameContainer: NamedDomainObjectContainer<out ApkSigningConfig>) {
            nameContainer.getByName(name) {
                storeFile = File(project.rootProject.rootDir, "debug.keystore")
                storePassword = "android"
                keyAlias = "androiddebugkey"
                keyPassword = "android"
                enableV1Signing = true
                enableV2Signing = true
            }
        }
    }

    class Release(private val project: Project) : BuildSigning(SigningTypes.RELEASE) {
        override fun create(nameContainer: NamedDomainObjectContainer<out ApkSigningConfig>) {
            nameContainer.create(name) {
                storeFile = File(project.getLocalProperties("release_key.store"))
                storePassword = project.getLocalProperties("release_store.password")
                keyAlias = project.getLocalProperties("release_key.alias")
                keyPassword = project.getLocalProperties("release_key.password")
                enableV1Signing = true
                enableV2Signing = true
            }
        }
    }

    class ReleaseExternalQA(private val project: Project) :
        BuildSigning(SigningTypes.RELEASE_EXTERNAL_QA) {
        override fun create(nameContainer: NamedDomainObjectContainer<out ApkSigningConfig>) {
            nameContainer.create(name) {
                storeFile = File(project.getLocalProperties("dev_key.store"))
                storePassword = project.getLocalProperties("dev_store.password")
                keyAlias = project.getLocalProperties("dev_key.alias")
                keyPassword = project.getLocalProperties("dev_key.password")
                enableV1Signing = true
                enableV2Signing = true
            }
        }
    }
}