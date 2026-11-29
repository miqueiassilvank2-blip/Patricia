plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android {
    namespace = "org.patricia.oex"
    compileSdk = 35
    defaultConfig { applicationId = "org.patricia.oex"; minSdk = 24; targetSdk = 28; versionCode = 51; versionName = "5.1" }
    buildTypes { release { isMinifyEnabled = false } }
    packaging { jniLibs { useLegacyPackaging = true } }
}
dependencies { implementation(project(":chessEngineSupportLibrary")) }
