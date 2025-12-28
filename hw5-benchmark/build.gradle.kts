plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.kapt)
    alias(libs.plugins.kotlin.allopen)
    alias(libs.plugins.kotlin.benchmark)
    alias(libs.plugins.spotless)
    application
}

group = "academy"
version = "1.0"

application {
    mainClass.set("ru.tacademy.hw5.Application")
}

dependencies {
    kapt("org.openjdk.jmh:jmh-generator-annprocess:1.37")

    implementation(libs.picocli.core)
    implementation(libs.slf4j.api)
    implementation(libs.slf4j.simple)

    implementation(libs.kotlin.benchmark.runtime)

    kapt(libs.picocli.codegen)

    testImplementation(kotlin("test"))
}

benchmark {
    targets {
        register("main")
    }

    configurations {
        named("main") {
            reportFormat = "text"
        }
    }
}

// In Kotlin, classes are final by default, which means they can't be overridden.
// This conflicts with the Java Microbenchmark Harness (JMH) operation.
// JMH requires benchmark classes and methods to be open to be able to generate subclasses and conduct the benchmark.
allOpen {
    annotation("org.openjdk.jmh.annotations.State")
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(24)
    }
}

application {
    mainClass = "ru.tacademy.hw5.benchmark.Application"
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

tasks.jar {
    manifest {
        attributes["Main-Class"] = application.mainClass
    }
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    from({
        configurations.runtimeClasspath.get()
            .filter { it.name.endsWith(".jar") }
            .map { zipTree(it) }
    })
}
