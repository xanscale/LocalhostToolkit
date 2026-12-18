plugins {
    id("com.android.library")
    `maven-publish`
}

kotlin {
    jvmToolchain(25)
}

android {
    namespace = "it.localhostsoftware.maps"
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
    implementation(androidx.core.core)
    implementation(androidx.fragment.fragment)
    implementation("com.google.android.gms:play-services-maps:20.1.0")
    implementation("com.huawei.hms:maps:6.15.1.325")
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
