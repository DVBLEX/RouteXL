package org.kmp.routexl.di

import org.koin.core.context.startKoin
import org.koin.core.KoinApplication

/**
 * This method initializes Koin dependency injection framework.
 * Should be called once at application startup before any dependency injection is used
 *
 * @return KoinApplication instance that can be used for further configuration
 */
fun initKoin(): KoinApplication {
    return startKoin {
        modules(getAppModules())
    }
}
