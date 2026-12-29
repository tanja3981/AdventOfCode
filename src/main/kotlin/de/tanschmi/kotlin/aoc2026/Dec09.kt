package de.tanschmi.kotlin.aoc2026

import kotlin.collections.indices

open class Dec09 {

    fun countResult(chars: Array<CharArray>): Long {
        var sum = 0L
        for (row in chars.indices) {
            for (col in chars[row].indices) {
                var c = chars[row][col]
                val part = when (c) {
                    '|' -> 2L
                    '-' -> 3L
                    'F' -> 5L
                    '7' -> 7L
                    'L' -> 11L
                    'J' -> 13L
                    '#', '.' -> 0L
                    else -> error("unknown: $c")
                }
                sum += part * (1L + row + 1000L * col)
            }
        }
        return sum
    }

    fun printGrid(chars: Array<CharArray>) {
        println("---")
        chars.forEach { l -> println(l) }
        println()
    }

}