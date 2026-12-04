package de.tanschmi.kotlin.aoc2026

class Dec04 {

    fun step1(input: List<String>): Long {

        var result: Long = 0
        for(line in input) {
            var shortest = line.length
            for (i in 1 until line.length) {
                if (checkPattern(line, i)) {
                    shortest = i
                    break
                }
            }
            result += shortest
        }

        return result
    }

    fun checkPattern(line: String, length: Int): Boolean {
        val groups = CharArray(length) {'?'}

        for(i in line.indices) {
            val ch = line[i]
            if (ch == '?') {
                continue
            }
            val g = i % length

            if (groups[g] == '?') {
                groups[g] = ch
            } else if (groups[g] != ch) {
                return false
            }

        }
        return true
    }

    fun step2(input: String): Long {
        var result: Long = 0

        for (i in 1 until input.length) {
            if (checkPattern(input, i)) {
                result += i
                break
            }
        }
        return result
    }
}