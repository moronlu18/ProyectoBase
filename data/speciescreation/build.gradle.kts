plugins {
    alias(libs.plugins.app.android.library.compose)
    alias(libs.plugins.app.android.feature)
}

android {
    namespace = "app.data.speciescreation"
}

dependencies {
    implementation (projects.domain.ddd)
    implementation (projects.infrastructure.database)
}