package ru.tacademy.hw5.classinspector.inspection.entity

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ClassModel(
    @SerialName("class") val clazz: String,
    @SerialName("superclass") val superclass: String,
    @SerialName("interfaces") val interfaces: List<String>,
    @SerialName("fields") val fields: List<Field>,
    @SerialName("methods") val methods: List<Method>,
    @SerialName("annotations") val annotations: List<String>,
    @SerialName("hierarchy") val hierarchy: List<String>,
)
