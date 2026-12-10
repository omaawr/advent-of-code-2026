package com.omaawr.aoc.solutions

import com.omaawr.aoc.AdventOfCodeSolution

class DayFour(
    val input: String
) : AdventOfCodeSolution {
    override val day: Int = 4

    override fun partOne() {
        val input = input.lines()
        val answer = input.sumOf(::minInstructions)

        return println("Key answer for part (1): $answer")
    }

    override fun partTwo() {
        return println("Key answer for part (2): ${minInstructions(input.lines().joinToString(""))}")
    }

    // some overseas code from u/urielsalis, and modified
    fun minInstructions(barcode: String): Int = (1..barcode.length).first { isValidBarcode(barcode, it) }

    fun isValidBarcode(input: String, k: Int): Boolean {
        for (group in 0 until k) {
            var expectedColor = '?'

            for (i in group until input.length step k) {
                val color = input[i]
                if (color == '?') continue
                if (expectedColor == '?') expectedColor = color
                if (expectedColor != color) return false
            }
        }
        return true
    }
}