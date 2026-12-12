import com.diffplug.gradle.spotless.SpotlessExtension

plugins {
    id("com.diffplug.spotless")
}

configure<SpotlessExtension> {
    format("xml") {
        target("**/*.xml")
        targetExclude("**/build/**/*.xml")
        prettier(mapOf("prettier" to "3.10.2", "@prettier/plugin-xml" to "3.4.2"))
            .config(
                mapOf(
                    "parser" to "xml",
                    "plugins" to listOf("@prettier/plugin-xml"),
                    "tabWidth" to 4,
                    "printWidth" to 80,
                    "useTabs" to false,
                    "xmlQuoteAttributes" to "double",
                    "xmlSelfClosingSpace" to true,
                    "xmlSortAttributesByKey" to true,
                    "xmlWhitespaceSensitivity" to "ignore"
                )
            )
        leadingTabsToSpaces(4)
        trimTrailingWhitespace()
        endWithNewline()
    }

    kotlin {
        target("**/*.kt")
        targetExclude("**/build/**/*.kt", "**/buildSrc/**/*.kt", "**/.*")
        trimTrailingWhitespace()
        leadingTabsToSpaces()
        endWithNewline()
        ktlint("1.8.0")
            .setEditorConfigPath(rootProject.file(".editorconfig"))
            .editorConfigOverride(
                mapOf(
                    "android" to "true",
                    "max_line_length" to "120",
                    "indent_size" to "2"
                )
            )
    }

    java {
        target("**/*.java")
        targetExclude("**/build/**/*.java", "**/buildSrc/**/*.java", "**/.*")
        trimTrailingWhitespace()
        leadingTabsToSpaces()
        endWithNewline()
        googleJavaFormat()
    }

    kotlinGradle {
        target("**/*.gradle.kts", "*.gradle.kts")
        targetExclude("**/build/**/*.gradle.kts")
        trimTrailingWhitespace()
        leadingTabsToSpaces()
        endWithNewline()
        ktlint("1.8.0")
            .setEditorConfigPath(rootProject.file(".editorconfig"))
            .editorConfigOverride(
                mapOf(
                    "android" to "true",
                    "indent_size" to "2"
                )
            )
    }
}

tasks.matching { it.name == "preBuild" }.configureEach {
    dependsOn("spotlessApply")
}
