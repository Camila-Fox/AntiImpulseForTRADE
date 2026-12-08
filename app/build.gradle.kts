plugins {
    id("com.android.application")
}

android {
    namespace = "com.infinitytech.antiimpulse.demo"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.infinitytech.antiimpulse.demo"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "0.1"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
