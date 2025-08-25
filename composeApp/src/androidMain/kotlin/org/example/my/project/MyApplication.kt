package org.example.my.project

import android.app.Application
import org.example.my.project.di.getSharedModules
import org.koin.core.context.startKoin
import org.koin.android.ext.koin.androidContext

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MyApplication)
            modules(getSharedModules())
        }
    }
}