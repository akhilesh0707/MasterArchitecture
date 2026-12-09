import com.android.build.api.dsl.ApkSigningConfig
import org.gradle.api.NamedDomainObjectContainer
import java.io.File

sealed class BuildSigning(val name: String) {
    abstract fun create(nameContainer: NamedDomainObjectContainer<out ApkSigningConfig>)

    object Debug : BuildSigning(SigningTypes.DEBUG) {
        override fun create(nameContainer: NamedDomainObjectContainer<out ApkSigningConfig>) {
            nameContainer.getByName(name) {
                storeFile = File("path/debug/myKeyStore.jks")
                storePassword = "debug_store_password"
                keyAlias = "debug_key_alias"
                keyPassword = "debug_key_password"
                enableV1Signing = true
                enableV2Signing = true
            }
        }
    }

    object Release : BuildSigning(SigningTypes.RELEASE) {
        override fun create(nameContainer: NamedDomainObjectContainer<out ApkSigningConfig>) {
            nameContainer.create(name) {
                storeFile = File("path/release/myKeyStore.jks")
                storePassword = "release_store_password"
                keyAlias = "release_key_alias"
                keyPassword = "release_key_password"
                enableV1Signing = true
                enableV2Signing = true
            }
        }
    }

    object ReleaseExternalQA : BuildSigning(SigningTypes.RELEASE_EXTERNAL_QA) {
        override fun create(nameContainer: NamedDomainObjectContainer<out ApkSigningConfig>) {
            nameContainer.create(name) {
                storeFile = File("path/releaseExternalQA/myKeyStore.jks")
                storePassword = "release_external_qa_store_password"
                keyAlias = "release_external_qa_key_alias"
                keyPassword = "release_external_qa_key_password"
                enableV1Signing = true
                enableV2Signing = true
            }
        }
    }
}