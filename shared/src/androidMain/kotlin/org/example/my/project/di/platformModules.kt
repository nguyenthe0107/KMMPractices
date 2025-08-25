package org.example.my.project.di

import org.example.my.project.viewModel.AppViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun getViewModelByPlatform(): Module = module {
    viewModel {
        AppViewModel(get())
    }
}