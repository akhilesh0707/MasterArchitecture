import io.gitlab.arturbosch.detekt.Detekt
import io.gitlab.arturbosch.detekt.DetektCreateBaselineTask
import io.gitlab.arturbosch.detekt.report.ReportMergeTask

plugins {
    id("io.gitlab.arturbosch.detekt")
}
val detektVersion = "1.23.8"

detekt {
    toolVersion = detektVersion
    source.setFrom("src/main/java", "src/main/kotlin")
    parallel = true
    config.setFrom("${rootProject.projectDir}/detekt/detekt-config.yml")
    buildUponDefaultConfig = false
    allRules = false
    baseline = file("${rootProject.projectDir}/detekt/${project.name}/detekt-baseline.xml")
    disableDefaultRuleSets = false
    debug = false
    ignoreFailures = false
    ignoredBuildTypes = listOf("release")
    ignoredFlavors = listOf("huawei")
    ignoredVariants = listOf("googleRelease")
    basePath = projectDir.absolutePath
}

dependencies {
    detektPlugins("io.gitlab.arturbosch.detekt:detekt-formatting:$detektVersion")
    detektPlugins("io.nlopez.compose.rules:detekt:0.7.0")
}

tasks.withType<Detekt>().configureEach {
    include("**/*.kt", "**/*.kts")
    exclude(
        "**/build/**",
        "**/resources/**",
        "**/*Test*/**",
        "**/tmp/**",
        "**/generated/**"
    )
    reports {
        xml {
            required.set(true)
            outputLocation.set(file("${rootProject.projectDir}/detekt/${project.name}/detekt-report.xml"))
        }
        html {
            required.set(true)
            outputLocation.set(file("${rootProject.projectDir}/detekt/${project.name}/detekt-report.html"))
        }
        sarif {
            required.set(true)
            outputLocation.set(file("${rootProject.projectDir}/detekt/${project.name}/detekt-report.sarif"))
        }
        md {
            required.set(true)
            outputLocation.set(file("${rootProject.projectDir}/detekt/${project.name}/detekt-report.md"))
        }
        txt {
            required.set(true)
            outputLocation.set(file("${rootProject.projectDir}/detekt/${project.name}/detekt-report.txt"))
        }
    }
    jvmTarget = JavaVersion.VERSION_11.toString()
}

tasks.withType<DetektCreateBaselineTask>().configureEach {
    jvmTarget = JavaVersion.VERSION_11.toString()
}

tasks.register<ReportMergeTask>("reportMerge") {
    group = "reporting"
    description = "Merges all detekt reports into one report file."
    output.set(file("${rootProject.projectDir}/detekt/merged-detekt-report.xml"))
    dependsOn("detekt")
}

/*
In Gradle with Detekt, the detektBaseline task is used to create or update a baseline file.
 The baseline file is a record of existing issues in the codebase that you want to exclude
  from being reported as new issues in future Detekt runs.
   This is particularly useful when you are introducing Detekt to an existing codebase,
 as it allows you to focus on new issues rather than addressing existing ones immediately

tasks.named("detekt") {
    dependsOn("detektBaseline")
    dependsOn(":features:login:detektBaseline")
    dependsOn(":features:home:detektBaseline")
    dependsOn(":features:signup:detektBaseline")
    dependsOn(":core:data:detektBaseline")
    dependsOn(":core:domain:detektBaseline")
    dependsOn(":core:presentation:detektBaseline")
    dependsOn(":core:datastore:detektBaseline")
    dependsOn(":core:navigator:detektBaseline")
}
*/

tasks.named("preBuild") {
    dependsOn("detekt")
}
