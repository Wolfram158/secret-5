package ru.tacademy.hw5.classinspector.inspection.entity

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Method(
    @SerialName("access") val access: String,
    @SerialName("name") val name: String,
    @SerialName("params") val params: List<String>,
    @SerialName("returnType") val returnType: String,
)
