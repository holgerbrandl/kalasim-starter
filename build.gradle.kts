plugins {
    kotlin("jvm") version "2.4.21"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("com.github.holgerbrandl:kalasim:1.3.6")

    // Analysis: tables, export to CSV and Excel, and charts
    implementation("org.jetbrains.kotlinx:dataframe:1.0.0")
    implementation("org.jetbrains.kotlinx:kandy-lets-plot:0.8.6")
    runtimeOnly("org.slf4j:slf4j-simple:2.0.20")
    runtimeOnly("org.apache.logging.log4j:log4j-to-slf4j:2.26.1")

    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(25)
}

application {
    mainClass = "simulation.MainKt"
}

tasks.test {
    useJUnitPlatform()
    testLogging { events("passed", "skipped", "failed") }
}
