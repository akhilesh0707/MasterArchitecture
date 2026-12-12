import com.github.benmanes.gradle.versions.updates.DependencyUpdatesTask

plugins {
    id("io.github.ben-manes.versions")
}

tasks.named<DependencyUpdatesTask>("dependencyUpdates").configure {
    // Replaces the old isNonStable + resolutionStrategy boilerplate
    rejectPreReleases = true
    checkConstraints = true

    // Optional parameters (preserved from your old file)
    checkForGradleUpdate = true
    outputFormatter = "html"
    outputDir = "${rootProject.projectDir}/reports/dependencyUpdates"
    reportfileName = "report"
}
// Use this command to generate report
// ./gradlew dependencyUpdates
