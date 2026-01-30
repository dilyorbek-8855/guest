// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.jetbrains.kotlin.jvm) apply false
    alias(libs.plugins.hilt) apply false

    // 🔍 Static analysis & formatting
    id("io.gitlab.arturbosch.detekt") version "1.23.6"
    id("org.jlleitschuh.gradle.ktlint") version "12.1.1"
}

subprojects {

    // KTLINT
    apply(plugin = "org.jlleitschuh.gradle.ktlint")

    // DETEKT
    apply(plugin = "io.gitlab.arturbosch.detekt")

    ktlint {
        android.set(true)
        outputToConsole.set(true)
        ignoreFailures.set(false)
    }

    detekt {
        buildUponDefaultConfig = true
        allRules = false
        config.setFrom(files("$rootDir/detekt.yml"))
    }
}
