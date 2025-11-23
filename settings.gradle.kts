pluginManagement {
    includeBuild("build-domain")
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        gradlePluginPortal()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "StarWars"

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
include(":app")
include(":base:data")
include(":base:ui")
include(":base:utils")
include(":domain:ddd")
include(":domain:navigation")
include(":data:accountsettings")
include(":data:accountsignin")
include(":data:accountsignup")
include(":data:filmcreation")
include(":data:filmdetail")
include(":data:filmlist")
include(":data:personcreation")
include(":data:personlist")
include(":data:persondetail")
include(":data:planetdetail")
include(":data:planetcreation")
include(":data:planetlist")
include(":data:speciesdetail")
include(":data:speciescreation")
include(":data:specieslist")
include(":infrastructure:firebase")
include(":infrastructure:printer")
include(":infrastructure:database")
