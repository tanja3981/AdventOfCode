package de.tanschmi.kotlin.aoc2026

import kotlin.math.abs

class Dec03 {
    class Corner(
        var x: Int,
        var y: Int
    ) {
        override fun toString(): String = "(x=$x, y=$y)"

        override fun equals(other: Any?): Boolean =
            this === other || (other is Corner && x == other.x && y == other.y)

        override fun hashCode(): Int = 31 * x + y
    }

    fun step1(input: List<String>): Long {
        val hashes = getHashes(input)
        val corners = hashes.toList()

        var countCorners: Long = 0

        for (c1 in 0 until corners.size) {
            val x1 = corners[c1].x
            val y1 = corners[c1].y

            for (c2 in c1 + 1 until corners.size) {
                val x2 = corners[c2].x
                val y2 = corners[c2].y

                val dx = x2 - x1
                val dy = y2 - y1

                if (abs(dx) != abs(dy)) {
                    continue
                }

                if (hashes.contains(Corner(x1, y2))
                    && hashes.contains(Corner(x2, y1))
                ) {
                    countCorners++
                }
            }
        }

        return countCorners / 2
    }

    fun step2(input: List<String>): Long {
        val hashes = getHashes(input)
        val corners = hashes.toList()

        var countCorners: Long = 0

        for ((c1, element) in corners.withIndex()) {
            val x1 = element.x
            val y1 = element.y

            for (c2 in c1 + 1 until corners.size) {
                val x2 = corners[c2].x
                val y2 = corners[c2].y

                val dx = x2 - x1
                val dy = y2 - y1

                val x3 = x1 + x2 - dy
                val y3 = y1 + y2 + dx
                val x4 = x1 + x2 + dy
                val y4 = y1 + y2 - dx

                if (x3 % 2 != 0 || y3 % 2 != 0 || x4 % 2 != 0 || y4 % 2 != 0) {
                    continue
                }

                if (hashes.contains(Corner(x3/2, y3/2))
                    && hashes.contains(Corner(x4/2, y4/2))
                ) {
                    countCorners++
                }
            }
        }

        return countCorners / 2
    }

    private fun getHashes(input: List<String>): HashSet<Corner> {
        val hashes = HashSet<Corner>()
        for ((lineNo, line) in input.withIndex()) {

            for ((colNo, step) in line.withIndex()) {
                if (step == '#') {
                    hashes.add(Corner(colNo, lineNo))
                }

            }
        }
        return hashes
    }
}