plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("kotlin-kapt")
//    id("com.google.devtools.ksp") version "1.9.0-1.0.13" // KSP 버전 1.9.0-1.0.13 사용
//    kotlin("jvm")
}

android {
    namespace = "woowacourse.shopping"
    compileSdk = 34

    defaultConfig {
        applicationId = "woowacourse.shopping"
        minSdk = 26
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
                "proguard-rules.pro",
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    dataBinding {
        enable = true
    }
    testOptions {
        unitTests.isIncludeAndroidResources = true
    }
    packaging {
        resources {
            excludes += "META-INF/**"
            excludes += "win32-x86*/**"
        }
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.activity:activity-ktx:1.9.1")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.4")
    implementation("androidx.lifecycle:lifecycle-extensions:2.2.0")
    implementation("javax.inject:javax.inject:1")
    testImplementation("junit:junit:4.13.2")
    testImplementation("com.google.truth:truth:1.1.3")
    testImplementation("androidx.arch.core:core-testing:2.2.0")
    testImplementation("org.junit.jupiter:junit-jupiter:5.8.2")
    testRuntimeOnly("org.junit.vintage:junit-vintage-engine:5.8.2")
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    testImplementation("io.kotest:kotest-runner-junit5:5.8.0")

    androidTestImplementation("androidx.test.espresso:espresso-core:3.6.1")
    androidTestImplementation("com.google.truth:truth:1.1.3")
    // Reflection
    implementation("org.jetbrains.kotlin:kotlin-reflect:1.9.23")

    // classGraph
    implementation("io.github.classgraph:classgraph:4.8.158")

    implementation("org.reflections:reflections:0.10.2")
    // SLF4J
    implementation("org.slf4j:slf4j-simple:1.7.32")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.1")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.8.0")
    // Room
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    kapt("androidx.room:room-compiler:2.6.1")
    // Glide
    implementation("com.github.bumptech.glide:glide:4.15.1")
    // Robolectric
    testImplementation("org.robolectric:robolectric:4.13")

    implementation(project(":sh1mj1"))

    // ksp
    implementation("org.jetbrains.kotlin:kotlin-stdlib:1.8.10") // Kotlin 표준 라이브러리

    implementation("com.google.devtools.ksp:symbol-processing-api:1.6.21-1.0.5")

//    ksp("com.google.devtools.ksp:symbol-processing-api:1.9.0-1.0.13") // KSP API 의존성
//    ksp("com.google.devtools.ksp:symbol-processing:1.9.0-1.0.13") // KSP 의존성
//    ksp("com.google.devtools.ksp:symbol-processing-api:1.9.0-1.0.13") // KSP API 의존성
//    ksp("com.google.devtools.ksp:symbol-processing-compiler:1.9.0-1.0.13") // KSP 컴파일러 의존성
}
