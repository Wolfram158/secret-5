package ru.tacademy.hw5.classinspector.inspection

import picocli.CommandLine
import picocli.CommandLine.Command
import picocli.CommandLine.Option
import ru.tacademy.hw5.classinspector.di.ClassInspectorComponent
import ru.tacademy.hw5.classinspector.inspection.entity.AppConfig
import ru.tacademy.hw5.classinspector.inspection.entity.OutputFormat
import ru.tacademy.hw5.classinspector.inspection.exception.ApplicationExceptionHandler
import ru.tacademy.hw5.classinspector.inspection.exception.ConfigReadingException
import java.nio.file.Path
import kotlin.io.path.name
import kotlin.io.path.readText
import kotlin.system.exitProcess

@Command
class Application : Runnable {
    @Option(
        names = ["-c", "--class"],
        description = ["Full name of class to explore"],
    )
    private lateinit var fullClassName: String

    @Option(
        names = ["-f", "--format"],
        description = ["Format of output. Must be one of: text, json."],
        required = false,
    )
    private lateinit var outputFormat: OutputFormat

    @Option(
        names = ["-o", "--output-path"],
        description = ["Path to output"],
        required = false,
    )
    private lateinit var outputPath: Path

    @Option(
        names = ["--config"],
        description = ["Path to configuration file"],
        required = false,
    )
    private lateinit var configPath: Path

    @Option(
        names = ["--help"],
        description = ["Display help"],
        usageHelp = true,
        required = false,
    )
    private var help: Boolean = false

    override fun run() {
        AppModel.inspect(getConfig())
    }

    private fun getConfig(): AppConfig {
        val config = try {
            if (::configPath.isInitialized) {
                ClassInspectorComponent.json.decodeFromString<AppConfig>(configPath.readText())
            } else {
                AppConfig()
            }
        } catch (e: Exception) {
            throw ConfigReadingException(configPath.fileName.name, e.message.toString())
        }

        if (!::outputFormat.isInitialized) {
            outputFormat = config.outputFormat
        }

        if (!::outputPath.isInitialized) {
            outputPath = config.outputPath
        }

        return AppConfig(
            outputFormat = outputFormat,
            outputPath = outputPath,
            fullClassName = fullClassName,
        )
    }
}

fun main(args: Array<String>) {
    exitProcess(
        CommandLine(Application())
            .setCaseInsensitiveEnumValuesAllowed(true)
            .setExecutionExceptionHandler(ApplicationExceptionHandler)
            .execute(*args),
    )
}
