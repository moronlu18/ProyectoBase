plugins {
    alias(libs.plugins.kotlin.kapt)
    alias(libs.plugins.app.android.application)
    alias(libs.plugins.app.android.application.compose)
    alias(libs.plugins.app.android.hilt)
    //alias(libs.plugins.gms.googleServices)
}

android {

    defaultConfig {
        applicationId = "com.example.starwars"
        versionCode = 1
        versionName = "1.0"
        multiDexEnabled = true

        testInstrumentationRunner = "com.example.starwars.CustomTestRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    namespace = "com.example.starwars"
}

dependencies {
    // Módulos
    implementation(projects.base.ui)

    implementation(projects.domain.ddd)
    implementation(projects.domain.navigation)

    implementation(projects.infrastructure.printer)
    implementation(projects.infrastructure.firebase)
    implementation(projects.infrastructure.database)

    implementation(projects.data.accountsignup)
    implementation(projects.data.accountsignin)
    implementation(projects.data.accountsettings)
    implementation(projects.data.filmcreation)
    implementation(projects.data.filmlist)
    implementation(projects.data.filmdetail)
    implementation(projects.data.personcreation)
    implementation(projects.data.personlist)
    implementation(projects.data.persondetail)
    implementation(projects.data.planetcreation)
    implementation(projects.data.planetlist)
    implementation(projects.data.planetdetail)
    implementation(projects.data.speciescreation)
    implementation(projects.data.specieslist)
    implementation(projects.data.speciesdetail)



    implementation(libs.androidx.lifecycle.viewmodel.ktx)

    // UI
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.hilt.navigationcompose)
    implementation(libs.androidx.navigation.runtime.ktx)
    implementation(libs.androidx.ui.text.google.fonts)
    implementation(libs.androidx.datastore.preferences.core.jvm)
    implementation(libs.androidx.datastore.preferences.android)

    // Testing Unitario
    testImplementation(libs.junit)
    testImplementation(libs.androidx.test.junit)
    testImplementation(libs.robolectric)
    testImplementation(libs.kotlin.coroutines.test)
    testImplementation(libs.mockk)
    testImplementation(libs.truth)

    // Testing Instrumentado
    androidTestImplementation(libs.truth)
    androidTestImplementation(libs.androidx.test.runner)
    androidTestImplementation(platform(libs.compose.bom))
    androidTestImplementation(libs.compose.ui.test)
    androidTestImplementation(libs.androidx.navigation.test)
    androidTestImplementation(libs.hilt.testing)
    androidTestImplementation(libs.androidx.test.core)
    kaptAndroidTest(libs.hilt.compiler)

    // Dependencias de Room
    implementation(libs.room.runtime)
    implementation(libs.room.ktx)
    kapt(libs.room.compiler)
}