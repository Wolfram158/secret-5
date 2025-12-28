package ru.tacademy.hw5.classinspector.inspection

import ru.tacademy.hw5.classinspector.inspection.entity.AppConfig
import ru.tacademy.hw5.classinspector.inspection.entity.OutputFormat
import ru.tacademy.hw5.classinspector.inspection.inspector.ClassInspectorV1
import ru.tacademy.hw5.classinspector.inspection.writer.InspectionResultsWriterAsJson
import ru.tacademy.hw5.classinspector.inspection.writer.InspectionResultsWriterAsText

object AppModel {
    fun inspect(config: AppConfig) {
        val inspectionResult = ClassInspectorV1.inspect(config.fullClassName)
        when (config.outputFormat) {
            OutputFormat.TEXT -> {
                InspectionResultsWriterAsText.write(inspectionResult, config.outputPath)
            }

            OutputFormat.JSON -> {
                InspectionResultsWriterAsJson.write(inspectionResult, config.outputPath)
            }
        }
    }
}
