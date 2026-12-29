package de.tanschmi.kotlin.aoc2026

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.io.File
import kotlin.text.lines

class Dec09Test {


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

        val dec = Dec09Step1()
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
        val dec = Dec09Step1()
        val result = dec.step1(input.lines())
        assertEquals(1853455L, result)
    }

    @Test
    fun step1() {
        val file = File(ClassLoader.getSystemResource("2026/dec09.txt").file)
        val input = file.readLines()

        val dec = Dec09Step1()
        val result = dec.step1(input)
        assertEquals(8019015902L, result)
    }

    @Test
    fun step2_exampleInput() {
        val input = """
...#..
......
F...F.
L..7..
......
...#..
        """.trimIndent()

        val dec = Dec09Step2()
        val resultMs = dec.step2(input.lines())
        assertEquals(662985L, resultMs)
    }

    @Test
    fun step2_example2() {
        val input = """..........
.|.F..|...
..|....-..
...L.F-..J
L...#...-.
.....-...|
..7#L..|..
|.........
..||..-.-.
.........."""

        val dec = Dec09Step2()
        assertEquals(2663193L, dec.step2(input.lines()))
    }

    @Test
    fun step2() {
        val file = File(ClassLoader.getSystemResource("2026/dec09.txt").file)
        val input = file.readLines()

        val dec = Dec09Step2()
        val result = dec.step2(input)
        assertEquals(8736912679L, result)

    }

}