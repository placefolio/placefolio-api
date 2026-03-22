plugins {
    kotlin("jvm") version "2.2.21"
    kotlin("plugin.spring") version "2.2.21"
    id("org.springframework.boot") version "4.0.4"
    id("io.spring.dependency-management") version "1.1.7"
    kotlin("plugin.jpa") version "2.2.21"
}

group = "com.sobeelab"
version = "0.0.1-SNAPSHOT"
description = "placefolio"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
}

configurations {
    compileOnly {
        extendsFrom(configurations.annotationProcessor.get())
    }
}

repositories {
    mavenCentral()
}

dependencies {
    // Spring Boot application core
    implementation("org.springframework.boot:spring-boot-starter-actuator") // Actuator endpoints for health checks and metrics
    implementation("org.springframework.boot:spring-boot-starter-cache") // Spring cache abstraction and cache configuration support
    implementation("org.springframework.boot:spring-boot-starter-data-jpa") // JPA, Hibernate, and database repository support
    implementation("org.springframework.boot:spring-boot-starter-validation") // Bean Validation for request and domain validation
    implementation("org.springframework.boot:spring-boot-starter-webmvc") // Spring MVC for HTTP API and controller support

    // Kotlin and JSON serialization
    implementation("org.jetbrains.kotlin:kotlin-reflect") // Reflection support required by Spring and Kotlin runtime features
    implementation("tools.jackson.module:jackson-module-kotlin") // Jackson support for Kotlin classes and null-safety handling

    // Database driver
    runtimeOnly("org.postgresql:postgresql") // PostgreSQL JDBC driver used at runtime

    // Build-time metadata
    annotationProcessor("org.springframework.boot:spring-boot-configuration-processor") // Generates configuration metadata for application properties

    // Test dependencies
    testImplementation("org.springframework.boot:spring-boot-starter-actuator-test") // Test support for Actuator-related components
    testImplementation("org.springframework.boot:spring-boot-starter-cache-test") // Test support for cache configuration and behavior
    testImplementation("org.springframework.boot:spring-boot-starter-data-jpa-test") // Test support for JPA repositories and persistence layer
    testImplementation("org.springframework.boot:spring-boot-starter-validation-test") // Test support for validation rules and constraints
    testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test") // Test support for MVC controllers and web layer
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5") // Kotlin test utilities integrated with JUnit 5
    testRuntimeOnly("org.junit.platform:junit-platform-launcher") // JUnit Platform launcher required during test execution
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict", "-Xannotation-default-target=param-property")
    }
}

allOpen {
    annotation("jakarta.persistence.Entity")
    annotation("jakarta.persistence.MappedSuperclass")
    annotation("jakarta.persistence.Embeddable")
}

tasks.withType<Test> {
    useJUnitPlatform()
}
