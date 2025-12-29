package org.kmp.routexl

import android.app.Application
import org.kmp.routexl.di.getAppModules
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

/**
 * Application class for the Android app.
 * This class initializes Koin dependency injection framework with Android-specific configuration
 */
class RouteXLApplication : Application() {
    
    override fun onCreate() {
        super.onCreate()
        
        startKoin {
            androidLogger()
            androidContext(this@RouteXLApplication)
            modules(getAppModules())
        }
    }
}
