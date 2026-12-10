package com.omaawr.aoc.solutions

import com.omaawr.aoc.AdventOfCodeSolution

class DayOne(
    input: String
) : AdventOfCodeSolution {
    override val day: Int = 1

    val list = input.lines().map {
        it.toInt()
    }

    val highestNumbers = list.groupingBy { it }.eachCount().filter { it.value >= 6 }.keys
    val lowestNumbers = list.groupingBy { it }.eachCount().filter { it.value <= 2 }.keys

    override fun partOne() {
        val key = highestNumbers.reduce { acc, i ->
            acc * i
        }

        return println("Key answer for part (1): $key")
    }

    override fun partTwo() {
        val key = lowestNumbers.reduce { acc, i ->
            acc * i
        }

        return println("Key answer for part (2): $key")
    }
}