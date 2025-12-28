package ru.tacademy.hw5.benchmark

import kotlinx.benchmark.Benchmark
import kotlinx.benchmark.Blackhole
import kotlinx.benchmark.Scope
import kotlinx.benchmark.Setup
import kotlinx.benchmark.State
import java.lang.invoke.LambdaMetafactory
import java.lang.invoke.MethodHandle
import java.lang.invoke.MethodHandles
import java.lang.invoke.MethodType
import java.lang.reflect.Method

@State(Scope.Benchmark)
class StudentNameBenchmark {
    private lateinit var student: Student
    private lateinit var reflectionMethod: Method
    private lateinit var methodHandle: MethodHandle
    private lateinit var methodLambdaMetafactory: java.util.function.Function<Student, String>

    @Suppress("UNCHECKED_CAST")
    @Setup
    fun setup() {
        student = Student("John", 11)
        reflectionMethod = student::class.java.getMethod("getName")
        methodHandle = MethodHandles
            .lookup()
            .findVirtual(
                Student::class.java,
                "getName",
                MethodType.methodType(String::class.java),
            )
        val lookup = MethodHandles.lookup()
        val implementation = lookup.findVirtual(
            Student::class.java,
            "getName",
            MethodType.methodType(String::class.java),
        )
        methodLambdaMetafactory = LambdaMetafactory.metafactory(
            lookup,
            "apply",
            MethodType.methodType(java.util.function.Function::class.java),
            MethodType.methodType(Object::class.java, Object::class.java),
            implementation,
            MethodType.methodType(String::class.java, Student::class.java),
        ).target.invoke() as java.util.function.Function<Student, String>
    }

    @Benchmark
    fun benchmarkGetter(bh: Blackhole) {
        val name = student.name
        bh.consume(name)
    }

    @Benchmark
    fun benchmarkReflection(bh: Blackhole) {
        val name = reflectionMethod.invoke(student)
        bh.consume(name)
    }

    @Benchmark
    fun benchmarkMethodHandles(bh: Blackhole) {
        val name = methodHandle.invoke(student)
        bh.consume(name)
    }

    @Benchmark
    fun benchmarkLambdaMetafactory(bh: Blackhole) {
        val name = methodLambdaMetafactory.apply(student)
        bh.consume(name)
    }
}
