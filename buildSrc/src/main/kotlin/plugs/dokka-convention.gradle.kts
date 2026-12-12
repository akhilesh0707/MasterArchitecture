import org.jetbrains.dokka.gradle.engine.parameters.VisibilityModifier

plugins {
    id("org.jetbrains.dokka")
}

dependencies {
    dokkaPlugin("org.jetbrains.dokka:kotlin-as-java-plugin:2.3.1")
}

dokka {
    moduleName.set(project.name)

    dokkaPublications.html {
        outputDirectory.set(file("${rootProject.projectDir}/docs/${project.name}"))
        suppressObviousFunctions.set(false)
        suppressInheritedMembers.set(true)
        offlineMode.set(true) // Prevents network failures on missing external package-lists
    }

    dokkaSourceSets.configureEach {
        suppress.set(name != "clientGoogleDebug")
        documentedVisibilities.set(setOf(VisibilityModifier.Public))
        skipDeprecated.set(false)
        reportUndocumented.set(true)
        skipEmptyPackages.set(true)
        // Let Dokka auto-detect AndroidJVM platform instead of forcing KotlinPlatform.JVM

        val basicSample = file("samples/basic.kt")
        val advancedSample = file("samples/advanced.kt")
        if (basicSample.exists()) samples.from(basicSample)
        if (advancedSample.exists()) samples.from(advancedSample)

        val relativeModulePath = project.projectDir.relativeTo(rootProject.projectDir).path
        sourceLink {
            localDirectory.set(file("src/main/kotlin"))
            remoteUrl.set(
                uri("https://github.com")
            )
            remoteLineSuffix.set("#L")
        }

        jdkVersion.set(11)
        enableKotlinStdLibDocumentationLink.set(true)
        enableJdkDocumentationLink.set(true)
        enableAndroidDocumentationLink.set(true)

        perPackageOption {
            matchingRegex.set("""kotlin($|\.).*""")
            skipDeprecated.set(false)
            reportUndocumented.set(true)
            documentedVisibilities.set(setOf(VisibilityModifier.Public))
        }

        perPackageOption {
            matchingRegex.set(""".*\.internal.*""")
            suppress.set(true)
        }

        suppressGeneratedFiles.set(false)
    }
}

tasks.register("cDokkaHtml") {
    group = "documentation"
    description = "Alias for dokkaGenerateHtml"
    dependsOn("dokkaGenerateHtml")
}

// Run dokka using this command
// ./gradlew cDokkaHtml
