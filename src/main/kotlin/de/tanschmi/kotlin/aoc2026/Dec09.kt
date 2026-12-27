package de.tanschmi.kotlin.aoc2026

import kotlin.collections.indices

class Dec09 {

    fun step1(input: List<String>): Long {
        val chars: Array<CharArray> = input.map { it.toCharArray() }.toTypedArray()


        val result = replaceDots(chars)

        return countResult(result)


    }

    fun countResult(chars: Array<CharArray>): Long {
        var sum = 0L
        for (row in chars.indices) {
            for (col in chars[row].indices) {
                var c = chars[row][col]
                val part = when (chars[row][col]) {
                    '|' -> 2L
                    '-' -> 3L
                    'F' -> 5L
                    '7' -> 7L
                    'L' -> 11L
                    'J' -> 13L
                    '#', '.' -> 0L
                    else -> error("unknown: ${chars[row][col]}")
                }
                sum += part * (1L + row + 1000L * col)
            }
        }
        return sum
    }

    fun replaceDots(input: Array<CharArray>): Array<CharArray> {
        val rowCount = input.size
        val colCount = input[0].size
        val chars = input.map { it.copyOf() }.toTypedArray()
        var changed: Boolean
        do {
            changed = false
            for (row in chars.indices) {
                for (col in chars[row].indices) {
                    var c = chars[row][col]

                    if (c == '.') {
                        val possible: MutableList<Char> = mutableListOf<Char>('|', '-', 'F', '7', 'L', 'J')

                        val left = if (col > 0) chars[row][col - 1] else '#'
                        filterByLeftNeighbor(possible, left)
                        val above = if (row > 0) chars[row - 1][col] else '#'
                        filterByAboveNeighbor(possible, above)
                        val right = if (col < colCount - 1) chars[row][col + 1] else '#'
                        filterByRightNeighbor(possible, right)
                        val below = if (row < rowCount - 1) chars[row + 1][col] else '#'
                        filterByBelowNeighbor(possible, below)

                        if(possible.size == 1) {
                            chars[row][col] = possible.first()
                            changed = true
                        }
                    }
                }
            }
            println()
            chars.forEach { l -> println(l) }
            println()
        } while (changed)
        return chars;
    }

    private fun filterByLeftNeighbor(possible: MutableList<Char>, left: Char) {
        when (left) {
            '#' -> {
                possible.remove('-')
                possible.remove('J')
                possible.remove('7')
            }
            'F', '-', 'L' -> {
                possible.remove('|')
                possible.remove('F')
                possible.remove('L')
            }
            '|', '7', 'J' -> {
                possible.remove('-')
                possible.remove('7')
                possible.remove('J')
            }
        }
    }

    private fun filterByAboveNeighbor(possible: MutableList<Char>, above: Char) {
        when (above) {
            '#' -> {
                possible.remove('|')
                possible.remove('J')
                possible.remove('L')
            }
            '|', 'F', '7' -> {
                possible.remove('-')
                possible.remove('F')
                possible.remove('7')
            }
            '-', 'L', 'J' -> {
                possible.remove('|')
                possible.remove('L')
                possible.remove('J')
            }
        }
    }

    private fun filterByRightNeighbor(possible: MutableList<Char>, right: Char) {
        when (right) {
            '#' -> {
                possible.remove('-')
                possible.remove('F')
                possible.remove('L')
            }
            '-', '7', 'J' -> {
                possible.remove('|')
                possible.remove('7')
                possible.remove('J')
            }
            '|', 'F', 'L' -> {
                possible.remove('-')
                possible.remove('F')
                possible.remove('L')
            }
        }
    }

    private fun filterByBelowNeighbor(possible: MutableList<Char>, below: Char) {
        when (below) {
            '#' -> {
                possible.remove('|')
                possible.remove('F')
                possible.remove('7')
            }
            '|', 'L', 'J' -> {
                possible.remove('-')
                possible.remove('L')
                possible.remove('J')
            }
            '-', 'F', '7' -> {
                possible.remove('|')
                possible.remove('F')
                possible.remove('7')
            }
        }
    }
}