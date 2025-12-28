package ru.tacademy.hw5.classinspector.creation

import kotlin.random.Random
import kotlin.random.nextInt
import kotlin.reflect.KClass

object ObjectArrayGenerator {
    @Suppress("UNCHECKED_CAST")
    fun <T : Any> generateArray(
        kclass: KClass<T>,
        config: InstanceCreationConfig,
    ): Array<T> {
        require(config.minArraySize < Int.MAX_VALUE.toUInt())
        require(config.maxArraySize <= Int.MAX_VALUE.toUInt())
        val length = Random.Default.nextInt(config.minArraySize.toInt()..config.maxArraySize.toInt())
        val array = java.lang.reflect.Array.newInstance(kclass.java.componentType, length)
        val elementKClass = kclass.java.componentType.kotlin
        repeat(length) { i ->
            java.lang.reflect.Array.set(array, i, InstanceCreatorV1.create(elementKClass, config))
        }
        return array as Array<T>
    }
}
