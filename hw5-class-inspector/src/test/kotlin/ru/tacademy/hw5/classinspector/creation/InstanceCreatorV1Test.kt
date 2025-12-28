package ru.tacademy.hw5.classinspector.creation

import org.junit.jupiter.api.Assertions.assertDoesNotThrow
import java.time.LocalDateTime
import java.time.ZonedDateTime
import kotlin.test.Test

class InstanceCreatorV1Test {
    data class A(
        val set: Set<String>,
        val list: MutableList<Long>,
        val b: B,
    )

    data class B(
        val x: UInt,
        val y: Boolean,
        val z: String,
        val t: LocalDateTime,
        val c: C,
    )

    class C(
        val arr: Array<String>,
        val dArr: Array<D>,
    )

    class D(
        val x: Int,
        val y: ULong,
        val z: Array<Array<String>>,
        val t: Array<ZonedDateTime>,
    )

    @Test
    fun `an instance of given type must be created`() {
        assertDoesNotThrow {
            val a = InstanceCreatorV1.create(A::class)
            requireNotNull(a)
            a.list.add(3)
        }
    }
}
