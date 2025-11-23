plugins {
    alias(libs.plugins.app.android.feature)
    alias(libs.plugins.app.android.library.compose)
}

android {
    namespace = "app.features.planetlist"
}

dependencies {
    implementation (projects.domain.ddd)
    implementation (projects.infrastructure.database)
}
