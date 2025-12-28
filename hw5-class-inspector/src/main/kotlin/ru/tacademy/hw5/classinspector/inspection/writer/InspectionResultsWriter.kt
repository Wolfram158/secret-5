package ru.tacademy.hw5.classinspector.inspection.writer

import ru.tacademy.hw5.classinspector.inspection.entity.ClassModel
import java.nio.file.Path

interface InspectionResultsWriter {
    fun write(classModel: ClassModel, outputPath: Path)
}
