plugins {
    // https://github.com/nordicsemi/Nordic-Gradle-Plugins/blob/main/plugins/src/main/kotlin/AndroidLibraryConventionPlugin.kt
    alias(libs.plugins.nordic.android.library)
    // https://github.com/nordicsemi/Nordic-Gradle-Plugins/blob/main/plugins/src/main/kotlin/HiltConventionPlugin.kt
    alias(libs.plugins.nordic.feature.hilt)
}

android {
    namespace = "no.nordicsemi.android.dfu.storage"
}

dependencies {
    implementation(libs.androidx.core)
    // Coroutines
    implementation(libs.kotlinx.coroutines.core)
}
