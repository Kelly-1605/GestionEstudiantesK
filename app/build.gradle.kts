plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}
    android {
        namespace = "mx.edu.utng.kacc.gestionestudiantes"
        compileSdk = 36

        defaultConfig {
            applicationId = "mx.edu.utng.kacc.gestionestudiantes"
            minSdk = 24
            targetSdk = 36
            versionCode = 1
            versionName = "1.0"

        }
        buildFeatures {
            compose = true
        }
        composeOptions {
            kotlinCompilerExtensionVersion = "1.5.3"
        }

        kotlinOptions {
            jvmTarget = "1.8"
        }
    }

    dependencies {
        // Jetpack Compose
        implementation(platform(libs.androidx.compose.bom))
        implementation(libs.androidx.compose.ui)
        implementation(libs.androidx.compose.material3)
        implementation (libs.androidx.material.icons.extended)
        implementation(libs.androidx.compose.ui.tooling.preview)
        implementation(libs.androidx.activity.compose)
        implementation(libs.androidx.lifecycle.viewmodel.compose)

// Navegación
        implementation(libs.androidx.navigation.compose)
// Retrofit para llamadas HTTP
        implementation(libs.retrofit)
        implementation(libs.converter.gson)
        implementation(libs.logging.interceptor)
// Corrutinas
        implementation(libs.kotlinx.coroutines.android)
// Serialización JSON
        implementation(libs.kotlinx.serialization.json)
// Core
        implementation(libs.androidx.core.ktx)
        implementation(libs.androidx.lifecycle.runtime.ktx)
    }
