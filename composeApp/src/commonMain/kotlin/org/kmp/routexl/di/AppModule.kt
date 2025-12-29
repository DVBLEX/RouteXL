package org.kmp.routexl.di

import org.kmp.routexl.presentation.viewmodel.RouteViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

/**
 * Main Koin dependency injection module that provides all application dependencies.
 * This module contains ViewModel definitions and other shared dependencies
 */
val appModule = module {
    viewModelOf(::RouteViewModel)
}

/**
 * This method returns list of all Koin modules used in the application
 *
 * @return list containing all application Koin modules
 */
fun getAppModules() = listOf(appModule)
