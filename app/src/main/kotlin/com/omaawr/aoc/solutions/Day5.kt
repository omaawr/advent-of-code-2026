package com.omaawr.aoc.solutions

import com.omaawr.aoc.AdventOfCodeSolution

class DayFive(
    val input: String
) : AdventOfCodeSolution {
    override val day: Int = 5
    val buttons = input.split(' ')

    override fun partOne() {
        val results = mutableSetOf<Int>()
        // looping from overseas (and modified)
        // https://github.com/Jadarma/advent-of-code-kotlin-solutions/blob/main/solutions/aockt/y2026/Y2026D05.kt
        // it's a little silly but it works
        for (x in buttons) {
            for (y in buttons) {
                for (z in buttons) {
                    results += press(press(press(0, z), y), x)
                }
            }
        }

        return println("Key answer for part (1): ${results.sum()}")
    }

    override fun partTwo() {
        val results = mutableSetOf<Int>()

        // this also comes from overseas
        fun recurse(display: Int): Unit =
            if (display > 9999 || !results.add(display)) return
            else buttons.forEach { recurse(press(display, it)) }

        recurse(0)

        return println("Key answer for part (2): ${results.sum()}")
    }

    fun press(value: Int, button: String): Int {
        val buttonText = button.removeSurrounding("[", "]")

        when {
            buttonText.contains("->") -> {
                return buttonText.split("->").let { (a, b) ->
                    value.toString().replace(a, b).toInt()
                }
            }

            buttonText.contains("*") -> {
                return value * buttonText.drop(1).toInt()
            }

            buttonText.contains("/") -> {
                return value / buttonText.drop(1).toInt()
            }

            buttonText == "oct" -> {
                return value.toString(radix = 8).toInt()
            }

            buttonText == "bksp" -> {
                return value / 10
            }

            buttonText.length == 1 -> {
                return if (value == 0) {
                    buttonText.toInt()
                } else {
                    10 * value + buttonText.toInt()
                }
            }

            else -> {
                throw IllegalStateException()
            }
        }
    }
}