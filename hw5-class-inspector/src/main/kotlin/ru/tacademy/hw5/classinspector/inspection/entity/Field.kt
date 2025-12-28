package ru.tacademy.hw5.classinspector.inspection.entity

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Field(
    @SerialName("access") val access: String,
    @SerialName("name") val name: String,
    @SerialName("type") val type: String,
)
