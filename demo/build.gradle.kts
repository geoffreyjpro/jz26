// Versions current as of June 2026.
plugins {
    kotlin("jvm") version "2.4.0"
    kotlin("plugin.serialization") version "2.4.0"
    id("io.ktor.plugin") version "3.5.0"
    application
}

group = "no.jpro"
version = "1.0.0"

application {
    // Explicit entry point — no annotation scanning to find it.
    mainClass.set("no.jpro.demo.ApplicationKt")
}

repositories {
    mavenCentral()
}

val exposedVersion = "1.3.0"
val koinVersion = "4.1.1"

dependencies {
    // --- Ktor (versions managed by the io.ktor.plugin BOM) ---
    implementation("io.ktor:ktor-server-core")
    implementation("io.ktor:ktor-server-netty")
    implementation("io.ktor:ktor-server-content-negotiation")
    implementation("io.ktor:ktor-serialization-kotlinx-json")

    // --- Koin: explicit DSL-based DI (no reflection, no annotations) ---
    implementation("io.insert-koin:koin-ktor:$koinVersion")
    implementation("io.insert-koin:koin-logger-slf4j:$koinVersion")

    // --- Exposed 1.x: type-safe SQL (v1.* packages) ---
    implementation("org.jetbrains.exposed:exposed-core:$exposedVersion")
    implementation("org.jetbrains.exposed:exposed-jdbc:$exposedVersion")

    // --- Database + coroutines + logging ---
    implementation("com.h2database:h2:2.4.240")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")
    implementation("ch.qos.logback:logback-classic:1.5.18")

    testImplementation("io.ktor:ktor-server-test-host")
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(21)
}
