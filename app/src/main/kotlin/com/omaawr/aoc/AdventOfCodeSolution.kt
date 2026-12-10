package com.omaawr.aoc

import kotlin.system.measureTimeMillis
import kotlin.time.DurationUnit
import kotlin.time.toDuration

interface AdventOfCodeSolution {
    val day: Int
    fun partOne()
    fun partTwo()

    /**
     * Outputs part one and two, with the duration and day added to it
     */
    fun output() {
        println("-- Day $day --")

        val timeForPartOne = measureTimeMillis {
            partOne()
        }.toDuration(DurationUnit.MILLISECONDS)

        val timeForPartTwo = measureTimeMillis {
            partTwo()
        }.toDuration(DurationUnit.MILLISECONDS)

        println("$timeForPartOne */* $timeForPartTwo")
    }
}