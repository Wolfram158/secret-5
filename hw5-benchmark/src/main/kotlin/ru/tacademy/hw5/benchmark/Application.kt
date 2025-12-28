package ru.tacademy.hw5.benchmark

import kotlinx.benchmark.Mode
import org.openjdk.jmh.runner.Runner
import org.openjdk.jmh.runner.RunnerException
import org.openjdk.jmh.runner.options.OptionsBuilder
import org.openjdk.jmh.runner.options.TimeValue
import picocli.CommandLine
import picocli.CommandLine.Command
import java.util.concurrent.TimeUnit
import kotlin.system.exitProcess

@Command(
    name = "Benchmark run",
    version = ["1.0"],
)
class Application : Runnable {
    override fun run() {
        val opt = OptionsBuilder()
            .include(StudentNameBenchmark::class.java.getSimpleName())
            .measurementIterations(15)
            .measurementTime(TimeValue.seconds(4))
            .forks(2)
            .warmupForks(2)
            .mode(Mode.All)
            .timeUnit(TimeUnit.NANOSECONDS)
            .warmupTime(TimeValue(3, TimeUnit.SECONDS))
            .build()

        try {
            Runner(opt).run()
        } catch (e: RunnerException) {
            throw RuntimeException(e)
        }
    }

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val exitCode = CommandLine(Application()).execute(*args)
            exitProcess(exitCode)
        }
    }
}
