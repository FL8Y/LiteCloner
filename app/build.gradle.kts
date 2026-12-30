plugins {
    alias(libs.plugins.android.application)
}

android {
    buildFeatures {
        buildConfig = true
    }
    namespace = "com.fl8y.litecloner"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.fl8y.litecloner"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "0.1.0-private-beta"
    }

    buildTypes {
        release { signingConfig = signingConfigs.getByName("debug")
        isMinifyEnabled = false }
        debug {
            applicationIdSuffix = ".debug"
            versionNameSuffix = "-debug"
        }
    }

    buildFeatures {
        buildConfig = true
        viewBinding = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.shizuku.api)
    implementation(libs.shizuku.provider)
}
