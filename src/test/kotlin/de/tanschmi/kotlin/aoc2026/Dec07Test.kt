package de.tanschmi.kotlin.aoc2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import java.io.File

class Dec07Test {
    val dec = Dec07()

    @Test
    fun step1() {
        val file = File(ClassLoader.getSystemResource("2026/dec07.txt").file)
        assertTrue(file.exists())
        val input = file.readLines()
        val result = dec.step1(input)
        assertEquals(Pair(18916, 12073), result)
    }

    @Test
    fun parseInput_exampleInput() {
        val input = """
A is at 10606,13707
B is +17,-161 from A
C is -91,+60 from D
E is at 10379,13888
G is +0,-0 from H
SHOVEL is between F and C
F is at 9960,13817
D is between E and B""".trimIndent()


        val result = dec.step1(input.lines())
        assertEquals(Pair(10185,13797), result)
    }

    @Test
    fun parseInput_resolvesFromEntryBackwards() {
        val input = listOf(
            "DJ is at 10,20",
            "DJ is -24,+123 from BTP",
        )

        assertEquals(34 to -103, dec.parseInput(input)["BTP"])
    }

    @Test
    fun parseInput_resolvesBetweenEntryBackwards() {
        val input = listOf(
            "A is at 10,20",
            "C is at 16,24",
            "A is between B and C",
        )

        assertEquals(4 to 16, dec.parseInput(input)["B"])
    }

    @Test
    fun step2() {
        val file = File(ClassLoader.getSystemResource("2026/dec07.txt").file)
        assertTrue(file.exists())
        val input = file.readLines()
        val result = dec.step2(input)
        assertEquals(Pair(17483, 13992), result)
    }
}
