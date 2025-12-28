package ru.tacademy.hw5.classinspector.inspection.interpreter

import ru.tacademy.hw5.classinspector.inspection.entity.ClassModel

interface InspectionResultsInterpreter {
    fun interpret(classModel: ClassModel): String
}
