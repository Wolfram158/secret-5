package ru.tacademy.hw5.classinspector.creation

import java.time.LocalDateTime
import java.time.ZonedDateTime
import kotlin.random.Random
import kotlin.random.nextUInt
import kotlin.random.nextULong
import kotlin.reflect.KClass
import kotlin.reflect.KParameter
import kotlin.reflect.full.primaryConstructor
import kotlin.reflect.jvm.jvmErasure

@OptIn(ExperimentalUnsignedTypes::class)
internal object InstanceCreatorV1 : InstanceCreator {
    @Suppress("UNCHECKED_CAST")
    override fun <T : Any> create(kclass: KClass<T>, config: InstanceCreationConfig): T? {
        val objectInstance = kclass.objectInstance
        if (objectInstance != null) {
            return objectInstance
        }
        if (kclass.isInstance(DOUBLE_INSTANCE)) {
            return Random.Default.nextDouble(config.minDouble, config.maxDouble) as T
        } else if (kclass.isInstance(FLOAT_INSTANCE)) {
            return Random.Default.nextDouble(config.minFloat.toDouble(), config.maxFloat.toDouble())
                .toFloat() as T
        } else if (kclass.isInstance(INT_INSTANCE)) {
            return Random.Default.nextInt(config.minInt, config.maxInt) as T
        } else if (kclass.isInstance(SHORT_INSTANCE)) {
            return Random.Default.nextInt(config.minShort.toInt(), config.maxShort.toInt()) as T
        } else if (kclass.isInstance(CHAR_INSTANCE)) {
            return Random.Default.nextInt(config.minChar.code, config.maxChar.code) as T
        } else if (kclass.isInstance(BYTE_INSTANCE)) {
            return Random.Default.nextInt(config.minByte.toInt(), config.maxByte.toInt()) as T
        } else if (kclass.isInstance(LONG_INSTANCE)) {
            return Random.Default.nextLong(config.minLong, config.maxLong) as T
        } else if (kclass.isInstance(UINT_INSTANCE)) {
            return Random.Default.nextUInt(config.minUInt, config.maxUInt) as T
        } else if (kclass.isInstance(ULONG_INSTANCE)) {
            return Random.Default.nextULong(config.minULong, config.maxULong) as T
        } else if (kclass.isInstance(USHORT_INSTANCE)) {
            return Random.Default.nextUInt(
                config.minUShort.toUInt(),
                config.maxUShort.toUInt(),
            ) as T
        } else if (kclass.isInstance(UBYTE_INSTANCE)) {
            return Random.Default.nextUInt(config.minUByte.toUInt(), config.maxUByte.toUInt()) as T
        } else if (kclass.isInstance(STRING_INSTANCE)) {
            return StringGenerator.nextString(
                config.minLengthOfString,
                config.maxLengthOfString,
                config.isDigitAllowed,
                config.isSpecialSymbolAllowed,
            ) as T
        } else if (kclass.isInstance(BOOLEAN_INSTANCE)) {
            return Random.Default.nextBoolean() as T
        } else if (kclass.isInstance(MUTABLE_LIST_INSTANCE)) {
            return MUTABLE_LIST_INSTANCE.toMutableList() as T
        } else if (kclass.isInstance(MUTABLE_SET_INSTANCE)) {
            return MUTABLE_SET_INSTANCE.toMutableSet() as T
        } else if (kclass.java.isArray && !(kclass.java.componentType?.isPrimitive ?: true)) {
            return ObjectArrayGenerator.generateArray(
                kclass,
                config,
            ) as T
        } else if (kclass.isInstance(USHORT_ARRAY_INSTANCE)) {
            return NumberArrayGenerator.generateUShortArray(
                config.minArraySize,
                config.maxArraySize,
                config.minUShort,
                config.maxUShort,
            ) as T
        } else if (kclass.isInstance(ULONG_ARRAY_INSTANCE)) {
            return NumberArrayGenerator.generateULongArray(
                config.minArraySize,
                config.maxArraySize,
                config.minULong,
                config.maxULong,
            ) as T
        } else if (kclass.isInstance(UINT_ARRAY_INSTANCE)) {
            return NumberArrayGenerator.generateUIntArray(
                config.minArraySize,
                config.maxArraySize,
                config.minUInt,
                config.maxUInt,
            ) as T
        } else if (kclass.isInstance(UBYTE_ARRAY_INSTANCE)) {
            return NumberArrayGenerator.generateUByteArray(
                config.minArraySize,
                config.maxArraySize,
                config.minUByte,
                config.maxUByte,
            ) as T
        } else if (kclass.isInstance(SHORT_ARRAY_INSTANCE)) {
            return NumberArrayGenerator.generateShortArray(
                config.minArraySize,
                config.maxArraySize,
                config.minShort,
                config.maxShort,
            ) as T
        } else if (kclass.isInstance(LONG_ARRAY_INSTANCE)) {
            return NumberArrayGenerator.generateLongArray(
                config.minArraySize,
                config.maxArraySize,
                config.minLong,
                config.maxLong,
            ) as T
        } else if (kclass.isInstance(FLOAT_ARRAY_INSTANCE)) {
            return NumberArrayGenerator.generateFloatArray(
                config.minArraySize,
                config.maxArraySize,
                config.minFloat,
                config.maxFloat,
            ) as T
        } else if (kclass.isInstance(CHAR_ARRAY_INSTANCE)) {
            return NumberArrayGenerator.generateCharArray(
                config.minArraySize,
                config.maxArraySize,
                config.minChar,
                config.maxChar,
            ) as T
        } else if (kclass.isInstance(BYTE_ARRAY_INSTANCE)) {
            return NumberArrayGenerator.generateByteArray(
                config.minArraySize,
                config.maxArraySize,
                config.minByte,
                config.maxByte,
            ) as T
        } else if (kclass.isInstance(BOOLEAN_ARRAY_INSTANCE)) {
            return NumberArrayGenerator.generateBooleanArray(
                config.minArraySize,
                config.maxArraySize,
            ) as T
        } else if (kclass.isInstance(INT_ARRAY_INSTANCE)) {
            return NumberArrayGenerator.generateIntArray(
                config.minArraySize,
                config.maxArraySize,
                config.minInt,
                config.maxInt,
            ) as T
        } else if (kclass.isInstance(DOUBLE_ARRAY_INSTANCE)) {
            return NumberArrayGenerator.generateDoubleArray(
                config.minArraySize,
                config.maxArraySize,
                config.minDouble,
                config.maxDouble,
            ) as T
        } else if (kclass.isInstance(ZONED_DATE_TIME_INSTANCE)) {
            return ZONED_DATE_TIME_INSTANCE as T
        } else if (kclass.isInstance(LOCAL_DATE_TIME_INSTANCE)) {
            return LOCAL_DATE_TIME_INSTANCE as T
        }
        return try {
            val primaryCtor = kclass.primaryConstructor
            val ctor = primaryCtor ?: kclass.constructors.first()
            val parameterToValue = hashMapOf<KParameter, Any?>()
            ctor.parameters.forEach { parameter ->
                parameterToValue[parameter] = create(parameter.type.jvmErasure, config)
            }
            ctor.callBy(parameterToValue)
        } catch (_: Exception) {
            null
        }
    }

    private const val DOUBLE_INSTANCE: Double = 1.0
    private const val FLOAT_INSTANCE: Float = 1f
    private const val INT_INSTANCE: Int = 1
    private const val SHORT_INSTANCE: Short = 1
    private const val CHAR_INSTANCE: Char = '1'
    private const val BYTE_INSTANCE: Byte = 1
    private const val LONG_INSTANCE: Long = 1L
    private const val UINT_INSTANCE: UInt = 1U
    private const val ULONG_INSTANCE: ULong = 1UL
    private const val USHORT_INSTANCE: UShort = 1U
    private const val UBYTE_INSTANCE: UByte = 1U
    private const val BOOLEAN_INSTANCE: Boolean = false
    private const val STRING_INSTANCE: String = ""
    private val MUTABLE_LIST_INSTANCE = mutableListOf<Any>()
    private val MUTABLE_SET_INSTANCE = setOf<Any>()
    private val USHORT_ARRAY_INSTANCE = ushortArrayOf()
    private val ULONG_ARRAY_INSTANCE = ulongArrayOf()
    private val UINT_ARRAY_INSTANCE = uintArrayOf()
    private val UBYTE_ARRAY_INSTANCE = ubyteArrayOf()
    private val SHORT_ARRAY_INSTANCE = shortArrayOf()
    private val LONG_ARRAY_INSTANCE = longArrayOf()
    private val FLOAT_ARRAY_INSTANCE = floatArrayOf()
    private val CHAR_ARRAY_INSTANCE = charArrayOf()
    private val BYTE_ARRAY_INSTANCE = byteArrayOf()
    private val BOOLEAN_ARRAY_INSTANCE = booleanArrayOf()
    private val INT_ARRAY_INSTANCE = intArrayOf()
    private val DOUBLE_ARRAY_INSTANCE = doubleArrayOf()
    private val ZONED_DATE_TIME_INSTANCE = ZonedDateTime.now()
    private val LOCAL_DATE_TIME_INSTANCE = LocalDateTime.now()
}
