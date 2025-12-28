package ru.tacademy.hw5.classinspector.creation

import kotlin.random.Random
import kotlin.random.nextInt
import kotlin.random.nextLong
import kotlin.random.nextUInt
import kotlin.random.nextULong

@OptIn(ExperimentalUnsignedTypes::class)
object NumberArrayGenerator {
    fun generateUShortArray(
        minLength: UInt,
        maxLength: UInt,
        minValue: UShort,
        maxValue: UShort,
    ): UShortArray {
        require(minLength.toInt() < Int.MAX_VALUE)
        require(maxLength.toInt() < Int.MAX_VALUE)
        val range = minValue..maxValue
        return UShortArray(Random.Default.nextInt(minLength.toInt(), (maxLength + 1U).toInt())) {
            Random.Default.nextUInt(range).toUShort()
        }
    }

    fun generateULongArray(
        minLength: UInt,
        maxLength: UInt,
        minValue: ULong,
        maxValue: ULong,
    ): ULongArray {
        require(minLength.toInt() < Int.MAX_VALUE)
        require(maxLength.toInt() < Int.MAX_VALUE)
        val range = minValue..maxValue
        return ULongArray(Random.Default.nextInt(minLength.toInt(), (maxLength + 1U).toInt())) {
            Random.Default.nextULong(range)
        }
    }

    fun generateUIntArray(
        minLength: UInt,
        maxLength: UInt,
        minValue: UInt,
        maxValue: UInt,
    ): UIntArray {
        require(minLength.toInt() < Int.MAX_VALUE)
        require(maxLength.toInt() < Int.MAX_VALUE)
        val range = minValue..maxValue
        return UIntArray(Random.Default.nextInt(minLength.toInt(), (maxLength + 1U).toInt())) {
            Random.Default.nextUInt(range)
        }
    }

    fun generateUByteArray(
        minLength: UInt,
        maxLength: UInt,
        minValue: UByte,
        maxValue: UByte,
    ): UByteArray {
        require(minLength.toInt() < Int.MAX_VALUE)
        require(maxLength.toInt() < Int.MAX_VALUE)
        val range = minValue.toUInt()..maxValue.toUInt()
        return UByteArray(Random.Default.nextInt(minLength.toInt(), (maxLength + 1U).toInt())) {
            Random.Default.nextUInt(range).toUByte()
        }
    }

    fun generateShortArray(
        minLength: UInt,
        maxLength: UInt,
        minValue: Short,
        maxValue: Short,
    ): ShortArray {
        require(minLength.toInt() < Int.MAX_VALUE)
        require(maxLength.toInt() < Int.MAX_VALUE)
        val range = minValue..maxValue
        return ShortArray(Random.Default.nextInt(minLength.toInt(), (maxLength + 1U).toInt())) {
            Random.Default.nextInt(range).toShort()
        }
    }

    fun generateLongArray(
        minLength: UInt,
        maxLength: UInt,
        minValue: Long,
        maxValue: Long,
    ): LongArray {
        require(minLength.toInt() < Int.MAX_VALUE)
        require(maxLength.toInt() < Int.MAX_VALUE)
        val range = minValue..maxValue
        return LongArray(Random.Default.nextInt(minLength.toInt(), (maxLength + 1U).toInt())) {
            Random.Default.nextLong(range)
        }
    }

    fun generateFloatArray(
        minLength: UInt,
        maxLength: UInt,
        minValue: Float,
        maxValue: Float,
    ): FloatArray {
        require(minLength.toInt() < Int.MAX_VALUE)
        require(maxLength.toInt() < Int.MAX_VALUE)
        return FloatArray(Random.Default.nextInt(minLength.toInt(), (maxLength + 1U).toInt())) {
            Random.Default.nextDouble(minValue.toDouble(), maxValue.toDouble()).toFloat()
        }
    }

    fun generateCharArray(
        minLength: UInt,
        maxLength: UInt,
        minValue: Char,
        maxValue: Char,
    ): CharArray {
        require(minLength.toInt() < Int.MAX_VALUE)
        require(maxLength.toInt() < Int.MAX_VALUE)
        val range = minValue.code.toULong()..maxValue.code.toULong()
        return CharArray(Random.Default.nextInt(minLength.toInt(), (maxLength + 1U).toInt())) {
            Random.Default.nextULong(range).toInt().toChar()
        }
    }

    fun generateIntArray(
        minLength: UInt,
        maxLength: UInt,
        minValue: Int,
        maxValue: Int,
    ): IntArray {
        require(minLength.toInt() < Int.MAX_VALUE)
        require(maxLength.toInt() < Int.MAX_VALUE)
        val range = minValue..maxValue
        return IntArray(Random.Default.nextInt(minLength.toInt(), (maxLength + 1U).toInt())) {
            Random.Default.nextInt(range)
        }
    }

    fun generateDoubleArray(
        minLength: UInt,
        maxLength: UInt,
        minValue: Double,
        maxValue: Double,
    ): DoubleArray {
        require(minLength.toInt() < Int.MAX_VALUE)
        require(maxLength.toInt() < Int.MAX_VALUE)
        return DoubleArray(Random.Default.nextInt(minLength.toInt(), (maxLength + 1U).toInt())) {
            Random.Default.nextDouble(minValue, maxValue)
        }
    }

    fun generateBooleanArray(
        minLength: UInt,
        maxLength: UInt,
    ): BooleanArray {
        require(minLength.toInt() < Int.MAX_VALUE)
        require(maxLength.toInt() < Int.MAX_VALUE)
        return BooleanArray(Random.Default.nextInt(minLength.toInt(), (maxLength + 1U).toInt())) {
            Random.Default.nextBoolean()
        }
    }

    fun generateByteArray(
        minLength: UInt,
        maxLength: UInt,
        minValue: Byte,
        maxValue: Byte,
    ): ByteArray {
        require(minLength.toInt() < Int.MAX_VALUE)
        require(maxLength.toInt() < Int.MAX_VALUE)
        return ByteArray(Random.Default.nextInt(minLength.toInt(), (maxLength + 1U).toInt())) {
            Random.Default.nextInt(minValue.toInt(), maxValue + 1).toByte()
        }
    }
}
