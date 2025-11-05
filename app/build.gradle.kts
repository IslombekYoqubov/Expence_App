plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    id ("kotlin-parcelize")
    id("kotlin-kapt")
    id("com.google.dagger.hilt.android")
    id("androidx.navigation.safeargs.kotlin")
}

android {
    namespace = "uz.gita.expenceapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "uz.gita.expenceapp"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        viewBinding = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    //kirich
    implementation("dev.androidbroadcast.vbpd:vbpd:2.0.4")
    //nav
    implementation("androidx.navigation:navigation-fragment:2.9.3")
    implementation("androidx.navigation:navigation-ui:2.9.3")
    // Retrofit
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    // Use the latest stable version
    // Converter (e.g., Gson)
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    // Use the same version as Retrofit
    // OkHttp (often a transitive dependency, but good to include explicitly if needed)
    implementation("com.squareup.okhttp3:okhttp:4.9.0")
    //viewModels
    implementation("androidx.activity:activity-ktx:1.9.0")
    // Activity uchun
    implementation("androidx.fragment:fragment-ktx:1.6.2")
    // Fragment uchun

    // data picker
    implementation("com.google.android.material:material:1.9.0")

    //Hilt
    implementation("com.google.dagger:hilt-android:2.51.1")
    kapt("com.google.dagger:hilt-compiler:2.51.1")
}