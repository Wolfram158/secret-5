package ru.tacademy.hw5.classinspector.inspection.exception

class InspectionResultsSavingException(value: String) :
    RuntimeException("Probably, error occurred when saving inspection results to path: $value")
