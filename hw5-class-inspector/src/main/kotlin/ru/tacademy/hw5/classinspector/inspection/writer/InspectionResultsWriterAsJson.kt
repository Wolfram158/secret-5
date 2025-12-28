package ru.tacademy.hw5.classinspector.inspection.writer

import ru.tacademy.hw5.classinspector.inspection.entity.ClassModel
import ru.tacademy.hw5.classinspector.inspection.interpreter.InspectionResultsInterpreterAsJson
import java.nio.file.Path
import kotlin.io.path.writeText

internal object InspectionResultsWriterAsJson : InspectionResultsWriter {
    override fun write(
        classModel: ClassModel,
        outputPath: Path,
    ) {
        outputPath.writeText(InspectionResultsInterpreterAsJson.interpret(classModel))
    }
}
