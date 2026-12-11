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
    detektPlugins("io.nlopez.compose.rules:detekt:0.6.10")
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

tasks.named("detekt") {
   // dependsOn(":app:detektBaseline")
   // dependsOn(":features:login:detektBaseline")
}

tasks.named("preBuild") {
    dependsOn("detekt")
}