package ru.tacademy.hw5.classinspector.inspection.interpreter

import ru.tacademy.hw5.classinspector.inspection.entity.ClassModel
import ru.tacademy.hw5.classinspector.inspection.entity.Field
import ru.tacademy.hw5.classinspector.inspection.entity.Method

internal object InspectionResultsInterpreterAsText : InspectionResultsInterpreter {
    override fun interpret(
        classModel: ClassModel,
    ): String {
        return buildString {
            append("Class: ${classModel.clazz}")
            appendLine()
            append("Superclass: ${classModel.superclass}")
            appendLine()
            append("Interfaces:")
            appendLine()
            classModel.interfaces.forEach {
                append("  - $it")
                appendLine()
            }
            append("Fields:")
            appendLine()
            classModel.fields.forEach { field ->
                append("  - ${getFieldView(field)}")
                appendLine()
            }
            append("Methods:")
            appendLine()
            classModel.methods.forEach { method ->
                append("  - ${getMethodView(method)}")
                appendLine()
            }
            append("Annotations:")
            appendLine()
            classModel.annotations.forEach {
                append("  - @$it")
                appendLine()
            }
            append("Hierarchy:")
            appendLine()
            var i = 0
            classModel.hierarchy.forEach {
                append("${" ".repeat(2 + 4 * i)}$it")
                appendLine()
                i++
            }
        }
    }

    private fun getFieldView(field: Field): String {
        return buildString {
            append(field.access.lowercase())
            append(" ")
            append(field.name)
            append(" ")
            append("(${field.type})")
        }
    }

    private fun getMethodView(method: Method): String {
        return buildString {
            append(method.access.lowercase())
            append(" ")
            append(method.name)
            append("(${method.params.joinToString(separator = ", ")})")
            append(" : ${method.returnType}")
        }
    }
}
