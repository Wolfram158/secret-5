package ru.tacademy.hw5.classinspector.sample

@MyAnnotation("Person")
sealed class Person : Human(), Named {
    lateinit var name: String
    var age: Int = 0
}

@Retention(AnnotationRetention.RUNTIME)
@Target(AnnotationTarget.CLASS)
annotation class MyAnnotation(val value: String)
