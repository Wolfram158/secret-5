package ru.tacademy.hw5.classinspector.inspection.entity

import java.nio.file.Path
import kotlin.io.path.Path

data class AppConfig(
    val outputFormat: OutputFormat = DEFAULT_OUTPUT_FORMAT,
    val fullClassName: String = DEFAULT_FULL_CLASS_NAME,
    val outputPath: Path = DEFAULT_OUTPUT_PATH,
) {
    companion object {
        private val DEFAULT_OUTPUT_FORMAT = OutputFormat.JSON
        private const val DEFAULT_FULL_CLASS_NAME = "java.util.Scanner"
        private val DEFAULT_OUTPUT_PATH = Path("./inspection")
    }
}
