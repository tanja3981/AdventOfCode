package de.tanschmi.kotlin.aoc2026

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.io.File
import kotlin.text.lines

class Dec09Test {
    val dec = Dec09()

    @Test
    fun step1_exampleInput() {
        val input = """
...#..
......
F...F.
L..7..
......
...#..
        """.trimIndent()

        val resultMs = dec.step1(input.lines())
        assertEquals(290521, resultMs)
    }

    @Test
    fun step1_example2() {
        val input = """..........
.|.F..|...
..|....-..
...L.F-..J
L...#...-.
.....-...|
..7#L..|..
|.........
..||..-.-.
..........
""".trimIndent()
        val result = dec.step1(input.lines())
        assertEquals(1853455L, result)
    }

    @Test
    fun step1() {
        val file = File(ClassLoader.getSystemResource("2026/dec09.txt").file)
        val input = file.readLines()

        val result = dec.step1(input)
        assertEquals(8019015902L, result)
    }

}