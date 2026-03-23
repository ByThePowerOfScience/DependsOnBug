plugins {
    kotlin("jvm") version "2.2.21"
}

kotlin {
    sourceSets {
        main {
            dependsOn(project(":app").kotlin.sourceSets.main.get())
        }
    }
}