package org.example.my.project.utils

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers

internal class IosDispatcher: Dispatcher {
    override val io: CoroutineDispatcher = Dispatchers.Default
}

internal actual fun providerDispatcher(): Dispatcher = IosDispatcher()