package build

/** Build-type settings collected by variant so the app module can apply them consistently. */
sealed class Build {

    open val isMinifyEnabled = false
    open val isShrinkResources = false
    open val isDebuggable = false
    open val applicationIdSuffix = ""
    open val versionNameSuffix = ""
    open val enableUnitTestCoverage = false
    open val isOptimizationEnabled = false

    /** Developer build with debugging and unit-test coverage enabled. */
    object Debug : Build() {
        override val versionNameSuffix = "-DEBUG"
        override val applicationIdSuffix = ".debug"
        override val isMinifyEnabled = false
        override val isShrinkResources = false
        override val isDebuggable = true
        override val enableUnitTestCoverage = true
    }

    /** QA build identity without enabling the debugger in the packaged app. */
    object ReleaseExternalQA : Build() {
        override val versionNameSuffix = "-QA"
        override val applicationIdSuffix = ".externalQA"
        override val isMinifyEnabled = false
        override val isShrinkResources = false
        override val isDebuggable = false
        override val enableUnitTestCoverage = true
    }

    /** Production build with code shrinking and resource shrinking enabled. */
    object Release : Build() {
        override val isMinifyEnabled = true
        override val isShrinkResources = true
        override val isDebuggable = false
        override val enableUnitTestCoverage = false
        override val isOptimizationEnabled = true
    }

}