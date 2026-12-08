plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "es.flipperremote"
    compileSdk = 35

    defaultConfig {
        applicationId = "es.flipperremote"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    packaging {
        // Las .so de MediaPipe se extraen para poder mapear modelos grandes
        jniLibs.useLegacyPackaging = true
    }
}

dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")
    // Código generado con protoc 35.1 (flipperzero-protobuf) incluido en src/main/java/com/flipperdevices
    implementation("com.google.protobuf:protobuf-javalite:4.35.1")
    // IA en el dispositivo (opcional en tiempo de ejecución)
    implementation("com.google.mediapipe:tasks-genai:0.10.29")
    // MPImage/BitmapImageBuilder para pasar la pantalla del Flipper al modelo con visión
    implementation("com.google.mediapipe:tasks-vision:0.10.29")
}
