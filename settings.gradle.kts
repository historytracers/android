// SPDX-License-Identifier: GPL-3.0-or-later
// DependencyResolutionManagement.repositories(Action) is still annotated @Incubating
// in Gradle 9.6, although it is the supported way to declare repositories centrally.
@file:Suppress("UnstableApiUsage")
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "historytracers-android"
include(":app")
include(":common")
project(":common").projectDir = file("common/src/android")
