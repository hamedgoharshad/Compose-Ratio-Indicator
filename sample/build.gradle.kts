plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "gord.hamed.indicator.sample"
    compileSdk = 35

    defaultConfig {
        applicationId = "gord.hamed.indicator"
        minSdk = 21
        targetSdk = 35
        versionCode = 2
        versionName = "2.0"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation(project(":ratio-indicator"))
    implementation(libs.activity.compose)
    implementation(libs.compose.material3)
}
