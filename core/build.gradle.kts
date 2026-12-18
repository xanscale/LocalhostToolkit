plugins {
    id("com.android.library")
    `maven-publish`
    alias(androidx.plugins.androidxNavigationSafeargsKotlinGradlePlugin)
}

kotlin {
    jvmToolchain(25)
}

android {
    namespace = "it.localhostsoftware.core"
    compileSdk {
        version = release(37) {
            minorApiLevel = 2
        }
    }

    buildFeatures {
        viewBinding = true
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
    api(androidx.activity.activity)
    api(androidx.exifinterface.exifinterface)
    implementation(androidx.navigation.navigationFragment)
    api(androidx.recyclerview.recyclerview)

    api("com.google.android.material:material:1.14.0")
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
