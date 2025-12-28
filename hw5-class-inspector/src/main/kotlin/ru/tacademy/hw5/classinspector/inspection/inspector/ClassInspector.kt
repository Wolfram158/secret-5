package ru.tacademy.hw5.classinspector.inspection.inspector

import ru.tacademy.hw5.classinspector.inspection.entity.ClassModel

interface ClassInspector {
    fun inspect(fullClassName: String?): ClassModel
}
