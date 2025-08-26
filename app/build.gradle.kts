plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "py.edu.facitec.magzoa.userregisterpractica"
    compileSdk = 35

    defaultConfig {
        applicationId = "py.edu.facitec.magzoa.userregisterpractica"
        minSdk = 28
        targetSdk = 35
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(files("libs\\orm-datahelper.jar"))
    implementation(files("libs\\ormlite-android-4.48.jar"))
    implementation(files("libs\\ormlite-core-4.48.jar"))
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}