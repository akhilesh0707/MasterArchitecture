import org.gradle.api.Project
import java.util.Properties


const val LOCAL_PROPERTIES_FILE_NAME = "dev_credentials.properties"

fun Project.getLocalProperties(propertyName: String): String {
    val localPropertyFile = rootProject.file(LOCAL_PROPERTIES_FILE_NAME)
    require(localPropertyFile.isFile) {
        "Missing signing configuration file: ${localPropertyFile.absolutePath}"
    }
    val value = Properties().run {
        localPropertyFile.inputStream().use(::load)
        getProperty(propertyName)
    }
    return requireNotNull(value) {
        "Missing '$propertyName' in ${localPropertyFile.absolutePath}"
    }
}