plugins {
    id("java")
    id("application")
}

group = "org.example"
version = "1.0-SNAPSHOT"

val jadex_version = "4.0.250"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(11))
    }
}

repositories {
    mavenCentral()
    maven {
        url = uri("https://oss.sonatype.org/content/repositories/snapshots/")
        mavenContent {
            snapshotsOnly()
        }
    }
    maven {
        url = uri("https://repo.maven.apache.org/maven2/")
    }
}

dependencies {
    // Jadex 4 - Use distribution-standard which includes all necessary modules
    implementation("org.activecomponents.jadex:jadex-distribution-standard:${jadex_version}")

    // Explicitly add BDI kernel for BDI agents
    implementation("org.activecomponents.jadex:jadex-kernel-bdiv3:${jadex_version}")

    // Or use individual modules if you prefer:
    // implementation("org.activecomponents.jadex:jadex-platform-base:${jadex_version}")
    // implementation("org.activecomponents.jadex:jadex-kernel-bdiv3:${jadex_version}")
    // implementation("org.activecomponents.jadex:jadex-kernel-micro:${jadex_version}")

    // Logging
    implementation("org.slf4j:slf4j-simple:2.0.16")

    // Tests
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

application {
    mainClass.set("org.citysimulator.Main")
}

tasks.test {
    useJUnitPlatform()
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}
