plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

// Release signing is optional. It is configured only when these environment variables exist
// (GitHub Actions sets them from repository secrets). No credentials are stored in the project.
val ksFile: String? = System.getenv("BLACKOUT_KEYSTORE_FILE")

android {
    namespace = "com.blackout.app"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.blackout.app"
        minSdk = 26
        targetSdk = 34
        versionCode = 4
        versionName = "0.5.0"
    }
    signingConfigs {
        if (ksFile != null) {
            create("release") {
                storeFile = file(ksFile)
                storePassword = System.getenv("BLACKOUT_KEYSTORE_PASSWORD")
                keyAlias = System.getenv("BLACKOUT_KEY_ALIAS")
                keyPassword = System.getenv("BLACKOUT_KEY_PASSWORD")
            }
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            if (ksFile != null) signingConfig = signingConfigs.getByName("release")
        }
    }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
    lint { abortOnError = false; checkReleaseBuilds = false }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.activity:activity-ktx:1.9.0")
    implementation("androidx.webkit:webkit:1.11.0")
    testImplementation("junit:junit:4.13.2")
}
