package ru.tacademy.hw5.classinspector.creation

import kotlin.reflect.KClass

interface InstanceCreator {
    fun <T : Any> create(
        kclass: KClass<T>,
        config: InstanceCreationConfig = InstanceCreationConfig(),
    ): T?
}
