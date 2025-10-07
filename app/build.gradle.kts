

plugins {
    alias(libs.plugins.android.application)

}

android {
    namespace = "com.example.keylogger"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.keylogger"
        minSdk = 24
        //noinspection OldTargetApi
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

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    // Disable APK splits to avoid missing split dex/resources on install
    @Suppress("UnstableApiUsage")
    bundle {
        language {
            enableSplit = false
        }
    }

    @Suppress("UnstableApiUsage")
    splits {
        abi {
            isEnable = false
            reset()
        }
        density {
            isEnable = false
            reset()
        }
    }



}


dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(libs.volley)
    implementation(libs.appcompat)
    implementation(libs.annotation)
    implementation(libs.lifecycle.livedata.ktx)
    implementation(libs.lifecycle.viewmodel.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

}
android {
    sourceSets.getByName("main") {
        setRoot("/Users/parasthakur/AndroidStudioProjects/keylogger/app/src/main")
    }
    buildFeatures {
        viewBinding = true
    }
}

