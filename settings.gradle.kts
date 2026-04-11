pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Thousands of courses"
include(":app")
include(":core")
include(":core-network")
include(":core-ui")
include(":feature-courses")


project(":core").projectDir = File("modules/core")
project(":core-ui").projectDir = File("modules/core-ui")
project(":core-network").projectDir = File("modules/core-network")
project(":feature-courses").projectDir = File("modules/feature-courses")
