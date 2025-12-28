package ru.tacademy.hw5.classinspector.extension

import kotlin.random.Random
import kotlin.reflect.KClass

fun Random.nextDigit() = nextInt(0, 10)

val KClass<*>.isInterface
    get() = java.isInterface
