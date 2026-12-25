plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "gord.hamed.indicator"
    compileSdk = 35

    defaultConfig {
        minSdk = 21
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    testOptions.unitTests.isIncludeAndroidResources = true
}

androidComponents {
    // The Compose test manifest exists only in debug builds.
    beforeVariants(selector().withBuildType("release")) { it.enableUnitTest = false }
}

kotlin {
    // Everything public in a library should be public on purpose.
    explicitApi()
}

dependencies {
    // Foundation only, so the library works with any design system.
    api(platform(libs.compose.bom))
    api(libs.compose.foundation)

    testImplementation(libs.junit)
    testImplementation(libs.robolectric)
    testImplementation(libs.compose.ui.test.junit4)
    debugImplementation(libs.compose.ui.test.manifest)
}
