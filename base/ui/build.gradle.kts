plugins {
    alias(libs.plugins.app.android.library)
    alias(libs.plugins.app.android.library.compose)
    alias(libs.plugins.app.android.hilt)

}

android {
    namespace = "app.base.ui"
}

dependencies {
    implementation(projects.base.utils)
    implementation(libs.kotlinx.datetime)
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.activity.compose)

    implementation(libs.accompanist.permissions)
    implementation (libs.lottie.compose)


}