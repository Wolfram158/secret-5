package ru.tacademy.hw5.classinspector.inspection.writer

import ru.tacademy.hw5.classinspector.inspection.entity.ClassModel
import ru.tacademy.hw5.classinspector.inspection.interpreter.InspectionResultsInterpreterAsText
import java.nio.file.Path
import kotlin.io.path.writeText

internal object InspectionResultsWriterAsText : InspectionResultsWriter {
    override fun write(
        classModel: ClassModel,
        outputPath: Path,
    ) {
        outputPath.writeText(InspectionResultsInterpreterAsText.interpret(classModel))
    }
}
