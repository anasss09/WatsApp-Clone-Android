plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.google.gms.google.services)
    alias(libs.plugins.google.android.libraries.mapsplatform.secrets.gradle.plugin)
}

android {
    namespace = "com.example.whatsappclone"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.whatsappclone"
        minSdk = 24
        targetSdk = 34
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

    buildFeatures {
        viewBinding = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

dependencies {

    implementation(libs.appcompat) // Defined in libs.versions.toml
    implementation(libs.material) // Defined in libs.versions.toml
    implementation(libs.activity) // Defined in libs.versions.toml
    implementation(libs.constraintlayout) // Defined in libs.versions.toml
    implementation(platform("com.google.firebase:firebase-bom:33.1.2"))
    implementation("com.google.firebase:firebase-auth")
    implementation("com.google.android.gms:play-services-auth:21.2.0")
    implementation("com.facebook.android:facebook-android-sdk:16.0.0")
    implementation(libs.firebase.database) // Defined in libs.versions.toml
    implementation(libs.play.services.maps) // Defined in libs.versions.toml
    implementation(libs.firebase.storage) // Defined in libs.versions.toml
    testImplementation(libs.junit) // Defined in libs.versions.toml
    androidTestImplementation(libs.ext.junit) // Defined in libs.versions.toml
    androidTestImplementation(libs.espresso.core) // Defined in libs.versions.toml
    implementation("de.hdodenhof:circleimageview:3.1.0")
    implementation("com.squareup.picasso:picasso:2.8")
    implementation("com.google.firebase:firebase-messaging")
    implementation("androidx.core:core-ktx:1.9.0")
}

