package org.example.my.project.utils

import org.example.my.project.di.getSharedModules
import org.example.my.project.viewModel.AppViewModel
import org.koin.core.component.KoinComponent
import org.koin.core.component.get
import org.koin.core.context.startKoin

fun initKoin() {
    startKoin {
        modules(getSharedModules())
    }
}

class KoinHelper : KoinComponent {
    fun getAppViewModel() = get<AppViewModel>()
}