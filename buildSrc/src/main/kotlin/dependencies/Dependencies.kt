package dependencies

/** Production dependency coordinates; Compose versions come from its BOM. */
object Dependencies {
    const val ANDROIDX_CORE_KTX = "androidx.core:core-ktx:${DependenciesVersion.CORE_KTX}"
    const val ANDROIDX_LIFECYCLE_RUNTIME_KTX =
        "androidx.lifecycle:lifecycle-runtime-ktx:${DependenciesVersion.LIFECYCLE_RUNTIME_KTX}"
    const val ANDROIDX_ACTIVITY_COMPOSE =
        "androidx.activity:activity-compose:${DependenciesVersion.ACTIVITY_COMPOSE}"
    const val ANDROIDX_COMPOSE_BOM = "androidx.compose:compose-bom:${DependenciesVersion.COMPOSE_BOM}"
    const val ANDROIDX_COMPOSE_UI = "androidx.compose.ui:ui"
    const val ANDROIDX_COMPOSE_UI_GRAPHICS = "androidx.compose.ui:ui-graphics"
    const val ANDROIDX_COMPOSE_UI_TOOLING = "androidx.compose.ui:ui-tooling"
    const val ANDROIDX_COMPOSE_UI_TOOLING_PREVIEW = "androidx.compose.ui:ui-tooling-preview"
    const val ANDROIDX_COMPOSE_MATERIAL3 = "androidx.compose.material3:material3"
}