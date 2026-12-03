package de.tanschmi.kotlin.aoc2026

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.io.File

class Dec03TestStep1 {
    val dec = Dec03()

    @Test
    fun step1_example1() {
        val input = """
            #...#
            .....
            .....
            .....
            #...#
        """.trimIndent()
        val result = dec.step1(input.lines())
        assertEquals(1, result)
    }

    @Test
    fun step1_example2() {
        val input = """
.#..#
.....
.....
.#..#
.....
        """.trimIndent()
        val result = dec.step1(input.lines())
        assertEquals(1, result)
    }

    @Test
    fun step1_example3() {
        val input = """
.....
.....
.##..
.##..
.....
        """.trimIndent()
        val result = dec.step1(input.lines())
        assertEquals(1, result)
    }

    @Test
    fun step1_example4() {
        val input = """
#.###
.##.#
##.##
.#.#.
.##.#
        """.trimIndent()
        val result = dec.step1(input.lines())
        assertEquals(1, result)
    }

    @Test
    fun step1_example5() {
        val input = """
#..#
.##.
.##.
#..#
        """.trimIndent()
        val result = dec.step1(input.lines())
        assertEquals(2, result)
    }

    @Test
    fun step1_example6() {
        val input = """
#...#
.....
..#.#
.....
#.#.#
        """.trimIndent()
        val result = dec.step1(input.lines())
        assertEquals(2, result)
    }
    @Test
    fun step1_example7() {
        val input = """
#...#..
.......
..#...#
.......
#...#..
.......
..#...#
        """.trimIndent()
        val result = dec.step1(input.lines())
        assertEquals(2, result)
    }

    @Test
    fun step1_example8() {
        val input = """
.##..
.##.#
.....
#.##.
..##.
        """.trimIndent()
        val result = dec.step1(input.lines())
        assertEquals(2, result)
    }

    @Test
    fun step1_example9() {
        val input = """
#.#.#
.....
#.#.#
.....
#.#.#
        """.trimIndent()
        val result = dec.step1(input.lines())
        assertEquals(5, result)
    }

    @Test
    fun step1_example10() {
        val input = """
#####
#####
#####
#####
#####
        """.trimIndent()
        val result = dec.step1(input.lines())
        assertEquals(30, result)
    }

    @Test
    fun step1() {
        val file = File(ClassLoader.getSystemResource("2026/dec03.txt").file)
        assertTrue(file.exists())
        val lines = file.readLines()
        assertNotNull(lines)
        val sum: Long = dec.step1(lines)
        assertEquals(300, sum)
    }
}