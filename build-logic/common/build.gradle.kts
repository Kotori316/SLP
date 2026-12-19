plugins {
    `kotlin-dsl`
}

repositories {
    maven {
        name = "GoogleMirror"
        url = uri("https://maven-central.storage-download.googleapis.com/maven2")
    }
    maven { url = uri("https://maven.kotori316.com/") }
    gradlePluginPortal()
    mavenCentral()
}

dependencies {
    mapOf(
        "com.kotori316.plugin.cf" to libs.versions.plugin.cf.get(),
        "com.gradleup.shadow" to libs.versions.plugin.shadow.get(),
    ).forEach { (name, version) ->
        implementation("$name:${name}.gradle.plugin:$version")
    }
}
