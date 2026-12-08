// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    id(BuildPlugins.ANDROID_APPLICATION) version DependenciesVersion.AGP apply false
    id(BuildPlugins.KOTLIN_COMPOSE) version DependenciesVersion.KOTLIN apply false
}