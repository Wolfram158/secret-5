package ru.tacademy.hw5.classinspector.creation

import ru.tacademy.hw5.classinspector.extension.nextDigit
import kotlin.random.Random

object StringGenerator {
    fun nextString(
        minLength: UInt,
        maxLength: UInt,
        isDigitAllowed: Boolean = false,
        isSpecialSymbolAllowed: Boolean = false,
    ): String {
        require(minLength.toInt() < Int.MAX_VALUE)
        require(maxLength.toInt() < Int.MAX_VALUE)
        val length = Random.Default.nextInt(minLength.toInt(), (maxLength + 1U).toInt())
        val variantsCount = if (isDigitAllowed && isSpecialSymbolAllowed) {
            3
        } else if (isDigitAllowed || isSpecialSymbolAllowed) {
            2
        } else {
            1
        }
        return buildString {
            repeat(length) {
                val variant = Random.Default.nextInt(1, variantsCount + 1)
                append(
                    when (variant) {
                        1 -> {
                            letters.random()
                        }

                        2 -> {
                            Random.Default.nextDigit()
                        }

                        else -> {
                            specialSymbols.random()
                        }
                    },
                )
            }
        }
    }

    private val letters = ('a'..'z').toList() + ('A'..'Z').toList()

    private val specialSymbols =
        listOf(
            '~',
            '`',
            '"',
            '!',
            '@',
            '#',
            '№',
            '$',
            ';',
            '%',
            '^',
            ':',
            '&',
            '?',
            '(',
            ')',
            '_',
            '-',
            '+',
            '=',
            ',',
            '.',
            '\'',
            '\\',
            '/',
            '*',
            '[',
            ']',
            '{',
            '}',
        )
}
