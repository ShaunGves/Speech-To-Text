plugins {
    id("java")
    id("org.jetbrains.kotlin.jvm") version "2.1.20"
    id("org.jetbrains.intellij.platform") version "2.10.2"
}

group = "com.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    intellijPlatform {
        defaultRepositories()
    }
}

// Read more: https://plugins.jetbrains.com/docs/intellij/tools-intellij-platform-gradle-plugin.html
dependencies {
    // 1. IntelliJ Platform specific dependencies (The IDE "Engine")
    intellijPlatform {
        // This version matches your screenshot exactly
        intellijIdea("2025.2.4")

        // These are required for your plugin to access Java and Kotlin coding features
        bundledPlugin("com.intellij.java")
        bundledPlugin("org.jetbrains.kotlin")

        // This adds the test framework so your project builds correctly
        testFramework(org.jetbrains.intellij.platform.gradle.TestFrameworkType.Platform)
    }

    // 2. External Libraries (The "Brains" for AI and Networking)
    // This allows your plugin to send audio files to OpenAI Whisper
    implementation("com.squareup.okhttp3:okhttp:4.12.0")

    // This allows your plugin to handle JSON responses from the AI
    implementation("org.json:json:20231013")
}

intellijPlatform {
    pluginConfiguration {
        ideaVersion {
            sinceBuild = "252.25557"
        }

        changeNotes = """
            Initial version
        """.trimIndent()
    }
}

tasks {
    // 1. Force the test IDE to use the "Classic" Kotlin engine
    runIde {
        jvmArgumentProviders.add(CommandLineArgumentProvider {
            listOf("-Didea.kotlin.plugin.use.k2=false")
        })
    }

    // 2. Ensure your build is always fresh
    clean {
        delete(layout.buildDirectory)
    }

    // 3. Keep standard task configurations
    buildSearchableOptions {
        enabled = false // Speeds up the run process
    }
}

kotlin {
    jvmToolchain(21) // Simplified way to set JDK 21
}
