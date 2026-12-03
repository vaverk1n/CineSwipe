plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kotlin.multiplatform.library)
    alias(libs.plugins.android.lint)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.detekt)
    alias(libs.plugins.kover)
}

kotlin {
    android {
        namespace = "com.example.cineswipe.shared"
        compileSdk {
            version = release(37)
        }
        minSdk = 24

        withHostTestBuilder {
        }

        withDeviceTestBuilder {
            sourceSetTreeName = "test"
        }.configure {
            instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }
    }

    val xcfName = "sharedKit"

    iosX64 {
        binaries.framework {
            baseName = xcfName
        }
    }

    iosArm64 {
        binaries.framework {
            baseName = xcfName
        }
    }

    iosSimulatorArm64 {
        binaries.framework {
            baseName = xcfName
        }
    }

    sourceSets {
        commonMain {
            dependencies {
                implementation(libs.kotlin.stdlib)
                implementation(libs.kotlinx.coroutines.core)
                implementation(libs.napier)
                api(libs.androidx.lifecycle.viewmodel)
                api(libs.koin.core)
                implementation(libs.ktor.client.core)
                implementation(libs.ktor.client.content.negotiation)
                implementation(libs.ktor.serialization.kotlinx.json)
                implementation(libs.kotlinx.serialization.json)
            }
        }

        commonTest {
            dependencies {
                implementation(libs.kotlin.test)
                implementation(libs.kotlinx.coroutines.test)
                implementation(libs.turbine)
                implementation(libs.ktor.client.mock)
            }
        }

        androidMain {
            dependencies {
                implementation(libs.kotlinx.coroutines.android)
                implementation(libs.koin.android)
                implementation(libs.ktor.client.okhttp)
            }
        }

        getByName("androidDeviceTest") {
            dependencies {
                implementation(libs.androidx.core)
                implementation(libs.androidx.junit)
                implementation(libs.androidx.runner)
            }
        }

        iosMain {
            dependencies {
                // iOS-specific dependencies
            }
        }
    }
}

// Detekt configuration
detekt {
    buildUponDefaultConfig = true
    baseline = file("detekt-baseline.xml")
}

// Shared source directories for analysis and baseline generation
val detektSources = files(
    "src/commonMain/kotlin",
    "src/androidMain/kotlin",
    "src/iosMain/kotlin",
    "src/commonTest/kotlin",
    "src/androidHostTest/kotlin"
)

// Configure the general static analysis task
tasks.named<dev.detekt.gradle.Detekt>("detekt") {
    setSource(detektSources)
    buildUponDefaultConfig = true
    jvmTarget = "17"
}

// Configure baseline generation using the same source directories
tasks.named<dev.detekt.gradle.DetektCreateBaselineTask>("detektBaseline") {
    setSource(detektSources)
    buildUponDefaultConfig = true
}
