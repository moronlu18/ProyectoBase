plugins {
    alias(libs.plugins.app.android.library)
    alias(libs.plugins.kotlin.kapt)
}

android {
    namespace = "app.infrastructure.database"
}

dependencies {
    implementation(projects.domain.ddd)
    implementation(projects.base.utils)
    implementation(libs.kotlinx.datetime)
    implementation(libs.room.runtime)
    implementation(libs.room.ktx)
    kapt(libs.room.compiler)
}
