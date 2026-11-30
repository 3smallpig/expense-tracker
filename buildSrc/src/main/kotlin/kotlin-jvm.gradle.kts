// The code in this file is a convention plugin - a Gradle mechanism for sharing reusable build logic.
// `buildSrc` is a Gradle-recognized directory and every plugin there will be easily available in the rest of the build.


package buildsrc.convention

import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("jvm")
}

repositories {
    mavenCentral()
}

kotlin {
    jvmToolchain(27)

    compilerOptions {
        jvmTarget.set(JvmTarget.fromTarget("26"))
    }
}

java {
    sourceCompatibility = JavaVersion.toVersion(26)
    targetCompatibility = JavaVersion.toVersion(26)
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}





