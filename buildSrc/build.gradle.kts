plugins {
    `kotlin-dsl`
    kotlin("jvm") version "1.9.25"
}

repositories {
    gradlePluginPortal()
}

dependencies {
    implementation("com.diffplug.spotless:spotless-plugin-gradle:8.12.0")
    implementation("org.jetbrains.kotlin:kotlin-gradle-plugin:1.9.20")
}
