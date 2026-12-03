plugins {
    // https://github.com/nordicsemi/Nordic-Gradle-Plugins/blob/main/plugins/src/main/kotlin/AndroidLibraryConventionPlugin.kt
    alias(libs.plugins.nordic.android.library)
    // https://github.com/nordicsemi/Nordic-Gradle-Plugins/blob/main/plugins/src/main/kotlin/KotlinConventionPlugin.kt
    alias(libs.plugins.nordic.kotlin)
}

android {
    namespace = "no.nordicsemi.android.dfu.profile.navigation"
}

dependencies {
    implementation(project(":profile:main"))
    implementation(project(":profile:scanner"))
    implementation(project(":profile:settings"))
    implementation(project(":profile:welcome"))

    implementation(nordic.navigation)
}