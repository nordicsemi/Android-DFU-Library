plugins {
    alias(libs.plugins.kotlin.parcelize) apply false

    // Nordic plugins are defined in https://github.com/NordicSemiconductor/Android-Gradle-Plugins
    alias(libs.plugins.nordic.android.application) apply false
    alias(libs.plugins.nordic.android.library) apply false
    alias(libs.plugins.nordic.kotlin) apply false
    alias(libs.plugins.nordic.feature.compose) apply false
    alias(libs.plugins.nordic.feature.hilt) apply false
    alias(libs.plugins.nordic.feature.hilt.compose) apply false
    alias(libs.plugins.nordic.publish.android) apply false

    // This applies Nordic look & feel to generated Dokka documentation.
    // https://github.com/NordicSemiconductor/Nordic-Gradle-Plugins/blob/main/plugins/src/main/kotlin/NordicDokkaPlugin.kt
    alias(libs.plugins.nordic.dokka) apply true

    alias(libs.plugins.google.services) apply false
    alias(libs.plugins.firebase.crashlytics) apply false
}

// Configure main Dokka page
dokka {
    pluginsConfiguration.html {
        homepageLink.set("https://github.com/NordicSemiconductor/Android-DFU-Library")
    }
}