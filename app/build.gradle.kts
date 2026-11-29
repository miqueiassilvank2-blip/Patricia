plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android {
    namespace = "org.patricia.oex"
    compileSdk = 35
    defaultConfig { applicationId = "org.patricia.oex"; minSdk = 24; targetSdk = 35; versionCode = 51; versionName = "5.1" }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildTypes { release { isMinifyEnabled = false } }
    packaging { jniLibs { useLegacyPackaging = true } }
}
tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    kotlinOptions { jvmTarget = "17" }
}
dependencies { implementation(project(":chessEngineSupportLibrary")) }
