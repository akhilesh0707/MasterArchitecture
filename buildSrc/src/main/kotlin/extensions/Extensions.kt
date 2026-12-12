package extensions

import com.android.build.api.dsl.ApplicationBuildType
import com.android.build.api.dsl.LibraryBuildType
import org.gradle.api.Project
import java.util.Properties


const val LOCAL_PROPERTIES_FILE_NAME = "dev_credentials.properties"

fun Project.getLocalProperty(propertyName: String): String {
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


fun ApplicationBuildType.buildConfigStringField(name: String, value: String) {
    this.buildConfigField("String", name, value)
}

fun ApplicationBuildType.buildConfigIntField(name: String, value: String) {
    this.buildConfigField("int", name, value)
}

fun ApplicationBuildType.buildConfigBooleanField(name: String, value: String) {
    this.buildConfigField("boolean", name, value)
}

fun LibraryBuildType.buildConfigStringField(name: String, value: String) {
    this.buildConfigField("String", name, value)
}

fun LibraryBuildType.buildConfigIntField(name: String, value: String) {
    this.buildConfigField("int", name, value)
}

fun LibraryBuildType.buildConfigBooleanField(name: String, value: String) {
    this.buildConfigField("boolean", name, value)
}
