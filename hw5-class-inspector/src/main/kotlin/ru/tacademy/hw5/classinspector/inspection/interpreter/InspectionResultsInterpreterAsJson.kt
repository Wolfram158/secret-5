package ru.tacademy.hw5.classinspector.inspection.interpreter

import ru.tacademy.hw5.classinspector.di.ClassInspectorComponent
import ru.tacademy.hw5.classinspector.inspection.entity.ClassModel

internal object InspectionResultsInterpreterAsJson : InspectionResultsInterpreter {
    override fun interpret(
        classModel: ClassModel,
    ): String {
        return ClassInspectorComponent.json.encodeToString(classModel)
    }
}
