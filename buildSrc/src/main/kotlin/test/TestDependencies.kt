package test

import dependencies.DependenciesVersion

/** Test-only dependency coordinates; Compose test artifacts use the Compose BOM. */
object TestDependencies {
  const val JUNIT = "junit:junit:${DependenciesVersion.JUNIT}"
  const val COROUTINES_TEST =
    "org.jetbrains.kotlinx:kotlinx-coroutines-test:${DependenciesVersion.COROUTINES}"
  const val ANDROIDX_COMPOSE_BOM = "androidx.compose:compose-bom:${DependenciesVersion.COMPOSE_BOM}"
  const val ANDROIDX_COMPOSE_UI_TEST_JUNIT4 = "androidx.compose.ui:ui-test-junit4"
  const val ANDROIDX_ESPRESSO_CORE =
    "androidx.test.espresso:espresso-core:${DependenciesVersion.ESPRESSO_CORE}"
  const val ANDROIDX_JUNIT = "androidx.test.ext:junit:${DependenciesVersion.JUNIT_VERSION}"
  const val ANDROIDX_COMPOSE_UI_TEST_MANIFEST = "androidx.compose.ui:ui-test-manifest"
  const val NAVIGATION_TESTING =
    "androidx.navigation:navigation-testing:${DependenciesVersion.NAVIGATION}"
}
