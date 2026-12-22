import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.parcelize)
    alias(libs.plugins.legacy.kapt)
    alias(libs.plugins.hilt)
    alias(libs.plugins.navigation.safeargs)
}

val localProperties = Properties().apply {
    val file = rootProject.file("local.properties")
    if (file.exists()) {
        file.inputStream().use { load(it) }
    }
}

fun getLocalProperty(name: String): String {
    return localProperties.getProperty(name)
        ?: throw GradleException("Missing property: $name")
}

android {
    namespace = "appometric.meteoros"
    compileSdk {
        version = release(37) {
            minorApiLevel = 2
        }
    }

    defaultConfig {
        applicationId = "appometric.meteoros"
        minSdk = 26
        targetSdk = 33

        versionCode = 1
        versionName = "1.0"

        buildConfigField(
            "String",
            "OPEN_WEATHER_MAP_API_KEY",
            "\"${getLocalProperty("OPEN_WEATHER_MAP_API_KEY")}\""
        )
    }

    buildFeatures {
        dataBinding = true
        buildConfig = true
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(
            org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17
        )
    }
}

kapt {
    correctErrorTypes = true
}

dependencies {
    implementation(fileTree(mapOf("dir" to "libs", "include" to listOf("*.jar"))))

    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.cardview)
    implementation(libs.androidx.navigation.common.ktx)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.recyclerview)

    // Compose BOM
    implementation(platform(libs.androidx.compose.bom))

    // Compose UI
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)

    // Material 3
    implementation(libs.androidx.compose.material3)

    // Compose tooling
    debugImplementation(libs.androidx.compose.ui.tooling)

    // Compose integration with existing Views
    implementation(libs.androidx.compose.runtime)

    implementation(libs.google.material)
    implementation(libs.retrofit)

    implementation(libs.hilt.android)
    kapt(libs.hilt.compiler)

    implementation(libs.gson)

    implementation(libs.picasso)

    implementation(libs.retrofit.converter.gson)
    implementation(libs.retrofit.coroutines.adapter)

    implementation(libs.coroutines.core)
}
