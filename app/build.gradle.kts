plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose) // Controla Compose nativamente en Kotlin 2.0+
    alias(libs.plugins.google.ksp)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.utec.julio.garcia.clinicapp"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.utec.julio.garcia.clinicapp"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    // 🛠️ Dejamos solo la configuración moderna unificada para Kotlin 2.0
    tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_1_8)
        }
    }

    buildFeatures {
        // Se deja vacío. El plugin de Kotlin Compose maneja la compilación nativa
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
} // 👈 Aquí cierra correctamente el bloque android sin el "kotlinOptions" repetido

dependencies {
    // 🧱 BOM de Compose Actualizado
    implementation(platform("androidx.compose:compose-bom:2024.05.00"))

    // 🚀 La librería clave para solucionar ComposableFunction0
    implementation("androidx.activity:activity-compose:1.9.0")

    // Componentes de la interfaz de usuario
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")

    // Ciclo de vida y compatibilidad básica
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.core:core:1.13.1")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.1")

    // 🛠️ Base de datos ROOM
    implementation("androidx.room:room-runtime:2.6.1")
    implementation(libs.core.ktx)
    ksp("androidx.room:room-compiler:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")

    // Entorno de pruebas y depuración
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform("androidx.compose:compose-bom:2024.05.00"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}
configurations.all {
    resolutionStrategy {
        // Fuerza a todo el proyecto a usar la versión compatible con SDK 35
        force("androidx.core:core:1.13.1")
        force("androidx.core:core-ktx:1.13.1")
    }
}