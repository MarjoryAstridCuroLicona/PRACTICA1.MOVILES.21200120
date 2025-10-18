plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    // AJUSTADO: Se usa el namespace en MAYÚSCULAS para que coincida con tus carpetas.
    namespace = "PRACTICA1.MOVILES.a21200120"
    compileSdk = 36 // Tu SDK de compilación

    defaultConfig {
        // AJUSTADO: Se usa el ApplicationID en MAYÚSCULAS.
        applicationId = "PRACTICA1.MOVILES.a21200120"
        minSdk = 33 // Tus SDKs
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        // Tu configuración de compatibilidad de Java
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

// Bloque de dependencias que ya estaba corregido y usa el catálogo de versiones (libs)
dependencies {
    // Librerías base y de navegación
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.coil.compose)

    // Implementar el catálogo de versiones de Compose (BOM)
    implementation(platform(libs.androidx.compose.bom))

    // Librerías de Compose (heredan la versión del BOM)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)

    // Dependencias de Testing
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom)) // BOM también para testing
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)

    // Dependencias de Debug
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}
