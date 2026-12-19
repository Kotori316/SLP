plugins {
    `java-library`
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

tasks.withType(JavaCompile::class).configureEach {
    options.encoding = "UTF-8"
}

repositories {
    maven {
        name = "GoogleMirror"
        url = uri("https://maven-central.storage-download.googleapis.com/maven2")
        content {
            excludeGroup("net.minecraft")
        }
    }
    mavenCentral {
        content {
            excludeGroup("net.minecraft")
        }
    }
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:${libs.versions.jupiter.api.get()}"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}
