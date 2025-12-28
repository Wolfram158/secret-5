package ru.tacademy.hw5.classinspector.inspection.inspector

import ru.tacademy.hw5.classinspector.extension.isInterface
import ru.tacademy.hw5.classinspector.inspection.entity.ClassModel
import ru.tacademy.hw5.classinspector.inspection.entity.Field
import ru.tacademy.hw5.classinspector.inspection.entity.Method
import kotlin.reflect.KClass
import kotlin.reflect.full.declaredFunctions
import kotlin.reflect.full.declaredMemberProperties
import kotlin.reflect.full.superclasses
import kotlin.reflect.jvm.jvmErasure

internal object ClassInspectorV1 : ClassInspector {
    override fun inspect(fullClassName: String?): ClassModel {
        val kclass = Class.forName(fullClassName).kotlin
        val (interfaces, superclasses0) = inspectSuperclasses(kclass)
        val superclasses = if (superclasses0.isEmpty()) {
            throw RuntimeException("How is it possible?")
        } else {
            superclasses0.first()
        }
        return ClassModel(
            clazz = kclass.simpleName ?: DEFAULT_NAME,
            superclass = superclasses,
            interfaces = interfaces,
            fields = inspectFields(kclass),
            methods = inspectMethods(kclass),
            annotations = inspectAnnotations(kclass),
            hierarchy = inspectHierarchy(kclass),
        )
    }

    fun <T : Any> inspectMethods(kclass: KClass<T>): List<Method> {
        return buildList {
            kclass.declaredFunctions.forEach { method ->
                add(
                    Method(
                        access = method.visibility?.name ?: DEFAULT_VISIBILITY,
                        name = method.name,
                        params = method.parameters.map { it.type.toString() },
                        returnType = method.returnType.toString(),
                    ),
                )
            }
        }
    }

    fun <T : Any> inspectAnnotations(kclass: KClass<T>): List<String> {
        return buildList {
            kclass.annotations.forEach { annotation ->
                add(annotation.annotationClass.simpleName ?: DEFAULT_ANNOTATION)
            }
        }
    }

    fun <T : Any> inspectFields(kclass: KClass<T>): List<Field> {
        return buildList {
            kclass.declaredMemberProperties.forEach { property ->
                add(
                    Field(
                        access = property.visibility?.name ?: DEFAULT_VISIBILITY,
                        name = property.name,
                        type = property.returnType.toString(),
                    ),
                )
            }
        }
    }

    fun <T : Any> inspectSuperclasses(kclass: KClass<T>): SuperclassesInspectionResult {
        val superclasses = mutableListOf<String>()
        val interfaces = mutableListOf<String>()
        kclass.superclasses.forEach { superclass ->
            val name = superclass.simpleName ?: DEFAULT_NAME
            if (superclass.isInterface) {
                interfaces.add(name)
            } else {
                superclasses.add(name)
            }
        }
        return SuperclassesInspectionResult(
            interfaces = interfaces,
            superclasses = superclasses,
        )
    }

    fun <T : Any> inspectHierarchy(kclass: KClass<T>): List<String> {
        val hierarchy = ArrayDeque<String?>()
        var currentKClass: KClass<*> = kclass
        while (true) {
            val supertype = currentKClass.supertypes.map { it.jvmErasure }.firstOrNull()
            if (supertype == null) {
                break
            }
            currentKClass = supertype
            hierarchy.addFirst(supertype.simpleName)
        }
        hierarchy.addLast(kclass.simpleName)
        currentKClass = kclass
        while (true) {
            val subclass = currentKClass.sealedSubclasses.firstOrNull()
            if (subclass == null) {
                break
            }
            currentKClass = subclass
            hierarchy.addLast(subclass.simpleName)
        }
        return hierarchy.filterNotNull()
    }

    private const val DEFAULT_VISIBILITY = "undefined_visibility"
    private const val DEFAULT_ANNOTATION = "undefined_annotation"
    private const val DEFAULT_NAME = "undefined_name"
}
