plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "ec.com.simpsonsapp"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "ec.com.simpsonsapp"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.material)
    //Retrofit
    implementation(libs.retrofit)
    //Gson Converter (for JSON to POJO conversion)
    implementation(libs.convertergson)
    // OkHttp (Retrofit's underlying HTTP client)
    implementation(libs.okhttp)
    implementation(libs.loggininterceptor)
    //Libreria para imagenes
    implementation(libs.picasso)
    testImplementation(libs.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
}