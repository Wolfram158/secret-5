package ru.tacademy.hw5.classinspector

import ru.tacademy.hw5.classinspector.creation.InstanceCreationConfig
import ru.tacademy.hw5.classinspector.creation.InstanceCreatorV1
import ru.tacademy.hw5.classinspector.inspection.exception.NoSuchFormatException
import ru.tacademy.hw5.classinspector.inspection.inspector.ClassInspectorV1
import ru.tacademy.hw5.classinspector.inspection.interpreter.InspectionResultsInterpreterAsJson
import ru.tacademy.hw5.classinspector.inspection.interpreter.InspectionResultsInterpreterAsText
import kotlin.reflect.KClass

object ClassInspector {
    fun inspect(clazz: KClass<*>, format: String): String? {
        return when (format.lowercase()) {
            "text" -> InspectionResultsInterpreterAsText
            "json" -> InspectionResultsInterpreterAsJson
            else -> throw NoSuchFormatException(format)
        }.interpret(ClassInspectorV1.inspect(clazz.qualifiedName))
    }

    fun <T : Any> create(clazz: KClass<T>): T? {
        return create(clazz, InstanceCreationConfig())
    }

    fun <T : Any> create(clazz: KClass<T>, config: InstanceCreationConfig): T? {
        return InstanceCreatorV1.create(clazz, config)
    }
}
