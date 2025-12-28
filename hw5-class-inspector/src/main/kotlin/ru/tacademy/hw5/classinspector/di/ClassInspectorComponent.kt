package ru.tacademy.hw5.classinspector.di

import kotlinx.serialization.json.Json
import ru.tacademy.hw5.classinspector.creation.InstanceCreator
import ru.tacademy.hw5.classinspector.creation.InstanceCreatorV1
import ru.tacademy.hw5.classinspector.inspection.writer.InspectionResultsWriter
import ru.tacademy.hw5.classinspector.inspection.writer.InspectionResultsWriterAsJson
import ru.tacademy.hw5.classinspector.inspection.writer.InspectionResultsWriterAsText

object ClassInspectorComponent {
    val json by lazy {
        Json {
            prettyPrint = true
            explicitNulls = false
        }
    }

    val instanceCreatorV1: InstanceCreator = InstanceCreatorV1

    val jsonWriter: InspectionResultsWriter = InspectionResultsWriterAsJson

    val textWriter: InspectionResultsWriter = InspectionResultsWriterAsText
}
