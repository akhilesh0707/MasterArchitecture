sealed class Build {

    open val isMinifyEnabled = false
    open val isShrinkResources = false
    open val isDebuggable = false
    open val applicationIdSuffix = ""
    open val versionNameSuffix = ""
    open val enableUnitTestCoverage = false
    open val isOptimizationEnabled = false

    object Debug : Build() {
        override val versionNameSuffix = "-DEBUG"
        override val applicationIdSuffix = ".debug"
        override val isMinifyEnabled = false
        override val isShrinkResources = false
        override val isDebuggable = true
        override val enableUnitTestCoverage = true
        override val isOptimizationEnabled = false
    }

    object ReleaseExternalQA : Build() {
        override val versionNameSuffix = "-QA"
        override val applicationIdSuffix = ".externalQA"
        override val isMinifyEnabled = false
        override val isShrinkResources = false
        override val isDebuggable = false
        override val enableUnitTestCoverage = true
        override val isOptimizationEnabled = false
    }

    object Release : Build() {
        override val isMinifyEnabled = true
        override val isShrinkResources = true
        override val isDebuggable = false
        override val enableUnitTestCoverage = false
        override val isOptimizationEnabled = true
    }

}