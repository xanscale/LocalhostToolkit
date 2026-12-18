rootProject.name = "LocalhostToolkit"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

include(":core")
include(":maps")
include(":mlkit")
include(":security")

pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
        maven("https://developer.huawei.com/repo/")
    }
}

@Suppress("UnstableApiUsage")
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven("https://developer.huawei.com/repo/")
    }
    versionCatalogs {
        create("androidx") {
            from("androidx.gradle:gradle-version-catalog:2026.12.01")
        }
    }
}
