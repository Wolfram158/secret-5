plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.kapt)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.spotless)
    id("jacoco")
    application
}

group = "academy"
version = "1.0"

dependencies {
    implementation(libs.picocli.core)
    implementation(libs.slf4j.api)
    implementation(libs.slf4j.simple)

    implementation(libs.kotlin.reflect)

    implementation(libs.kotlin.serialization.json)

    kapt(libs.picocli.codegen)

    testImplementation(kotlin("test"))
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(24)
    }
}

application {
    mainClass = "ru.tacademy.hw5.classinspector.inspection.MainKt"
}

tasks.test {
    useJUnitPlatform()
    finalizedBy(tasks.jacocoTestReport)
}

tasks.jacocoTestReport {
    reports {
        xml.required.set(false)
        html.required.set(true)
        csv.required.set(false)
    }
}

spotless {
    kotlin {
        ktlint("0.50.0")
    }
    kotlinGradle {
        target("*gradle.kts", "buildSrc/**/*.kt")
        ktlint("0.50.0")
    }
}
