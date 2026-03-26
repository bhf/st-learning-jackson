plugins {
    `java`
    application
}

group = "com.bhf.learning"
version = "0.1.0"

repositories {
    mavenCentral()
}


dependencies {

    // Jackson for JSON <-> POJO mapping
    implementation("com.fasterxml.jackson.core:jackson-databind:2.15.2")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310:2.15.2")

    // Ensure JUnit Jupiter API and engine are available for tests
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.9.2")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.9.2")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.9.2")
}

application {
    // Allow passing the main class with -PmainClass=your.class.Name, default to project sample
    mainClass.set(findProperty("mainClass")?.toString() ?: "com.bhf.learning.Main")
}

// Ensure annotation processor path is set for the compile task
tasks.withType<JavaCompile> {
    options.annotationProcessorPath = configurations.annotationProcessor.get()
}

// Use JUnit Platform for JUnit 5
tasks.test {
    useJUnitPlatform()
}
