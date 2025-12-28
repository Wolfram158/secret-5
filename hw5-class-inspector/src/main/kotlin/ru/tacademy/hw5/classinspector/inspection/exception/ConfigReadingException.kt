package ru.tacademy.hw5.classinspector.inspection.exception

class ConfigReadingException(fileName: String, originMessage: String) :
    RuntimeException("Error occurred when reading config file: $fileName\n$originMessage")
