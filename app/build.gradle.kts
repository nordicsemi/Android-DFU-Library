plugins {
    // https://github.com/nordicsemi/Nordic-Gradle-Plugins/blob/main/plugins/src/main/kotlin/AndroidApplicationConventionPlugin.kt
    alias(libs.plugins.nordic.android.application)
    // https://github.com/nordicsemi/Nordic-Gradle-Plugins/blob/main/plugins/src/main/kotlin/ComposeConventionPlugin.kt
    alias(libs.plugins.nordic.feature.compose)
    // https://github.com/nordicsemi/Nordic-Gradle-Plugins/blob/main/plugins/src/main/kotlin/HiltConventionPlugin.kt
    alias(libs.plugins.nordic.feature.hilt)
}

if (gradle.startParameter.taskRequests.toString().contains("Release")) {
    apply(plugin = "com.google.gms.google-services")
    apply(plugin = "com.google.firebase.crashlytics")
}

android {
    namespace = "no.nordicsemi.android.dfu.app"
    defaultConfig {
        applicationId = "no.nordicsemi.android.dfu"
    }
    androidResources {
        localeFilters += setOf("en")
    }
}

dependencies {
    implementation(project(":lib:analytics"))
    implementation(project(":lib:storage")) // Deep link support
    implementation(project(":profile:navigation"))

    implementation(nordic.theme)
    implementation(nordic.navigation)

    // Use native Android BLE client.
    // This can be switched to mock client for testing purposes (not implemented yet).
    // See CentralManagerModule.kt in :app module.
    implementation(nordic.blek.client.android)

    implementation(libs.androidx.activity.compose)
}
