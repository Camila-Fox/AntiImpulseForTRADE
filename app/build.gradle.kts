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
        versionCode = 2
        versionName = "0.2"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
