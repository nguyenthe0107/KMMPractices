package org.example.my.project.usecase

abstract class BaseUseCase<REQUEST, RESPONSE> {
    @Throws(Exception::class)
    abstract suspend fun excuse(request: REQUEST): RESPONSE
}