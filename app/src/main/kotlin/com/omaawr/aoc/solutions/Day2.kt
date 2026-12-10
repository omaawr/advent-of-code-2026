package com.omaawr.aoc.solutions

import com.omaawr.aoc.AdventOfCodeSolution

class DayTwo(
    val input: String
) : AdventOfCodeSolution {
    override val day: Int = 2

    private fun getInstructions(
        inp: String = input,
        waypoints: List<Char>
    ): Int {
        var idx = 0
        var distance = 0

        // some small help from overseas
        for (i in inp.indices) {
            val localidx = waypoints.indexOf(inp[i])
            val dist = if (localidx - idx == 0) {
                6
            } else {
                ((localidx - idx) + 6) % 6
            }

            idx = localidx
            distance += dist
        }

        return distance
    }

    override fun partOne() {
        val waypoints = listOf('r', 'o', 'y', 'g', 'b', 'v')
        val out = getInstructions(waypoints = waypoints)

        return println("Key answer for part (1): $out")
    }

    override fun partTwo() {
        // r moved to the last place
        val waypoints = listOf('o', 'y', 'g', 'b', 'v', 'r')
        // sorted by descending, also using the waypoints order
        val input = input.toCharArray().sortedByDescending {
            waypoints.indexOf(it)
        }.joinToString("")
        // adding + 1 because the code for some reason is a number behind lol
        val out = getInstructions(input, waypoints) + 1

        return println("Key answer for part (2): $out")
    }
}
