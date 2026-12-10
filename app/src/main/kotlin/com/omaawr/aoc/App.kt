package com.omaawr.aoc

import com.omaawr.aoc.solutions.DayFive
import com.omaawr.aoc.solutions.DayFour
import com.omaawr.aoc.solutions.DayOne
import com.omaawr.aoc.solutions.DayThree
import com.omaawr.aoc.solutions.DayTwo

fun main(args: Array<String>) {
    when {
        args.isEmpty() -> {
            println("To solve a puzzle seperately, you may provide an argument with the number 1-5 (e.g app.jar 1).")
            println("Some days may be unavailable due to an exception getting their input file.")

            for (i in 1..5) {
                invoke(i)
            }

            println(theVoicesAreGettingJollyAscii)
        }

        args[0].toIntOrNull() !== null -> {
            when (val arg = args[0].toInt()) {
                in 1..5 -> {
                    invoke(arg)
                }

                in 6..12 -> {
                    println("Day not available: $arg")
                }

                else -> {
                    println("Invalid number")
                }
            }
        }
    }
}

private fun getInput(day: Int): String {
    val bytes = object {}.javaClass.getResourceAsStream("/inputs/$day.txt")!!.readAllBytes()

    return String(bytes)
}

private fun invoke(value: Int) {
    when (value) {
        1 -> {
            DayOne(
                try {
                    getInput(1)
                } catch (_: Exception) {
                    return
                }
            ).output()
        }

        2 -> {
            DayTwo(
                try {
                    getInput(2)
                } catch (_: Exception) {
                    return
                }
            ).output()
        }

        3 -> {
            // no code for day three guh
            DayThree().output()
        }

        4 -> {
            DayFour(
                try {
                    getInput(4)
                } catch (_: Exception) {
                    return
                }
            ).output()
        }

        5 -> {
            DayFive(
                try {
                    getInput(5)
                } catch (_: Exception) {
                    return
                }
            ).output()
        }
    }
}

val theVoicesAreGettingJollyAscii = """
        ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
        ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
        ▒███▓█░▒▒▓█▓█▓▓█▓█▒░███▓█▒░██▓█████▓█▓█▓
        ░▒▒▓▒▓░░▓░▓▒▓▓▒▓▒█░░▓▓▓░▓░░▒▓▒▓░▒▒▒▒▒▒▓▓
        ░░░░░░░░░░░░▒█░░░░░░█▓▒▓░░░░░░░░░░░░░░░░
        ░░░░░░░░░░░░▒█▒█░░█░█▓▒▓░▓▓█░░░░░░░░░░░░
        ░░░░░░░░░░░░▓█░░░░░░░░░░░▓█░░░░░░░░░░░░░
        █▓█▓▓▓███▓▓▓▓▓▓▓▓▓▓██▓▓▓▓▓▓▓▓▒▒▓▓▓▓▓████
        ▓▓▓▓▓▓█████▒░░░████▒▒░░░░░░░░▓▓▓████▒▒██
        █▓▓▓▓▓▒▒▓▓██░░▓███▓░░░░░░░░░░▓█████▓▒▒▒▓
        ████▓▓▒▒▒▓████████████████▓░░▓████▓▒▒▒▒▒
        █████████████████████████▓▓▓▓▓▓▒▒▒▒▒▒▒▒▒
        █████████████████████████▓▒▓▓▒▒▒▒▒▒▒▒▒▒▒
        ███████████████████████▓▓▒▓▓▒▓▓▒▒▒▒▒▒▒▒▒
        █████▒██████████████▓▓▓▓▒▒▓░░░▒░░░▒▓▓▒▒▒
        ██████████████▓▓▓▓▓▓▓▓▓▓▒▒▒▒▒▒▒▓▓▓▓▓▓▓▓▒
        █████████████▓▓▓▓▒▒▓▓▒▒▒▒▓▓▒░░░░░░░▒▒▒▒▒
        ████▓▓▓▓███████▓▓▒▒▓▓▒░▒▓▓▓▓▓▒░░░░░▒▒▒▒▒
        █████████████▓▓▓▓▓███▓▒░▓██▓▓▓▓▒▒░▒░░▒▒▒
        █████████████▓▓▓▓▓███▓▓▒▒█████▓▓▓▒▓▒▒▒░░
        ███████████████▓████████████████████▓▓▓▓
        ████████████████████████████████████████
        ████████████████████████████████████████
""".trimIndent()