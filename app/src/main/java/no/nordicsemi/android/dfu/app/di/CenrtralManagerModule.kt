package no.nordicsemi.android.dfu.app.di

import android.content.Context
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import no.nordicsemi.kotlin.ble.client.android.CentralManager
import no.nordicsemi.kotlin.ble.client.android.native
import no.nordicsemi.kotlin.ble.core.android.AndroidEnvironment
import no.nordicsemi.kotlin.ble.environment.android.NativeAndroidEnvironment
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class CentralManagerModule {

    companion object {

        @Provides
        @Singleton
        fun provideEnvironment(
            @ApplicationContext context: Context,
        ): NativeAndroidEnvironment = NativeAndroidEnvironment.getInstance(
            context = context,
            // The BLUETOOTH_SCAN permission is declared (in the Nordic Common Library) with the
            // neverForLocation flag, so the Location permission is not needed on Android 12+.
            isNeverForLocationFlagSet = true,
        )

        @Provides
        @Singleton
        fun provideCentralManager(
            environment: NativeAndroidEnvironment,
            @Named("io") scope: CoroutineScope
        ): CentralManager = CentralManager.native(environment, scope)
    }

    @Binds
    @Singleton
    abstract fun bindEnvironment(environment: NativeAndroidEnvironment): AndroidEnvironment
}
