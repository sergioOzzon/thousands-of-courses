import org.gradle.kotlin.dsl.project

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
include(":data")
include(":domain")
include(":feature-auth")
include(":feature-courses")
include(":feature-favorites")
include(":feature-profile")


project(":core").projectDir = File("modules/core")
project(":core-ui").projectDir = File("modules/core-ui")
project(":core-network").projectDir = File("modules/core-network")
project(":data").projectDir = File("modules/data")
project(":domain").projectDir = File("modules/domain")
project(":feature-auth").projectDir = File("modules/feature-auth")
project(":feature-courses").projectDir = File("modules/feature-courses")
project(":feature-favorites").projectDir = File("modules/feature-favorites")
project(":feature-profile").projectDir = File("modules/feature-profile")
