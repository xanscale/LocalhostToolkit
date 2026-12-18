plugins {
    id("com.android.library")
    `maven-publish`
}

kotlin {
    jvmToolchain(25)
}

android {
    namespace = "it.localhostsoftware.mlkit"
    compileSdk {
        version = release(37) {
            minorApiLevel = 2
        }
    }

    defaultConfig {
        minSdk = 23
    }

    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }
}

dependencies {
    api(androidx.lifecycle.lifecycleRuntime)
    api(androidx.camera.cameraMlkitVision)
}

publishing {
    publications {
        register<MavenPublication>("release") {
            afterEvaluate {
                from(components["release"])
            }
        }
    }
}
