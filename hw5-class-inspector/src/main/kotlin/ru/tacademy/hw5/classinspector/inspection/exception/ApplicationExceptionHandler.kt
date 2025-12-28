package ru.tacademy.hw5.classinspector.inspection.exception

import picocli.CommandLine

object ApplicationExceptionHandler : CommandLine.IExecutionExceptionHandler {
    override fun handleExecutionException(
        ex: Exception,
        commandLine: CommandLine,
        parseResult: CommandLine.ParseResult,
    ): Int {
        println(ex.message)
        return when (ex) {
            is ConfigReadingException,
            is ClassNotFoundException,
            is InspectionResultsSavingException,
            is CommandLine.TypeConversionException,
            -> 2

            else -> 1
        }
    }
}
