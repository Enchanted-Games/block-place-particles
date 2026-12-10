pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
        maven("https://maven.fabricmc.net/") { name = "Fabric" }
        maven("https://maven.neoforged.net/releases/") { name = "NeoForged" }
        maven("https://maven.kikugie.dev/snapshots") { name = "KikuGie" }
        maven("https://maven.kikugie.dev/releases") { name = "KikuGie Releases" }
        maven("https://maven.parchmentmc.org") { name = "ParchmentMC" }
    }
    plugins {
        kotlin("jvm") version "2.1.21"
    }
}

plugins {
    id("dev.kikugie.stonecutter") version "0.9.8"
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

stonecutter {
    create(rootProject) {
        fun ver(version: String, vararg loaders: String) = loaders
            .forEach {
                val loaderName = it.replace("_remap", "")
                version("$version-${loaderName}", version).buildscript = "build.$it.gradle.kts"
            }

        ver("26.3", "fabric", "neoforge")
        ver("26.4", "fabric", "neoforge")

        vcsVersion = "26.4-fabric"
    }
}

rootProject.name = "eg_particle_interactions"
