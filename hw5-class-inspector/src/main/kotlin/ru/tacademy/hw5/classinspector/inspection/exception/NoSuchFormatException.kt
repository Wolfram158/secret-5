package ru.tacademy.hw5.classinspector.inspection.exception

class NoSuchFormatException(format: String) :
    RuntimeException("Format not supported: $format")
