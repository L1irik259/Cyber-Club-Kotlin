subprojects {

    tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        }
    }

    tasks.withType<JavaCompile>().configureEach {
        sourceCompatibility = "17"
        targetCompatibility = "17"
    }
}

plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.spring)

    id("org.springframework.boot") version "3.1.4"
    id("io.spring.dependency-management") version "1.1.4"

    application
}

group = "org.example"
version = "0.0.1-SNAPSHOT"

kotlin {
    jvmToolchain(17)
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17

    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
}

repositories {
    mavenCentral()
}

dependencies {

    // Spring Boot
    implementation("org.springframework.boot:spring-boot-starter")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-webflux")

    // Jackson (для JSON + LocalDateTime)
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310")

    // Database
    runtimeOnly("org.postgresql:postgresql")

    // Если H2 не нужен — можешь удалить
    runtimeOnly("com.h2database:h2")

    // Тесты
    testImplementation("org.springframework.boot:spring-boot-starter-test")
}

// tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile> {
//     kotlinOptions {
//         jvmTarget = "17"
//     }
// }

tasks.test {
    useJUnitPlatform()
}

application {
    mainClass.set("org.example.AppKt")
}

tasks.register<JavaExec>("fetchHostsGroupedJson") {
    group = "application"
    description = "Fetches https://api.ggbook.ru/extended/hosts/grouped, prints raw JSON and saves it to hosts-grouped.json"
    classpath = sourceSets["main"].runtimeClasspath
    mainClass.set("org.example.cli.FetchHostsGroupedKt")
}