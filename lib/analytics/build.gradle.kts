plugins {
    // https://github.com/nordicsemi/Nordic-Gradle-Plugins/blob/main/plugins/src/main/kotlin/AndroidLibraryConventionPlugin.kt
    alias(libs.plugins.nordic.android.library)
    // https://github.com/nordicsemi/Nordic-Gradle-Plugins/blob/main/plugins/src/main/kotlin/HiltConventionPlugin.kt
    alias(libs.plugins.nordic.feature.hilt)
}

android {
    namespace = "no.nordicsemi.android.dfu.analytics"
}

dependencies {
    implementation(nordic.analytics)
}
