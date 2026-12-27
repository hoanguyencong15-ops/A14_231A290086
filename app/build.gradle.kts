import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
}

val khoaProps = Properties()
val khoaFile = rootProject.file("keystore.properties")
if (khoaFile.exists()) {
    khoaFile.inputStream().use { khoaProps.load(it) }
}

android {
    namespace = "vn.edu.vhu.ltdd.a14test"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "vn.edu.vhu.ltdd.a14test"
        minSdk = 24
        targetSdk = 37
        versionCode = 2
        versionName = "1.1"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        create("release") {
            storeFile = file(khoaProps.getProperty("storeFile") ?: "../a14-release.jks")
            storePassword = khoaProps.getProperty("storePassword") ?: "231A290086"
            keyAlias = khoaProps.getProperty("keyAlias") ?: "a14"
            keyPassword = khoaProps.getProperty("keyPassword") ?: "231A290086"
        }
    }

    buildTypes {
        release {
            // Bản release được ký bằng kho khóa riêng (xem keystore.properties).
            signingConfig = signingConfigs.getByName("release")
            optimization {
                enable = false
            }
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
}

dependencies {
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.material)
    implementation("androidx.recyclerview:recyclerview:1.4.0")
    implementation("androidx.coordinatorlayout:coordinatorlayout:1.1.0")
    testImplementation(libs.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
}
